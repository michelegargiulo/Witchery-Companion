package com.smokeythebandicoot.witcherycompanion.mixins_early.witchery;

import net.minecraftforge.common.MinecraftForge;
import com.smokeythebandicoot.witcherycompanion.api.content.WitcheryContentReloadEvent;
import net.msrandom.witchery.WitcheryResurrected;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mixin:
 * [Feature] Fire a WitcheryContentReloadEvent when recipes are updated
 */
@Mixin(WitcheryResurrected.Companion.class)
public abstract class WitcheryResurrected_CompanionMixin {

    @Inject(method = "reloadRecipes", remap = false, at = @At("TAIL"))
    private void fireRecipesReloadEvent(CallbackInfo ci) {
        MinecraftForge.EVENT_BUS.post(new WitcheryContentReloadEvent(WitcheryContentReloadEvent.EContentType.CAULDRON_RECIPES));
    }

}
