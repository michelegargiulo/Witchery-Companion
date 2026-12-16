package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.HobgoblinTweaks;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;

/** Hobgoblin: activating the power gives Haste II for 15 seconds */
public class HobgoblinPower implements CreaturePowerHandler {

    @Override
    public void onActivate(CreaturePowerContext.Activation context) {
        context.getPlayer().addPotionEffect(new PotionEffect(MobEffects.HASTE, HobgoblinTweaks.hobgoblin_hasteDuration,
                HobgoblinTweaks.hobgoblin_hasteAmplifier));
    }

}
