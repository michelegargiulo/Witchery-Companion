package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.CaveSpiderTweaks;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;

/**
 * Cave Spider: everything the Spider does, plus resistance to poison (every Poison effect applied to the player is shortened,
 * which costs a little infusion energy), plus a chance to poison what the player hits. Undead cannot be poisoned in
 * Minecraft, so they are healed instead
 */
public class CaveSpiderPower implements CreaturePowerHandler {

    /** True while this power applies the shortened Poison itself, so the effect is not shortened again */
    private boolean reapplying = false;

    @Override
    public void onPotionApplicable(CreaturePowerContext.PotionApplicable context) {
        PotionEffect effect = context.getEffect();
        if (reapplying || effect.getPotion() != MobEffects.POISON) return;

        int cost = CaveSpiderTweaks.caveSpider_poisonResistanceInfusionCost;
        int reduced = PowerMath.shortenedDuration(effect.getDuration(), CaveSpiderTweaks.caveSpider_poisonResistance);
        if (reduced == effect.getDuration() || !context.hasInfusionEnergy(cost)) return;

        context.consumeInfusionEnergy(cost);
        context.deny();
        if (reduced <= 0) return;
        reapplying = true;
        try {
            context.getPlayer().addPotionEffect(new PotionEffect(MobEffects.POISON, reduced, effect.getAmplifier(),
                    effect.getIsAmbient(), effect.doesShowParticles()));
        } finally {
            reapplying = false;
        }
    }

    @Override
    public void onAttack(CreaturePowerContext.Attack context) {
        if (context.getWorld().rand.nextDouble() >= CaveSpiderTweaks.caveSpider_poisonChance) return;

        EntityLivingBase target = context.getTarget();
        if (target.isEntityUndead()) {
            target.heal((float) CaveSpiderTweaks.caveSpider_undeadHeal);
        } else {
            target.addPotionEffect(new PotionEffect(MobEffects.POISON, CaveSpiderTweaks.caveSpider_poisonDuration,
                    CaveSpiderTweaks.caveSpider_poisonAmplifier));
        }
    }

}
