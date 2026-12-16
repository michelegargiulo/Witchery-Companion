package com.smokeythebandicoot.witcherycompanion.mixins.witchery.client.ClientEvents;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.client.CreaturePowerIcons;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.util.ResourceLocation;
import net.msrandom.witchery.common.InfusionPower;
import net.msrandom.witchery.extensions.PlayerExtendedData;
import net.msrandom.witchery.infusion.creature.CreaturePowerData;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.injection.Redirect;
import net.msrandom.witchery.client.ClientEvents;
import net.msrandom.witchery.client.RenderInfusionEnergyBar;
import net.msrandom.witchery.infusion.Infusion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Mixins:
 * [Tweak] Move Infusion energy bar
 * [Tweak] Move Infusion creature power bar
 * [Tweak] Move Vampire Abilities into keybinds
 * [Integration] Creature Powers API: icon of the creature power bar for creatures that were given the power of another
 *      creature, or a custom power, and a fallback icon for creatures that have none
 * [Tweak] Draw the Infusion Energy Bar empty when the infusion has no energy (Witchery hides it), or also hide the Creature
 *      Power Energy Bar in that case
 */
@Mixin(ClientEvents.GUIOverlay.class)
public abstract class GuiOverlayMixin extends GuiIngame {

    private GuiOverlayMixin(Minecraft mcIn) {
        super(mcIn);
    }

    @WrapOperation(method = "renderHotbar", remap = false, at = @At(value = "INVOKE", remap = false,
            target = "Lnet/msrandom/witchery/client/RenderInfusionEnergyBar;draw(FFDLnet/msrandom/witchery/infusion/Infusion;I)V"))
    private void movableInfusionBars(RenderInfusionEnergyBar instance, float x, float y, double value, Infusion infusion, int iconOffsetId, Operation<Void> original) {
        original.call(instance,
                x + ModConfig.PatchesConfiguration.InfusionTweaks.infusion_tweakEnergyBarOffsetX,
                y + ModConfig.PatchesConfiguration.InfusionTweaks.infusion_tweakEnergyBarOffsetY,
                value, infusion, iconOffsetId);
    }

    /** Witchery draws the energy bar only if the energy is above 0 (the first call of getCurrentPower in the method: the others
     * give the fill of the bar, so that it is drawn empty). The infusion must still exist: a removed one has no maximum **/
    @WrapOperation(method = "renderHotbar", remap = false, at = @At(value = "INVOKE", remap = false, ordinal = 0,
            target = "Lnet/msrandom/witchery/common/InfusionPower;getCurrentPower()I"))
    private int witcherycompanion$drawEmptyEnergyBar(InfusionPower instance, Operation<Integer> original) {
        int current = original.call(instance);
        if (current <= 0 && ModConfig.PatchesConfiguration.InfusionTweaks.infusion_tweakDrawEmptyEnergyBar && instance.getMaxPower() > 0) {
            return 1;
        }
        return current;
    }

    /** The creature bar is drawn if the player has a creature power: it is hidden while the infusion has no energy, if the
     * config says so (and the empty energy bar is not drawn), so that the two bars come back together when it is recharged **/
    @Redirect(method = "renderHotbar", remap = false, at = @At(value = "FIELD", remap = false, opcode = Opcodes.GETFIELD,
            target = "Lnet/msrandom/witchery/extensions/PlayerExtendedData;creaturePower:Lnet/msrandom/witchery/infusion/creature/CreaturePowerData;"))
    private CreaturePowerData witcherycompanion$hideCreatureBarWithoutEnergy(PlayerExtendedData instance) {
        if (!ModConfig.PatchesConfiguration.InfusionTweaks.infusion_tweakDrawEmptyEnergyBar
                && ModConfig.PatchesConfiguration.InfusionTweaks.infusion_tweakHideCreatureBarWithoutEnergy
                && instance.infusionPower.getCurrentPower() <= 0) {
            return null;
        }
        return instance.creaturePower;
    }

    @WrapOperation(method = "renderHotbar", remap = false, at = @At(value = "INVOKE", remap = false,
            target = "Lnet/msrandom/witchery/client/RenderInfusionEnergyBar;draw(FFDLnet/msrandom/witchery/infusion/Infusion;Lnet/minecraft/util/ResourceLocation;)V"))
    private void movableCreatureInfusionBars(RenderInfusionEnergyBar instance, float x, float y, double value, Infusion infusion, ResourceLocation icon, Operation<Void> original) {
        original.call(instance,
                x + ModConfig.PatchesConfiguration.InfusionTweaks.infusion_tweakCreatureBarOffsetX,
                y + ModConfig.PatchesConfiguration.InfusionTweaks.infusion_tweakCreatureBarOffsetY,
                value, infusion, CreaturePowerIcons.resolve(icon));
    }

}
