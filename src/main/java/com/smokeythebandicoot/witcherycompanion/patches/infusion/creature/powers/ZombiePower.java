package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.ZombieTweaks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.Potion;
import net.minecraft.util.DamageSource;

/**
 * Zombie (also in the Husk and the Stray): healing hurts and poison heals, like for the undead. Regeneration and Instant Health
 * damage the player instead of healing it, and Poison heals instead of damaging. Each health point that moves in either
 * direction drains infusion energy. The player is not undead: potions of Harming still hurt it
 * <p>
 * Regeneration and Poison keep Minecraft's limits: Regeneration hurts only while the player has more than 1 health (it
 * cannot kill, like Poison), and Poison heals only while the player is hurt. Instant Health can kill, like Harming
 */
public class ZombiePower implements CreaturePowerHandler {

    @Override
    public boolean onPotionEffect(CreaturePowerContext.PotionPulse context) {
        Potion potion = context.getPotion();
        EntityPlayer player = context.getPlayer();

        if (potion == MobEffects.REGENERATION) {
            if (player.getHealth() > 1.0F) {
                player.attackEntityFrom(DamageSource.MAGIC, 1.0F);
                drain(context, 1.0F);
            }
            return true;
        }
        if (potion == MobEffects.POISON) {
            if (player.getHealth() < player.getMaxHealth()) {
                player.heal(1.0F);
                drain(context, 1.0F);
            }
            return true;
        }
        if (potion == MobEffects.INSTANT_HEALTH) {
            // The amount that Minecraft would heal, now as damage
            int amount = (int) (context.getHealth() * (double) (4 << context.getAmplifier()) + 0.5D);
            if (context.getSource() == null) {
                player.attackEntityFrom(DamageSource.MAGIC, (float) amount);
            } else {
                player.attackEntityFrom(DamageSource.causeIndirectMagicDamage(context.getSource(), context.getIndirectSource()), (float) amount);
            }
            drain(context, amount);
            return true;
        }
        return false;
    }

    /** Drains what the health points cost, or what is left if there is not enough */
    private static void drain(CreaturePowerContext context, float healthPoints) {
        int cost = PowerMath.zombieInfusionCost(healthPoints, ZombieTweaks.zombie_infusionPerHealthPoint);
        context.consumeInfusionEnergy(Math.min(cost, context.getInfusionEnergy()));
    }

}
