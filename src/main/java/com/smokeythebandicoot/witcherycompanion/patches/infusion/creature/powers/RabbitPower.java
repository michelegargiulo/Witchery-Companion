package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.RabbitTweaks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

/**
 * Rabbit: Jump Boost on activation, passive powers include halved fall damage (consumes
 * infusion energy per damage taken) and increased damage taken
 */
public class RabbitPower implements CreaturePowerHandler {

    @Override
    public void onActivate(CreaturePowerContext.Activation context) {
        EntityPlayer player = context.getPlayer();
        player.addPotionEffect(new PotionEffect(MobEffects.JUMP_BOOST, RabbitTweaks.rabbit_jumpBoostDuration, RabbitTweaks.rabbit_jumpBoostAmplifier));
    }

    @Override
    public void onHurt(CreaturePowerContext.Hurt context) {
        LivingHurtEvent event = context.getEvent();
        if (event.isCanceled() || event.getSource() != DamageSource.FALL) return;

        float amount = event.getAmount();
        float desiredAbsorption = amount * RabbitTweaks.rabbit_absorbedFallDamagePercent;
        float affordableAbsorption = context.getInfusionEnergy() / RabbitTweaks.rabbit_energyPerDamageUnit;
        float absorbedDamage = Math.min(desiredAbsorption, affordableAbsorption);

        int energySpent = (int)Math.ceil(absorbedDamage * RabbitTweaks.rabbit_energyPerDamageUnit);
        float remainingDamage = amount - absorbedDamage;

        context.consumeInfusionEnergy(energySpent);
        event.setAmount(remainingDamage);
    }
}
