package com.smokeythebandicoot.witcherycompanion.mixins.witchery.resources;

import com.google.gson.JsonElement;
import com.smokeythebandicoot.witcherycompanion.WitcheryCompanion;
import com.smokeythebandicoot.witcherycompanion.api.CreaturePowerApi;
import net.minecraft.entity.Entity;
import net.minecraft.resources.ResourceManager;
import net.minecraft.util.ResourceLocation;
import net.msrandom.witchery.infusion.creature.CreaturePower;
import net.msrandom.witchery.resources.CreaturePowerManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

/**
 * Mixins:
 * [Integration] Creature Powers API: the operations of the API (powers given to other creatures, removed or replaced,
 *      custom powers) are replayed on the map that W:R fills from its data, before it logs the result and sends it to the
 *      clients. In the singleplayer, the powers received from the server do not replace the ones of the server
 */
@Mixin(CreaturePowerManager.class)
public abstract class CreaturePowerManagerMixin {

    /** At the end of the loop of apply(), just before W:R logs how many powers it loaded (the only Logger.info of the
     * method) and sends the map to everybody. The map is the final one of W:R: the operations of the API see all the powers
     * that the data has, and the clients receive the result **/
    @Inject(method = "apply(Ljava/util/Map;Lnet/minecraft/resources/ResourceManager;)V", remap = false,
            at = @At(value = "INVOKE", remap = false, target = "Lorg/apache/logging/log4j/Logger;info(Ljava/lang/String;)V"))
    private void witcherycompanion$applyCreaturePowerOperations(Map<ResourceLocation, ? extends JsonElement> value,
                                                                ResourceManager resourceManager, CallbackInfo ci) {
        if (!CreaturePowerApi.isEnabled()) return;
        try {
            CreaturePowerApi.applyOperations(CreaturePowerManager.INSTANCE.getCreaturePowers());
        } catch (RuntimeException e) {
            // W:R must be able to load its data even if a script of the API is broken
            WitcheryCompanion.logger.error("Could not apply the Creature Powers API to the creature powers of Witchery: Resurrected", e);
        }
    }

    /** In the singleplayer the client shares the CreaturePowerManager with the server: the map that the server sends is
     * rebuilt from the packet, and every creature would get its own copy of a power that the API shared between them **/
    @ModifyVariable(method = "deserializePowers$WitcheryResurrected", remap = false, at = @At("HEAD"), argsOnly = true)
    private Map<Class<? extends Entity>, CreaturePower> witcherycompanion$keepServerCreaturePowers(Map<Class<? extends Entity>, CreaturePower> incoming) {
        if (!CreaturePowerApi.isEnabled()) return incoming;
        return CreaturePowerApi.restoreServerPowers(incoming);
    }

}
