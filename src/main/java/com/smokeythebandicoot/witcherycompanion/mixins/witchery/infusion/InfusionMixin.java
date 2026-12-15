package com.smokeythebandicoot.witcherycompanion.mixins.witchery.infusion;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.smokeythebandicoot.witcherycompanion.api.progress.ProgressUtils;
import com.smokeythebandicoot.witcherycompanion.api.progress.WitcheryProgressEvent;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import net.minecraft.entity.player.EntityPlayer;
import net.msrandom.witchery.infusion.Infusion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mixins:
 * [Feature] Unlock infusion secrets
 * [Tweak] Do not remove an infusion when its energy runs out
 */
@Mixin(Infusion.class)
public abstract class InfusionMixin {

    /** W:R removes the infusion of the player (the player is "defused") when something needs more energy than the player has. With
     * the tweak the infusion stays, with the energy it has left: the failure sound still plays and the action still fails, and
     * the infusion can be recharged with the Rite of Infusion Recharge, or replaced by another one with the infusion rites **/
    @WrapOperation(method = "consumeCharges", remap = false, at = @At(value = "INVOKE", remap = false,
            target = "Lnet/msrandom/witchery/infusion/Infusion;clearInfusion(Lnet/minecraft/entity/player/EntityPlayer;)V"))
    private void witcherycompanion$keepInfusionWithoutEnergy(EntityPlayer player, Operation<Void> original) {
        if (!ModConfig.PatchesConfiguration.InfusionTweaks.infusion_tweakKeepWhenEnergyRunsOut) {
            original.call(player);
        }
    }

    /** This Mixin unlocks progress when a Player has been infused, only for the infusion they obtained **/
    @Inject(method = "infuse", remap = false, cancellable = false, at = @At(value = "INVOKE", remap = false, shift = At.Shift.AFTER,
            target = "Lnet/msrandom/witchery/infusion/Infusion;syncPlayer(Lnet/minecraft/world/World;Lnet/minecraft/entity/player/EntityPlayer;)V"))
    private void unlockInfusionSecrets(EntityPlayer player, int charges, CallbackInfo ci) {
        ProgressUtils.unlockProgress(player, ProgressUtils.getInfusionSecret((Infusion)(Object)this),
                WitcheryProgressEvent.EProgressTriggerActivity.INFUSION_OBTAINED.activityTrigger);
    }

}
