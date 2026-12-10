package com.smokeythebandicoot.witcherycompanion.mixins.witchery.infusion;

import com.smokeythebandicoot.witcherycompanion.api.CreaturePowerApi;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.CreaturePowerDispatcher;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.msrandom.witchery.infusion.InfernalInfusion;
import net.msrandom.witchery.infusion.Infusion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mixins:
 * [Integration] Creature Powers API: second activation of the creature powers, with the Witch's Hand released while sneaking
 */
@Mixin(InfernalInfusion.class)
public abstract class InfernalInfusionMixin {

    /** W:R uses the release of the Witch's Hand while sneaking to command the enslaved creatures, and never activates the
     * creature power. The custom powers can take that action: if they do, W:R's one is skipped **/
    @Inject(method = "onPlayerStoppedUsing", remap = false, cancellable = true, at = @At("HEAD"))
    private void witcherycompanion$sneakActivateCreaturePower(ItemStack stack, World world, EntityPlayer player, int timeLeft, CallbackInfo ci) {
        if (world.isRemote || !player.isSneaking() || !CreaturePowerApi.isEnabled()) return;
        // Same as W:R: the number of ticks that the hand was held
        int useDuration = ((Infusion) (Object) this).getMaxItemUseDuration() - timeLeft;
        if (CreaturePowerDispatcher.dispatchSneakActivation(world, player, useDuration)) ci.cancel();
    }

}
