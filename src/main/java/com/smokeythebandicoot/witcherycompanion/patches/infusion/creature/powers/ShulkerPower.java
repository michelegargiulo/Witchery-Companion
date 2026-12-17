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
 * Shulker: while the player holds right-click with the Witch's Hand it levitates, moving as slowly as when sneaking, and it takes
 * no fall damage (it would be killed by the first touch of the ground). Levitating costs infusion energy every second. Each
 * activation costs a charge: it is the charge that W:R spends when the hand is released, so a player without a charge (or
 * without infusion energy) cannot start levitating. The levitation is the Levitation effect of Minecraft, which the server
 * accepts from a player without any special rule.
 * <p>
 * It is also immune to the Levitation of the Shulker bullets (and of anything else): each time that it cancels one, it costs
 * charges. A player without them gets the effect.
 */
public class ShulkerPower implements CreaturePowerHandler {

    /** Ticks that each application of the effect lasts, and how often it is renewed: short, so it stops by itself if the power is lost */
    private static final int EFFECT_TICKS = 8;
    private static final int RENEW_TICKS = 4;
    /** Ticks of a second: the infusion energy is paid at the start of each one */
    private static final int SECOND = 20;

    /** Players that were holding the hand on the previous tick */
    private final Set<EntityPlayer> holding = Collections.newSetFromMap(new WeakHashMap<EntityPlayer, Boolean>());
    /** True while this power applies Levitation itself, so the immunity does not deny it */
    private boolean applying = false;

    /** Cancelling a Levitation costs charges. Without them the effect is applied: the immunity needs to be paid */
    @Override
    public void onPotionApplicable(CreaturePowerContext.PotionApplicable context) {
        if (applying || context.getEffect().getPotion() != MobEffects.LEVITATION) return;
        if (context.consumeCharges(ShulkerTweaks.shulker_chargesPerCancelledLevitation)) {
            context.deny();
        }
    }

    /** Both sides: the client predicts the fall too */
    @Override
    public void onFall(CreaturePowerContext.Fall context) {
        if (ShulkerTweaks.shulker_fallDamageImmunity) {
            context.getEvent().setCanceled(true);
        }
    }

    @Override
    public void onServerTick(CreaturePowerContext context) {
        EntityPlayer player = context.getPlayer();
        if (!context.isUsingWitchHand()) {
            if (holding.remove(player)) {
                player.removePotionEffect(MobEffects.LEVITATION);
            }
            return;
        }

        boolean started = holding.add(player);
        int cost = ShulkerTweaks.shulker_infusionCostPerSecond;
        // The energy of every second is paid when the second starts (and at the start). The energy that the release of the hand
        // costs (1) is always kept, so letting go of the hand never fails for lack of energy
        if (started || (cost > 0 && player.getItemInUseMaxCount() % SECOND == 0)) {
            boolean affordable = context.hasInfusionEnergy(cost + 1) && (!started || context.hasCharges(1));
            if (!affordable) {
                // Releasing the hand is what makes W:R fail the activation and play the failure sound
                holding.remove(player);
                player.stopActiveHand();
                player.removePotionEffect(MobEffects.LEVITATION);
                return;
            }
            context.consumeInfusionEnergy(cost);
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
