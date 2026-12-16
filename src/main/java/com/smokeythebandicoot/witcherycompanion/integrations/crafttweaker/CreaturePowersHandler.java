package com.smokeythebandicoot.witcherycompanion.integrations.crafttweaker;

import com.smokeythebandicoot.witcherycompanion.api.CreaturePowerApi;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.IAction;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenDoc;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.entity.IEntityDefinition;
import net.minecraft.util.ResourceLocation;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;

import javax.annotation.Nullable;

/**
 * Creature powers of the Infernal (Nether) infusion. Entry point of the scripts: gives powers to creatures, removes
 * or replaces them, and creates custom powers (see CreaturePowerBuilder). Ids of creatures are entity ids, like
 * "twilightforest:skeleton_druid" (the namespace can be omitted for Minecraft ones). An id of a power is the id of a
 * custom power, or the id of a creature that has a power in the data of Witchery: "the power of that creature".
 */
@ModOnly(value = "witchery")
@ZenClass("mods.smokeythebandicoot.witcherycompanion.CreaturePowers")
@ZenRegister
public class CreaturePowersHandler {

    private static final String MINECRAFT = "minecraft";

    /** Checks the config switches. Scripts are not an error when the feature is off: they are just ignored, with a warning */
    static boolean enabled() {
        if (ModConfig.IntegrationConfigurations.CraftTweakerIntegration.enableCreaturePowers &&
                ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.creaturePowers_tweakEnableApi) {
            return true;
        }
        CraftTweakerAPI.logWarning("Creature Powers are disabled in the Witchery: Companion config, the script line is ignored");
        return false;
    }

    // ------------------------------------------------------------------------------------------ Associations

    @ZenMethod
    @ZenDoc(value = "The creature gives the specified power when it is sacrificed, instead of the one it has now (if any). " +
            "The power is the id of a custom power, or of a creature that has a power in Witchery (for example " +
            "\"minecraft:skeleton\": the creature gets the power of the Skeleton). Creatures that get the same power " +
            "share it, so their charges stack")
    public static void associate(IEntityDefinition entity, String powerId) {
        associate(entity.getId(), powerId);
    }

    @ZenMethod
    @ZenDoc(value = "The creature (by entity id, so it works for mods that may not be installed) gives the specified power " +
            "when it is sacrificed. See the version with an entity definition")
    public static void associate(String entityId, String powerId) {
        if (!enabled()) return;
        try {
            ResourceLocation entity = CreaturePowerApi.parseId(entityId, MINECRAFT);
            ResourceLocation power = CreaturePowerApi.parseId(powerId, MINECRAFT);
            CraftTweakerAPI.apply(new AssociatePower(entity, power));
        } catch (IllegalArgumentException e) {
            CraftTweakerAPI.logError("CreaturePowers.associate: " + e.getMessage());
        }
    }

    @ZenMethod
    @ZenDoc(value = "Same as associate: the creature gives the specified power instead of the one it has now")
    public static void replace(IEntityDefinition entity, String powerId) {
        associate(entity, powerId);
    }

    @ZenMethod
    @ZenDoc(value = "Same as associate: the creature gives the specified power instead of the one it has now")
    public static void replace(String entityId, String powerId) {
        associate(entityId, powerId);
    }

    @ZenMethod
    @ZenDoc(value = "The creature does not give any power when sacrificed")
    public static void remove(IEntityDefinition entity) {
        remove(entity.getId());
    }

    @ZenMethod
    @ZenDoc(value = "The creature (by entity id) does not give any power when sacrificed")
    public static void remove(String entityId) {
        if (!enabled()) return;
        try {
            CraftTweakerAPI.apply(new RemovePower(CreaturePowerApi.parseId(entityId, MINECRAFT)));
        } catch (IllegalArgumentException e) {
            CraftTweakerAPI.logError("CreaturePowers.remove: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------------------------------ Custom powers

    @ZenMethod
    @ZenDoc(value = "Starts a custom power. Without a namespace the id is in \"witcherycompanion:\". Set what it does with " +
            "the methods of the builder, then call register(). Then give it to creatures with associate, using its full id")
    public static CreaturePowerBuilder create(String id) {
        return new CreaturePowerBuilder(id);
    }

    // ------------------------------------------------------------------------------------------ Queries

    @ZenMethod
    @ZenDoc(value = "Id of the power that the creature gives: a custom power, or the creature whose power it is. Null if " +
            "it gives none. Only meaningful once the world is loaded, for example inside a function of a power: the data of " +
            "Witchery is read after the scripts")
    @Nullable
    public static String getPowerId(IEntityDefinition entity) {
        return getPowerId(entity.getId());
    }

    @ZenMethod
    @ZenDoc(value = "Same as the version with an entity definition, by entity id")
    @Nullable
    public static String getPowerId(String entityId) {
        try {
            ResourceLocation power = CreaturePowerApi.getPowerId(CreaturePowerApi.parseId(entityId, MINECRAFT));
            return power == null ? null : power.toString();
        } catch (IllegalArgumentException e) {
            CraftTweakerAPI.logError("CreaturePowers.getPowerId: " + e.getMessage());
            return null;
        }
    }

    // ------------------------------------------------------------------------------------------ Actions

    private static class AssociatePower implements IAction {
        private final ResourceLocation entity;
        private final ResourceLocation power;

        AssociatePower(ResourceLocation entity, ResourceLocation power) {
            this.entity = entity;
            this.power = power;
        }

        @Override
        public void apply() {
            CreaturePowerApi.associate(entity, power);
        }

        @Override
        public String describe() {
            return "Giving the creature power " + power + " to " + entity;
        }
    }

    private static class RemovePower implements IAction {
        private final ResourceLocation entity;

        RemovePower(ResourceLocation entity) {
            this.entity = entity;
        }

        @Override
        public void apply() {
            CreaturePowerApi.remove(entity);
        }

        @Override
        public String describe() {
            return "Removing the creature power of " + entity;
        }
    }

}
