package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.GuardianTweaks;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

/**
 * Guardian and Stray: breathe underwater. The air goes down as usual, and when it runs out and the player would start to
 * drown, it is restored (the drowning is prevented) at the cost of a creature charge and infusion energy. It only reacts to
 * the drowning damage, so it works with mods that change how the air is restored when the head leaves the water
 */
public class DrownGuardPower implements CreaturePowerHandler {

    @Override
    public void onHurt(CreaturePowerContext.Hurt context) {
        LivingHurtEvent event = context.getEvent();
        if (event.isCanceled() || event.getSource() != DamageSource.DROWN) return;

        int charges = GuardianTweaks.guardian_chargeCost;
        int energy = GuardianTweaks.guardian_infusionCost;
        if (!context.hasCharges(charges) || !context.hasInfusionEnergy(energy)) return;

        context.consumeCharges(charges);
        context.consumeInfusionEnergy(energy);
        context.getPlayer().setAir(GuardianTweaks.guardian_airRestored);
        event.setCanceled(true);
    }

}
