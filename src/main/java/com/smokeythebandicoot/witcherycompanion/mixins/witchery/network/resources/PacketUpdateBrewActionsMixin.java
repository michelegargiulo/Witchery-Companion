package com.smokeythebandicoot.witcherycompanion.mixins.witchery.network.resources;

import net.minecraftforge.common.MinecraftForge;
import com.smokeythebandicoot.witcherycompanion.api.content.WitcheryContentReloadEvent;
import com.smokeythebandicoot.witcherycompanion.api.brewing.BrewRegistry;
import net.minecraft.entity.player.EntityPlayer;
import net.msrandom.witchery.network.WitcheryNetworkPacket;
import net.msrandom.witchery.network.resources.PacketUpdateBrewActions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mixins:
 * [Feature] Updates BrewRegistry immediately after BrewActions are reloaded, and fires a WitcheryContentReloadEvent
 */
@Mixin(PacketUpdateBrewActions.class)
public abstract class PacketUpdateBrewActionsMixin implements WitcheryNetworkPacket {

    @Inject(method = "apply", remap = false, at = @At("TAIL"))
    private void reloadBrewRegistryOnApply(EntityPlayer player, CallbackInfo ci) {
        BrewRegistry.reloadRegistries();
        MinecraftForge.EVENT_BUS.post(new WitcheryContentReloadEvent(WitcheryContentReloadEvent.EContentType.BREW_ACTIONS));
    }

}
