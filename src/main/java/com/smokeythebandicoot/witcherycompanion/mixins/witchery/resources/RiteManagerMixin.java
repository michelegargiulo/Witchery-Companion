package com.smokeythebandicoot.witcherycompanion.mixins.witchery.resources;

import net.minecraftforge.common.MinecraftForge;
import com.smokeythebandicoot.witcherycompanion.api.content.WitcheryContentReloadEvent;
import com.google.gson.JsonElement;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.smokeythebandicoot.witcherycompanion.api.CustomRiteApi;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import com.smokeythebandicoot.witcherycompanion.patches.rite.ForestationRites;
import com.smokeythebandicoot.witcherycompanion.utils.TeleportationRiteUtils;
import net.minecraft.resources.ResourceManager;
import net.minecraft.util.ResourceLocation;
import net.msrandom.witchery.resources.RiteManager;
import net.msrandom.witchery.rite.Rite;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * Mixin:
 * [Tweak] Disable Rite of Prior Incarnation
 * [Tweak] Teleportation Rites: optionally removes the fixed power cost of the teleportation rites
 * [Feature] Fires a WitcheryContentReloadEvent when rites are updated
 * [Integration] CraftTweaker Custom Rites: custom rites are appended to the rite data that is about to be loaded, and are
 *      not replaced by the copy received from the server when client and server share the RiteManager (singleplayer)
 */
@Mixin(RiteManager.class)
public abstract class RiteManagerMixin {

    /** Injects into while iteration that uses iterator to check if the current element has the
     * Rite of Prior Incarnation key and skips the iteration calling iterator.next() if the rite is disabled **/
    @WrapOperation(method = "apply(Ljava/util/Map;Lnet/minecraft/resources/ResourceManager;)V", remap = false,
            at = @At(value = "INVOKE", target = "Ljava/util/Iterator;next()Ljava/lang/Object;", remap = false,ordinal = 0))
    private Object skipPriorIncarnationWithTMG(Iterator<Map.Entry<ResourceLocation, ? extends JsonElement>> instance, Operation<Map.Entry<ResourceLocation, ?>> original) {
        Object result = original.call(instance);

        if (ModConfig.PatchesConfiguration.RiteEffectsTweaks.PriorIncarnationTweaks.priorIncarnation_tweakDisableRite) {
            Map.Entry<ResourceLocation, ?> entry = (Map.Entry<ResourceLocation, ?>) result;
            if (entry.getKey().getPath().equals("curse/prior_incarnation")) {

                // Skip the rite and continue to next iteration calling iterator.next()
                return instance.next();
            }
        }
        return result;
    }

    /** Right before the parsed rites are sent to the clients, removes the fixed power cost of teleportation rites (if
     * enabled), so that both the server and the clients (rite matching, book description) agree on the rite **/
    @Inject(method = "apply(Ljava/util/Map;Lnet/minecraft/resources/ResourceManager;)V", remap = false,
            at = @At(value = "INVOKE", remap = false,
                    target = "Lnet/msrandom/witchery/network/WitcheryNetworkChannel;sendToAll(Lnet/msrandom/witchery/network/WitcheryNetworkPacket;)V"))
    private void witcherycompanion$removeTeleportationBasePowerCost(Map<ResourceLocation, ? extends JsonElement> value, ResourceManager resourceManager, CallbackInfo ci) {
        TeleportationRiteUtils.removeBasePowerCost(RiteManager.INSTANCE);
    }

    /** Appends the additional forestation rites (see ForestationRites) and the custom rites (see CustomRiteApi) to the rite
     * data that RiteManager.apply() is about to parse. This way W:R parses sacrifices, circles, conditions and names
     * exactly as it does for its own rites. The forestation rites go first, so that custom rites can be inserted after them **/
    @ModifyVariable(method = "apply(Ljava/util/Map;Lnet/minecraft/resources/ResourceManager;)V", remap = false,
            at = @At("HEAD"), argsOnly = true)
    private Map<ResourceLocation, ? extends JsonElement> witcherycompanion$appendCustomRites(Map<ResourceLocation, ? extends JsonElement> value) {
        value = ForestationRites.appendRites(value);
        if (!ModConfig.IntegrationConfigurations.CraftTweakerIntegration.enableCustomRites) {
            return value;
        }
        return CustomRiteApi.appendCustomRites(value);
    }

    /** When apply() finished, remembers the custom rites that W:R parsed (see CustomRiteApi.restoreParsedRites) **/
    @Inject(method = "apply(Ljava/util/Map;Lnet/minecraft/resources/ResourceManager;)V", remap = false, at = @At("RETURN"))
    private void witcherycompanion$rememberCustomRites(Map<ResourceLocation, ? extends JsonElement> value, ResourceManager resourceManager, CallbackInfo ci) {
        if (ModConfig.IntegrationConfigurations.CraftTweakerIntegration.enableCustomRites && !CustomRiteApi.isEmpty()) {
            CustomRiteApi.rememberParsedRites(RiteManager.INSTANCE.getRiteMap());
        }
    }

    /** In the singleplayer the client shares the RiteManager with the server: the rites received from the server must not
     * replace the custom rites that the server parsed, or their ingredients would lose NBT, metadata and conditions **/
    @ModifyVariable(method = "updateRites$WitcheryResurrected", remap = false, at = @At("HEAD"), argsOnly = true)
    private Map<ResourceLocation, List<Rite>> witcherycompanion$keepServerCustomRites(Map<ResourceLocation, List<Rite>> incoming) {
        if (!ModConfig.IntegrationConfigurations.CraftTweakerIntegration.enableCustomRites) return incoming;
        return CustomRiteApi.restoreParsedRites(incoming);
    }

    /** Injects at the end of apply() in RiteManager when it finished reloading all the rites, and fires an event **/
    @Inject(method = "apply(Ljava/util/Map;Lnet/minecraft/resources/ResourceManager;)V", remap = false, at = @At("RETURN"))
    private void fireRitesReloadEvent(Map<ResourceLocation, ? extends JsonElement> value, ResourceManager resourceManager, CallbackInfo ci) {
        MinecraftForge.EVENT_BUS.post(new WitcheryContentReloadEvent(WitcheryContentReloadEvent.EContentType.RITES));
    }

    /** Injects at the end of updateRites() (rites received from the server), and fires an event **/
    @Inject(method = "updateRites$WitcheryResurrected", remap = false, at = @At("RETURN"))
    private void fireRitesReloadEventInUpdate(Map<ResourceLocation, List<Rite>> map, CallbackInfo ci) {
        MinecraftForge.EVENT_BUS.post(new WitcheryContentReloadEvent(WitcheryContentReloadEvent.EContentType.RITES));
    }

}
