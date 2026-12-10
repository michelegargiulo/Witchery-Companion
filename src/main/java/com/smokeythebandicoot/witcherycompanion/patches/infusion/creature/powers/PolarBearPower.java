package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.CreaturePowersTweaks;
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
        player.addPotionEffect(new PotionEffect(MobEffects.WATER_BREATHING, CreaturePowersTweaks.polarBear_effectDuration,
                CreaturePowersTweaks.polarBear_waterBreathingAmplifier));
        player.addPotionEffect(new PotionEffect(MobEffects.STRENGTH, CreaturePowersTweaks.polarBear_effectDuration,
                CreaturePowersTweaks.polarBear_strengthAmplifier));
    }

    /** The movement of the player is decided by its client, so the boost is applied there (like the swim boost of Witchery) */
    @Override
    public void onClientTick(CreaturePowerContext context) {
        EntityPlayer player = context.getPlayer();
        if (!player.isInWater() || (player.moveForward == 0 && player.moveStrafing == 0)) return;
        double boost = CreaturePowersTweaks.polarBear_swimBoost;
        player.motionX *= boost;
        player.motionZ *= boost;
    }

}
