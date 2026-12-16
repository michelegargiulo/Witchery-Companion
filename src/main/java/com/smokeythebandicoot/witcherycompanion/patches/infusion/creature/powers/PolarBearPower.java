package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.PolarBearTweaks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;

/**
 * Polar Bear: activating the power (which spends the charge that any activation costs) gives Water Breathing I and
 * Strength II for 30 seconds. Passive: swims faster
 */
public class PolarBearPower implements CreaturePowerHandler {

    @Override
    public void onActivate(CreaturePowerContext.Activation context) {
        EntityPlayer player = context.getPlayer();
        player.addPotionEffect(new PotionEffect(MobEffects.WATER_BREATHING, PolarBearTweaks.polarBear_effectDuration,
                PolarBearTweaks.polarBear_waterBreathingAmplifier));
        player.addPotionEffect(new PotionEffect(MobEffects.STRENGTH, PolarBearTweaks.polarBear_effectDuration,
                PolarBearTweaks.polarBear_strengthAmplifier));
    }

    /**
     * The movement of the player is decided by its client, so the boost is applied there. It adds a part of the acceleration
     * that swimming gives, in the direction of the keys: the player is as controllable as without the power, and the top speed
     * grows by the same part (1.3 is 30% faster). Multiplying the speed instead would make the player keep its momentum and
     * barely react to the keys
     */
    @Override
    public void onClientTick(CreaturePowerContext context) {
        EntityPlayer player = context.getPlayer();
        if (!player.isInWater() || (player.moveForward == 0 && player.moveStrafing == 0)) return;
        player.moveRelative(player.moveStrafing, 0.0F, player.moveForward,
                PowerMath.SWIM_ACCELERATION * (float) (PolarBearTweaks.polarBear_swimBoost - 1.0));
    }

}
