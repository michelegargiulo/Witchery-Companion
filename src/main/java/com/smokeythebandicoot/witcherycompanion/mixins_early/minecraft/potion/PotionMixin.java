package com.smokeythebandicoot.witcherycompanion.mixins_early.minecraft.potion;

import com.smokeythebandicoot.witcherycompanion.api.CreaturePowerApi;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.CreaturePowerDispatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;

/**
 * Mixins:
 * [Integration] Creature Powers API: lets the creature powers of the player take over what an effect does to it (the Zombie
 *      power turns healing into damage and poison into healing). Nothing happens unless the player has such a power
 */
@Mixin(Potion.class)
public abstract class PotionMixin {

    /** Effects that act every few ticks: Regeneration, Poison... **/
    @Inject(method = "performEffect", remap = true, cancellable = true, at = @At("HEAD"))
    private void witcherycompanion$creaturePowerPerformEffect(EntityLivingBase entity, int amplifier, CallbackInfo ci) {
        if (witcherycompanion$handled(entity, amplifier, 1.0, null, null)) ci.cancel();
    }

    /** Instant effects: Instant Health, Instant Damage **/
    @Inject(method = "affectEntity", remap = true, cancellable = true, at = @At("HEAD"))
    private void witcherycompanion$creaturePowerAffectEntity(@Nullable Entity source, @Nullable Entity indirectSource,
                                                             EntityLivingBase entity, int amplifier, double health, CallbackInfo ci) {
        if (witcherycompanion$handled(entity, amplifier, health, source, indirectSource)) ci.cancel();
    }

    private boolean witcherycompanion$handled(EntityLivingBase entity, int amplifier, double health, @Nullable Entity source, @Nullable Entity indirectSource) {
        if (!(entity instanceof EntityPlayer) || entity.world.isRemote || !CreaturePowerApi.isEnabled()) return false;
        return CreaturePowerDispatcher.dispatchPotionEffect((EntityPlayer) entity, (Potion) (Object) this, amplifier, health, source, indirectSource);
    }

}
