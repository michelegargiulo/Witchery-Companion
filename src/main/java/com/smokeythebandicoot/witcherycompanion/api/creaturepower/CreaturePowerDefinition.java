package com.smokeythebandicoot.witcherycompanion.api.creaturepower;

import com.smokeythebandicoot.witcherycompanion.WitcheryCompanion;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.ScriptedAbilitySerializer;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.ScriptedCreatureAbility;
import net.minecraft.util.ResourceLocation;
import net.msrandom.witchery.infusion.creature.CreatureAbility;
import net.msrandom.witchery.infusion.creature.CreaturePower;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

/**
 * A custom creature power: an id, how many charges a sacrifice gives, optionally the abilities of existing powers, and
 * the handler that decides what the power does. Register it with CreaturePowerApi.registerPower, then give it to a
 * creature with CreaturePowerApi.associate.
 */
public class CreaturePowerDefinition {

    /** Charges of a sacrifice when none is set: the default of the W:R data */
    public static final int DEFAULT_SACRIFICE_CHARGES = 10;
    /** The most charges that a player can hold (W:R caps the charges at 20 when sacrifices stack) */
    public static final int MAX_SACRIFICE_CHARGES = 20;

    private static final CreaturePowerHandler NO_HANDLER = new CreaturePowerHandler() { };

    private final ResourceLocation id;
    private int sacrificeCharges = DEFAULT_SACRIFICE_CHARGES;
    @Nullable
    private ResourceLocation icon = null;
    private final List<Include> includes = new ArrayList<>();
    private CreaturePowerHandler handler = NO_HANDLER;
    private final Set<String> reportedFailures = new HashSet<>();

    public CreaturePowerDefinition(ResourceLocation id) {
        this.id = id;
    }

    public ResourceLocation getId() {
        return id;
    }

    public int getSacrificeCharges() {
        return sacrificeCharges;
    }

    /** Charges that the player gets by sacrificing a creature with this power (1 to 20) */
    public CreaturePowerDefinition setSacrificeCharges(int sacrificeCharges) {
        this.sacrificeCharges = sacrificeCharges;
        return this;
    }

    @Nullable
    public ResourceLocation getIcon() {
        return icon;
    }

    /**
     * Texture shown in the bar of the charges, in place of the one that W:R looks for
     * (textures/creature_powers/(entity).png of the creature). W:R draws its own icons at 8x8 pixels
     */
    public CreaturePowerDefinition setIcon(@Nullable ResourceLocation icon) {
        this.icon = icon;
        return this;
    }

    public List<Include> getIncludes() {
        return Collections.unmodifiableList(includes);
    }

    /**
     * The power also does everything that the power of that creature does (id of an entity that has a power in the
     * W:R data: "minecraft:skeleton", "witchery:owl"...). Those abilities come first, then the handler
     */
    public CreaturePowerDefinition includePower(ResourceLocation entityId) {
        includes.add(new Include(entityId, Collections.<ResourceLocation>emptySet()));
        return this;
    }

    /**
     * The power also does the abilities of that creature's power that have one of the given types (the "type" of the
     * ability in the W:R data: "witchery:fly", "witchery:drown_prevention"...), and not the other ones. For example,
     * only the passive ability of a power that also has an active one
     */
    public CreaturePowerDefinition includeAbilities(ResourceLocation entityId, Collection<ResourceLocation> abilityTypes) {
        includes.add(new Include(entityId, new LinkedHashSet<>(abilityTypes)));
        return this;
    }

    /** An include: the abilities of the power of a creature, all of them or only the ones of some types */
    public static final class Include {
        private final ResourceLocation entityId;
        private final Set<ResourceLocation> abilityTypes;

        Include(ResourceLocation entityId, Set<ResourceLocation> abilityTypes) {
            this.entityId = entityId;
            this.abilityTypes = abilityTypes;
        }

        public ResourceLocation getEntityId() {
            return entityId;
        }

        /** Empty if all the abilities are included */
        public Set<ResourceLocation> getAbilityTypes() {
            return Collections.unmodifiableSet(abilityTypes);
        }
    }

    public CreaturePowerHandler getHandler() {
        return handler;
    }

    public CreaturePowerDefinition setHandler(@Nullable CreaturePowerHandler handler) {
        this.handler = handler == null ? NO_HANDLER : handler;
        return this;
    }

    /** @return the problems of the definition. If not empty, it cannot be registered */
    public List<String> validate() {
        List<String> problems = new ArrayList<>();
        if (id == null) {
            problems.add("the power has no id");
        }
        if (sacrificeCharges < 1 || sacrificeCharges > MAX_SACRIFICE_CHARGES) {
            problems.add("sacrifice charges must be between 1 and " + MAX_SACRIFICE_CHARGES + ", not " + sacrificeCharges);
        }
        return problems;
    }

    /**
     * Builds the power that W:R uses.
     * @param basePowers gives the power that W:R has for an entity id (null if it has none)
     * @param problems receives a description of the included powers that could not be found
     */
    public CreaturePower compile(Function<ResourceLocation, CreaturePower> basePowers, List<String> problems) {
        List<CreatureAbility> abilities = new ArrayList<>();
        for (Include include : includes) {
            CreaturePower power = basePowers.apply(include.getEntityId());
            if (power == null) {
                problems.add("custom power " + id + ": cannot include '" + include.getEntityId() + "', that creature has no power");
                continue;
            }
            int included = 0;
            for (CreatureAbility ability : power.getAbilities()) {
                if (include.getAbilityTypes().isEmpty() ||
                        include.getAbilityTypes().contains(CreatureAbility.AbilitySerializer.REGISTRY.getKey(ability.getSerializer()))) {
                    abilities.add(ability);
                    included++;
                }
            }
            if (included == 0) {
                problems.add("custom power " + id + ": the power of '" + include.getEntityId() + "' has no ability of type " +
                        include.getAbilityTypes());
            }
        }
        abilities.add(new ScriptedCreatureAbility(ScriptedAbilitySerializer.INSTANCE, id));
        return new CreaturePower(sacrificeCharges, abilities);
    }

    /** Logs an exception of the handler. Only the first one for each event is logged, or a broken tick would fill the log */
    public void reportFailure(String event, Throwable error) {
        if (reportedFailures.add(event)) {
            WitcheryCompanion.logger.error("Custom creature power " + id + " failed in " + event + ". Further errors of this " +
                    "event are not logged", error);
        }
    }

}
