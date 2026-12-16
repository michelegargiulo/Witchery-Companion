package com.smokeythebandicoot.witcherycompanion.api;

import com.smokeythebandicoot.witcherycompanion.WitcheryCompanion;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerDefinition;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.PowerOperations;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.msrandom.witchery.infusion.creature.CreaturePower;
import net.msrandom.witchery.network.WitcheryNetworkChannel;
import net.msrandom.witchery.network.resources.PacketUpdateCreaturePowers;
import net.msrandom.witchery.resources.CreaturePowerManager;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.regex.Pattern;

/**
 * Creature powers of the Infernal (Nether) infusion: which creature gives which power when it is sacrificed.
 * <p>
 * W:R keeps this as a map from the entity class to the power, which it fills from the data
 * (data/(namespace)/creature_powers/(entity).json) every time the data is reloaded. This API sits on top of that map:
 * the changes made here are kept as a list of operations, and are replayed on the map every time W:R has filled it
 * (see CreaturePowerManagerMixin), so they survive reloads and are sent to the clients together with the data of W:R.
 * <p>
 * <b>Ids.</b> Creatures are identified by the id of their entity ("minecraft:skeleton"). A power is identified by:
 * <ul>
 *     <li>the id of a custom power registered with {@link #registerPower}, or</li>
 *     <li>the id of a creature that has a power in the data of W:R: it means "the power that creature has in the data",
 *     <b>before</b> any change made with this API. So removing the power of a creature does not change what
 *     {@code associate(other, thatCreature)} gives, and the order of the calls does not matter for that</li>
 * </ul>
 * Custom powers win if an id is both. The map is keyed by the entity class, like the one of W:R: two entity ids with the
 * same class are the same creature, and subclasses are not matched (a Husk is not a Zombie).
 * <p>
 * <b>Timing and priority.</b> Register powers and operations before the world loads (CraftTweaker scripts do). To change them
 * later call {@link #refresh()}. Everything here must be called from the main thread. There are two layers: the operations of
 * {@link #associateDefault} (the defaults of a mod, such as the extended powers of W:C) are applied first, and the ones of
 * {@link #associate}, {@link #replace} and {@link #remove} (scripts, other mods) after them, so a script always wins over a default,
 * whichever of the two ran first.
 * <p>
 * <b>Stacking.</b> W:R adds the charges of a sacrifice to the ones the player has when both give the same power object.
 * Creatures associated with the same power share it, so sacrificing one after the other stacks the charges, like
 * sacrificing the same creature twice (the icon stays the one of the first).
 */
public final class CreaturePowerApi {

    private static final Pattern ID = Pattern.compile("[a-z0-9_.-]+(:[a-z0-9_./-]+)?");

    private static final Map<ResourceLocation, CreaturePowerDefinition> DEFINITIONS = new LinkedHashMap<>();
    /** One operation at most for each entity id: the last one registered wins */
    private static final Map<ResourceLocation, PowerOperations.Op<ResourceLocation>> OPERATIONS = new LinkedHashMap<>();
    /** Same, for the defaults of a mod. Applied before OPERATIONS, so they can always be overridden */
    private static final Map<ResourceLocation, PowerOperations.Op<ResourceLocation>> DEFAULT_OPERATIONS = new LinkedHashMap<>();

    /** The map of W:R as it was when it was last filled from the data, before the operations. Null until then */
    @Nullable
    private static Map<Class<? extends Entity>, CreaturePower> base = null;
    /** The map of W:R after the operations, as built by this side. See restoreServerPowers */
    @Nullable
    private static Map<Class<? extends Entity>, CreaturePower> lastFinal = null;
    /** Cache of the icon overrides. Null when it must be rebuilt */
    @Nullable
    private static Map<ResourceLocation, ResourceLocation> iconOverrides = null;

    private CreaturePowerApi() { }

    /** False if the API was turned off in the config: nothing registered here has any effect */
    public static boolean isEnabled() {
        return ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.creaturePowers_tweakEnableApi;
    }

    /**
     * Reads an id. Letters are lowercased and surrounding spaces are removed.
     * @param defaultNamespace namespace to use when the text has none
     * @throws IllegalArgumentException if the text is not a valid id
     */
    public static ResourceLocation parseId(String text, String defaultNamespace) {
        if (text == null) throw new IllegalArgumentException("the id is missing");
        String normalized = text.trim().toLowerCase();
        if (!ID.matcher(normalized).matches()) {
            throw new IllegalArgumentException("'" + text + "' is not a valid id: use 'namespace:name', with only a-z 0-9 _ . - " +
                    "(and / after the colon)");
        }
        return normalized.indexOf(':') < 0 ? new ResourceLocation(defaultNamespace, normalized) : new ResourceLocation(normalized);
    }

    // ------------------------------------------------------------------------------------------ Custom powers

    /**
     * Registers a custom power. A power with the same id is replaced (the creatures keep it).
     * @return the problems found. If not empty, the power has NOT been registered
     */
    public static List<String> registerPower(CreaturePowerDefinition definition) {
        List<String> problems = definition.validate();
        if (!problems.isEmpty()) return problems;

        CreaturePowerDefinition previous = DEFINITIONS.put(definition.getId(), definition);
        iconOverrides = null;
        if (previous != null) {
            WitcheryCompanion.logger.warn("Custom creature power {} was registered twice: the previous definition is replaced", definition.getId());
        }
        return Collections.emptyList();
    }

    /** Removes a custom power. The creatures that had it lose their power, once the map is rebuilt */
    public static boolean unregisterPower(ResourceLocation id) {
        iconOverrides = null;
        return DEFINITIONS.remove(id) != null;
    }

    @Nullable
    public static CreaturePowerDefinition getDefinition(ResourceLocation id) {
        return DEFINITIONS.get(id);
    }

    public static Collection<CreaturePowerDefinition> getDefinitions() {
        return Collections.unmodifiableCollection(new ArrayList<>(DEFINITIONS.values()));
    }

    // ------------------------------------------------------------------------------------------ Associations

    /**
     * The creature gives that power when sacrificed, instead of the one it has now (if any). Same as {@link #replace}.
     * @param entityId id of the creature
     * @param powerId id of a custom power, or of a creature that has a power in the data of W:R (see the class comment)
     */
    public static void associate(ResourceLocation entityId, ResourceLocation powerId) {
        put(new PowerOperations.Op<>(entityId, powerId));
    }

    /** The creature gives that power when sacrificed, instead of the one it has now. Same as {@link #associate} */
    public static void replace(ResourceLocation entityId, ResourceLocation powerId) {
        associate(entityId, powerId);
    }

    /**
     * Same as {@link #associate}, for the default of a mod: it is applied before anything registered with {@link #associate},
     * {@link #replace} or {@link #remove}, which always win, regardless of which was registered first
     */
    public static void associateDefault(ResourceLocation entityId, ResourceLocation powerId) {
        DEFAULT_OPERATIONS.remove(entityId);
        DEFAULT_OPERATIONS.put(entityId, new PowerOperations.Op<>(entityId, powerId));
        iconOverrides = null;
    }

    /** The creature does not give any power when sacrificed (the sacrifice fails, like with any creature without a power) */
    public static void remove(ResourceLocation entityId) {
        put(new PowerOperations.Op<ResourceLocation>(entityId, null));
    }

    /** Forgets what this API did to the creature: it gets back the power it has in the data of W:R, if any */
    public static boolean clearOperation(ResourceLocation entityId) {
        iconOverrides = null;
        return OPERATIONS.remove(entityId) != null;
    }

    private static void put(PowerOperations.Op<ResourceLocation> op) {
        // Removed first so that the last call is also the last one to be applied
        OPERATIONS.remove(op.getEntityId());
        OPERATIONS.put(op.getEntityId(), op);
        iconOverrides = null;
    }

    /** The operations registered with this API (not the defaults), in the order they are applied */
    public static Collection<PowerOperations.Op<ResourceLocation>> getOperations() {
        return Collections.unmodifiableCollection(new ArrayList<>(OPERATIONS.values()));
    }

    /** All the operations in the order they are applied: the defaults first, then the other ones. For an entity that has both, only the last counts */
    private static List<PowerOperations.Op<ResourceLocation>> allOperations() {
        List<PowerOperations.Op<ResourceLocation>> all = new ArrayList<>(DEFAULT_OPERATIONS.size() + OPERATIONS.size());
        all.addAll(DEFAULT_OPERATIONS.values());
        all.addAll(OPERATIONS.values());
        return all;
    }

    // ------------------------------------------------------------------------------------------ Queries (the map, by entity id)

    /** The power that sacrificing a creature gives, right now. Null if none (or if the data is not loaded yet) */
    @Nullable
    public static CreaturePower getPower(ResourceLocation entityId) {
        Class<? extends Entity> entityClass = entityClass(entityId);
        return entityClass == null ? null : CreaturePowerManager.INSTANCE.getPower(entityClass);
    }

    @Nullable
    public static CreaturePower getPower(Entity entity) {
        return CreaturePowerManager.INSTANCE.getPower(entity);
    }

    public static boolean hasPower(Entity entity) {
        return getPower(entity) != null;
    }

    public static boolean hasPower(ResourceLocation entityId) {
        return getPower(entityId) != null;
    }

    /**
     * Id of the power that the creature gives: the id of the custom power, or the id of the creature whose power of the
     * W:R data it is (the creature itself, if nobody changed it). Null if it gives none
     */
    @Nullable
    public static ResourceLocation getPowerId(ResourceLocation entityId) {
        PowerOperations.Op<ResourceLocation> op = OPERATIONS.get(entityId);
        if (op == null) op = DEFAULT_OPERATIONS.get(entityId);
        if (op != null) return op.getPowerId();
        return hasPower(entityId) ? entityId : null;
    }

    /** All the creatures that give a power right now, by entity id. A snapshot: changing it changes nothing */
    public static Map<ResourceLocation, CreaturePower> getAssociations() {
        return toIdMap(CreaturePowerManager.INSTANCE.getCreaturePowers());
    }

    /** The same, as it was in the data of W:R, before the operations of this API. Empty until the data was loaded on this side */
    public static Map<ResourceLocation, CreaturePower> getBaseAssociations() {
        return base == null ? Collections.<ResourceLocation, CreaturePower>emptyMap() : toIdMap(base);
    }

    private static Map<ResourceLocation, CreaturePower> toIdMap(Map<Class<? extends Entity>, CreaturePower> map) {
        Map<ResourceLocation, CreaturePower> result = new LinkedHashMap<>();
        for (Map.Entry<Class<? extends Entity>, CreaturePower> entry : map.entrySet()) {
            ResourceLocation id = EntityList.getKey(entry.getKey());
            if (id != null) result.put(id, entry.getValue());
        }
        return Collections.unmodifiableMap(result);
    }

    @Nullable
    private static Class<? extends Entity> entityClass(ResourceLocation entityId) {
        EntityEntry entry = ForgeRegistries.ENTITIES.getValue(entityId);
        return entry == null ? null : entry.getEntityClass();
    }

    // ------------------------------------------------------------------------------------------ W:R glue

    /**
     * Replays the operations on the map of W:R, which W:R just filled from its data. Called by CreaturePowerManagerMixin,
     * before W:R logs and sends the map to the clients
     */
    public static void applyOperations(Map<Class<? extends Entity>, CreaturePower> map) {
        final Map<Class<? extends Entity>, CreaturePower> snapshot = new HashMap<>(map);
        base = snapshot;

        List<String> problems = new ArrayList<>();
        // What a power id means if it is a creature: the power it has in the data, not the one after the operations
        final Function<ResourceLocation, CreaturePower> basePowers = new Function<ResourceLocation, CreaturePower>() {
            @Override
            public CreaturePower apply(ResourceLocation entityId) {
                Class<? extends Entity> entityClass = entityClass(entityId);
                return entityClass == null ? null : snapshot.get(entityClass);
            }
        };

        // One power object for each custom power, shared by all the creatures that have it
        final Map<ResourceLocation, CreaturePower> custom = new HashMap<>();
        for (CreaturePowerDefinition definition : DEFINITIONS.values()) {
            custom.put(definition.getId(), definition.compile(basePowers, problems));
        }

        Function<ResourceLocation, CreaturePower> powerOf = new Function<ResourceLocation, CreaturePower>() {
            @Override
            public CreaturePower apply(ResourceLocation powerId) {
                CreaturePower power = custom.get(powerId);
                return power != null ? power : basePowers.apply(powerId);
            }
        };
        Function<ResourceLocation, Class<? extends Entity>> keyOf = new Function<ResourceLocation, Class<? extends Entity>>() {
            @Override
            public Class<? extends Entity> apply(ResourceLocation entityId) {
                return entityClass(entityId);
            }
        };

        problems.addAll(PowerOperations.apply(map, allOperations(), keyOf, powerOf));
        for (String problem : problems) {
            WitcheryCompanion.logger.warn("Creature powers: {}", problem);
        }
        lastFinal = new HashMap<>(map);
        iconOverrides = null;
    }

    /**
     * In the singleplayer the client shares the CreaturePowerManager with the server, and the map that the server sends
     * replaces the one of the server with copies rebuilt from the packet: a power shared by two creatures becomes two
     * different powers, and W:R would stop stacking their charges (a dedicated server does stack them). Giving the
     * server's own powers back keeps both cases the same. Called by CreaturePowerManagerMixin when the client receives the map
     * @param incoming the map that was received
     * @return the map to use
     */
    public static Map<Class<? extends Entity>, CreaturePower> restoreServerPowers(Map<Class<? extends Entity>, CreaturePower> incoming) {
        if (lastFinal == null || FMLCommonHandler.instance().getMinecraftServerInstance() == null) return incoming;
        return new HashMap<>(lastFinal);
    }

    /**
     * Rebuilds the map from the data of W:R and the current operations and powers, and sends it to all the players. For
     * changes made after the world was loaded. Does nothing if the data was not loaded, or on a client that is not
     * connected to its own server (the server decides)
     * @return true if the map was rebuilt
     */
    public static boolean refresh() {
        if (base == null || FMLCommonHandler.instance().getMinecraftServerInstance() == null) return false;

        Map<Class<? extends Entity>, CreaturePower> live = CreaturePowerManager.INSTANCE.getCreaturePowers();
        Map<Class<? extends Entity>, CreaturePower> original = new HashMap<>(base);
        live.clear();
        live.putAll(original);
        applyOperations(live);
        WitcheryNetworkChannel.sendToAll(new PacketUpdateCreaturePowers(live));
        return true;
    }

    // ------------------------------------------------------------------------------------------ Client: icons

    /**
     * Texture that the bar of the charges must use. W:R looks for textures/creature_powers/(entity).png in the namespace
     * of the creature, which does not exist for the creatures of other mods. A creature that was given the power of
     * another creature shows the icon of that creature, and a custom power can have its own (CreaturePowerDefinition.setIcon).
     * @param icon the texture that W:R chose
     * @return the texture to use
     */
    @Nullable
    public static ResourceLocation getIconOverride(@Nullable ResourceLocation icon) {
        if (icon == null || (OPERATIONS.isEmpty() && DEFAULT_OPERATIONS.isEmpty()) || !isEnabled()) return icon;
        Map<ResourceLocation, ResourceLocation> overrides = iconOverrides;
        if (overrides == null) {
            overrides = buildIconOverrides();
            iconOverrides = overrides;
        }
        ResourceLocation override = overrides.get(icon);
        return override != null ? override : icon;
    }

    private static Map<ResourceLocation, ResourceLocation> buildIconOverrides() {
        Map<ResourceLocation, ResourceLocation> overrides = new HashMap<>();
        for (PowerOperations.Op<ResourceLocation> op : allOperations()) {
            if (op.isRemoval()) {
                // A later removal of the creature also removes the icon that an earlier operation gave it
                overrides.remove(creatureIcon(op.getEntityId()));
                continue;
            }
            ResourceLocation powerId = op.getPowerId();
            CreaturePowerDefinition definition = DEFINITIONS.get(powerId);
            ResourceLocation icon;
            if (definition != null) {
                icon = definition.getIcon();
            } else {
                icon = creatureIcon(powerId);
            }
            // No icon of its own: the creature must not keep the one that an earlier operation gave it
            if (icon != null) overrides.put(creatureIcon(op.getEntityId()), icon);
            else overrides.remove(creatureIcon(op.getEntityId()));
        }
        return overrides;
    }

    /** The texture that W:R draws for the creature */
    private static ResourceLocation creatureIcon(ResourceLocation entityId) {
        return new ResourceLocation(entityId.getNamespace(), "textures/creature_powers/" + entityId.getPath() + ".png");
    }

}
