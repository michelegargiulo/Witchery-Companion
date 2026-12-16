package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature;

import com.smokeythebandicoot.witcherycompanion.WitcheryCompanion;
import com.smokeythebandicoot.witcherycompanion.api.CreaturePowerApi;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CompositeHandler;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerDefinition;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.CaveSpiderPower;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.DrownGuardPower;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.EndermanPower;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.EndermiteEvents;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.EndermitePower;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.EvokerPower;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.HobgoblinPower;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.HuntedMobsEvents;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.HuskPower;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.ParrotPower;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.PolarBearPower;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.ShulkerPower;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.VexPower;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.ZombiePower;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;

import java.util.Collections;
import java.util.List;

/**
 * The extra creature powers of Witchery: Companion, built with the Creature Powers API like any other mod or script
 * would. They are registered before the scripts run, so a script can remove or replace any of them
 * (CreaturePowers.remove / associate): these are registered as defaults, which the operations of the API always override. Every power that is not a copy of another one is the power of the data of W:R of
 * a creature (its abilities) plus the handler of the power.
 */
public final class ExtendedCreaturePowers {

    private static final ResourceLocation HORSE = id("minecraft:horse");
    private static final ResourceLocation ZOMBIE = id("minecraft:zombie");
    private static final ResourceLocation SKELETON = id("minecraft:skeleton");
    private static final ResourceLocation SPIDER = id("minecraft:spider");
    private static final ResourceLocation BAT = id("minecraft:bat");
    private static final ResourceLocation ENDERMAN = id("minecraft:enderman");

    private ExtendedCreaturePowers() { }

    public static void register() {
        // The same power of W:R as another creature: the very same power, so the charges of both stack
        if (CreaturePowersTweaks.LlamaTweaks.llama_enabled) CreaturePowerApi.associateDefault(id("minecraft:llama"), HORSE);
        if (CreaturePowersTweaks.MuleTweaks.mule_enabled) CreaturePowerApi.associateDefault(id("minecraft:mule"), HORSE);
        if (CreaturePowersTweaks.DonkeyTweaks.donkey_enabled) CreaturePowerApi.associateDefault(id("minecraft:donkey"), HORSE);
        // The Zombie of the data of W:R, without what this mod adds to the Zombie
        if (CreaturePowersTweaks.VindicatorTweaks.vindicator_enabled) CreaturePowerApi.associateDefault(id("minecraft:vindication_illager"), ZOMBIE);

        // Horse, and the lesser underwater respiration of the Skeleton (its other ability, shooting arrows, is not included)
        if (CreaturePowersTweaks.SkeletonHorseTweaks.skeletonHorse_enabled)
            add("minecraft:skeleton_horse", new CreaturePowerDefinition(power("skeleton_horse"))
                    .includePower(HORSE)
                    .includeAbilities(SKELETON, Collections.singleton(id("witchery:drown_prevention"))), null);

        if (CreaturePowersTweaks.HobgoblinTweaks.hobgoblin_enabled)
            add("witchery:goblin", new CreaturePowerDefinition(power("hobgoblin")), new HobgoblinPower());

        if (CreaturePowersTweaks.PolarBearTweaks.polarBear_enabled)
            add("minecraft:polar_bear", new CreaturePowerDefinition(power("polar_bear")), new PolarBearPower());

        // Only the passive ability of the Bat (flying): the other one is the night vision that the bat gives on activation
        if (CreaturePowersTweaks.ParrotTweaks.parrot_enabled)
            add("minecraft:parrot", new CreaturePowerDefinition(power("parrot"))
                    .includeAbilities(BAT, Collections.singleton(id("witchery:fly"))), new ParrotPower());

        if (CreaturePowersTweaks.EndermanTweaks.enderman_enabled)
            add("minecraft:enderman", new CreaturePowerDefinition(power("enderman")).includePower(ENDERMAN), new EndermanPower());

        if (CreaturePowersTweaks.EvokerTweaks.evoker_enabled)
            add("minecraft:evocation_illager", new CreaturePowerDefinition(power("evoker")).includePower(ZOMBIE), new EvokerPower());

        if (CreaturePowersTweaks.GuardianTweaks.guardian_enabled)
            add("minecraft:guardian", new CreaturePowerDefinition(power("guardian")), new DrownGuardPower());

        // Zombie, Husk and Stray have the Zombie's reversed healing
        if (CreaturePowersTweaks.ZombieTweaks.zombie_enabled)
            add("minecraft:zombie", new CreaturePowerDefinition(power("zombie")).includePower(ZOMBIE), new ZombiePower());

        if (CreaturePowersTweaks.HuskTweaks.husk_enabled)
            add("minecraft:husk", new CreaturePowerDefinition(power("husk")).includePower(ZOMBIE),
                    new CompositeHandler(new ZombiePower(), new HuskPower()));

        if (CreaturePowersTweaks.StrayTweaks.stray_enabled)
            add("minecraft:stray", new CreaturePowerDefinition(power("stray"))
                    .includePower(ZOMBIE)
                    .setSacrificeCharges(CreaturePowersTweaks.StrayTweaks.stray_sacrificeCharges),
                    new CompositeHandler(new ZombiePower(), new DrownGuardPower()));

        // Everything the Spider does, and then some
        if (CreaturePowersTweaks.CaveSpiderTweaks.caveSpider_enabled)
            add("minecraft:cave_spider", new CreaturePowerDefinition(power("cave_spider")).includePower(SPIDER), new CaveSpiderPower());

        if (CreaturePowersTweaks.ShulkerTweaks.shulker_enabled)
            add("minecraft:shulker", new CreaturePowerDefinition(power("shulker")), new ShulkerPower());

        if (CreaturePowersTweaks.EndermiteTweaks.endermite_enabled) {
            add("minecraft:endermite", new CreaturePowerDefinition(EndermitePower.ID), new EndermitePower());
            MinecraftForge.EVENT_BUS.register(EndermiteEvents.INSTANCE);
            MinecraftForge.EVENT_BUS.register(HuntedMobsEvents.INSTANCE);
        }

        if (CreaturePowersTweaks.VexTweaks.vex_enabled)
            add("minecraft:vex", new CreaturePowerDefinition(power("vex")), new VexPower());
    }

    private static void add(String entityId, CreaturePowerDefinition definition, CreaturePowerHandler handler) {
        definition.setHandler(handler);
        List<String> problems = CreaturePowerApi.registerPower(definition);
        if (!problems.isEmpty()) {
            WitcheryCompanion.logger.error("Could not add the creature power {}: {}", definition.getId(), problems);
            return;
        }
        CreaturePowerApi.associateDefault(id(entityId), definition.getId());
    }

    private static ResourceLocation power(String name) {
        return new ResourceLocation(WitcheryCompanion.MODID, name);
    }

    private static ResourceLocation id(String id) {
        return new ResourceLocation(id);
    }

}
