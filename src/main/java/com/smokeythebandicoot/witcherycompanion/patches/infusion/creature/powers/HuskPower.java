package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.HuskTweaks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.util.FoodStats;

/**
 * Husk: immune to Hunger. Activating the power refills hunger and saturation completely, spending infusion energy for each
 * hunger point refilled (and the charge that any activation costs). The activation is refused, without spending anything,
 * if there is nothing to refill or the energy is not enough
 */
public class HuskPower implements CreaturePowerHandler {

    @Override
    public void onPotionApplicable(CreaturePowerContext.PotionApplicable context) {
        if (context.getEffect().getPotion() == MobEffects.HUNGER) {
            context.deny();
        }
    }

    @Override
    public int getActivationCost(CreaturePowerContext.Activation context) {
        FoodStats food = context.getPlayer().getFoodStats();
        boolean nothingToRefill = food.getFoodLevel() >= PowerMath.FULL_HUNGER && food.getSaturationLevel() >= PowerMath.FULL_HUNGER;
        // +1: the energy that every activation costs, which W:R charges before the hunger is refilled
        if (nothingToRefill || !context.hasInfusionEnergy(cost(food) + 1)) {
            context.deny();
        }
        return 0;
    }

    @Override
    public void onActivate(CreaturePowerContext.Activation context) {
        EntityPlayer player = context.getPlayer();
        FoodStats food = player.getFoodStats();
        if (!context.consumeInfusionEnergy(cost(food))) return;
        food.setFoodLevel(PowerMath.FULL_HUNGER);
        food.setFoodSaturationLevel(PowerMath.FULL_HUNGER);
    }

    private static int cost(FoodStats food) {
        return PowerMath.huskInfusionCost(food.getFoodLevel(), HuskTweaks.husk_infusionPerHungerPoint);
    }

}
