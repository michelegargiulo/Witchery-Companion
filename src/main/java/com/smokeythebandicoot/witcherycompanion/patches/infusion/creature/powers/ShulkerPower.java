package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.ShulkerTweaks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/**
 * Shulker: immune to Levitation, except what this power gives. While the player holds right-click with the Witch's Hand it
 * levitates, moving as slowly as when sneaking. Each activation costs a charge: it is the charge that W:R spends when the hand
 * is released, so a player without a charge (or without infusion energy) cannot start levitating. The levitation is the
 * Levitation effect of Minecraft, which the server accepts from a player without any special rule
 */
public class ShulkerPower implements CreaturePowerHandler {

    /** Ticks that each application of the effect lasts, and how often it is renewed: short, so it stops by itself if the power is lost */
    private static final int EFFECT_TICKS = 8;
    private static final int RENEW_TICKS = 4;

    /** Players that were holding the hand on the previous tick */
    private final Set<EntityPlayer> holding = Collections.newSetFromMap(new WeakHashMap<EntityPlayer, Boolean>());
    /** True while this power applies Levitation itself, so the immunity does not deny it */
    private boolean applying = false;

    @Override
    public void onPotionApplicable(CreaturePowerContext.PotionApplicable context) {
        if (!applying && context.getEffect().getPotion() == MobEffects.LEVITATION) {
            context.deny();
        }
    }

    @Override
    public void onServerTick(CreaturePowerContext context) {
        EntityPlayer player = context.getPlayer();
        if (context.isUsingWitchHand()) {
            if (holding.add(player) && (!context.hasCharges(1) || !context.hasInfusionEnergy(1))) {
                // Releasing the hand is what makes W:R fail the activation and play the failure sound
                holding.remove(player);
                player.stopActiveHand();
                return;
            }
            if (player.ticksExisted % RENEW_TICKS == 0 || !player.isPotionActive(MobEffects.LEVITATION)) {
                applying = true;
                try {
                    player.addPotionEffect(new PotionEffect(MobEffects.LEVITATION, EFFECT_TICKS,
                            ShulkerTweaks.shulker_levitationAmplifier, true, false));
                } finally {
                    applying = false;
                }
            }
        } else if (holding.remove(player)) {
            player.removePotionEffect(MobEffects.LEVITATION);
        }
    }

    /** Same as sneaking, while levitating. Client */
    @Override
    public float getInputMultiplier(CreaturePowerContext context) {
        if (context.isUsingWitchHand() && context.getPlayer().isPotionActive(MobEffects.LEVITATION)) {
            return (float) ShulkerTweaks.shulker_movementMultiplier;
        }
        return 1.0F;
    }

}
