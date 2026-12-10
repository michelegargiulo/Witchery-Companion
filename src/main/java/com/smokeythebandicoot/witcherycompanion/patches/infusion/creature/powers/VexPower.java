package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.CreaturePowersTweaks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;

/**
 * Vex: takes and deals double damage. Activating the power makes the player intangible for 3 seconds: it flies and goes through
 * any block, and it ends by spending all the infusion energy. The activation is refused if the player has a negative effect.
 * See Intangibility for how it ends
 */
public class VexPower implements CreaturePowerHandler {

    @Override
    public int getActivationCost(CreaturePowerContext.Activation context) {
        EntityPlayer player = context.getPlayer();
        if (Intangibility.isPhasing(player) || hasNegativeEffect(player)) {
            context.deny();
        }
        return 0;
    }

    @Override
    public void onActivate(CreaturePowerContext.Activation context) {
        Intangibility.begin(context.getPlayer(), CreaturePowersTweaks.vex_phaseDuration);
        context.consumeInfusionEnergy(context.getInfusionEnergy());
    }

    @Override
    public void onHurt(CreaturePowerContext.Hurt context) {
        context.getEvent().setAmount((float) (context.getEvent().getAmount() * CreaturePowersTweaks.vex_damageTakenMultiplier));
    }

    @Override
    public void onAttack(CreaturePowerContext.Attack context) {
        context.getEvent().setAmount((float) (context.getEvent().getAmount() * CreaturePowersTweaks.vex_damageGivenMultiplier));
    }

    private static boolean hasNegativeEffect(EntityPlayer player) {
        for (PotionEffect effect : player.getActivePotionEffects()) {
            if (effect.getPotion().isBadEffect()) return true;
        }
        return false;
    }

}
