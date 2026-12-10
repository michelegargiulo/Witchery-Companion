package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature;

import com.smokeythebandicoot.witcherycompanion.api.CreaturePowerApi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.PotionEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/**
 * Forge events that the custom creature powers listen to, on the player that has them. W:R only gives its abilities the
 * events where the player is hurt or falls.
 */
public class CreaturePowerEventHandler {

    public static final CreaturePowerEventHandler INSTANCE = new CreaturePowerEventHandler();

    private CreaturePowerEventHandler() { }

    /** The player hurts a creature */
    @SubscribeEvent
    public void onLivingHurt(LivingHurtEvent event) {
        if (!(event.getSource().getTrueSource() instanceof EntityPlayer)) return;
        EntityPlayer attacker = (EntityPlayer) event.getSource().getTrueSource();
        // The events where the player is the victim are W:R's (CreatureAbility.onDamage)
        if (attacker.world.isRemote || attacker == event.getEntityLiving() || !CreaturePowerApi.isEnabled()) return;
        CreaturePowerDispatcher.dispatchAttack(attacker, event);
    }

    /** An effect is applied to the player */
    @SubscribeEvent
    public void onPotionApplicable(PotionEvent.PotionApplicableEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayer) || event.getEntityLiving().world.isRemote || !CreaturePowerApi.isEnabled()) return;
        if (CreaturePowerDispatcher.dispatchPotionApplicable((EntityPlayer) event.getEntityLiving(), event.getPotionEffect())) {
            event.setResult(Event.Result.DENY);
        }
    }

}
