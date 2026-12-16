package com.smokeythebandicoot.witcherycompanion.mixins.witchery.potion;

import com.smokeythebandicoot.witcherycompanion.api.CreaturePowerApi;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.player.EntityPlayer;
import net.msrandom.witchery.potion.PotionEnslaved;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 Mixins:
 [Bugfix] Fix crash when Player name is null
 [Integration] Creature Powers API: golems that have a creature power (the Shulker) can be enslaved, so they can be sacrificed
 */
@Mixin(PotionEnslaved.class)
public class PotionEnslavedMixin {

    /** Witchery refuses every golem. The Shulker is one, and it is the only creature of Minecraft with a power that is refused **/
    @Inject(method = "canCreatureBeEnslaved", remap = false, cancellable = true, at = @At("RETURN"))
    private static void witcherycompanion$enslaveGolemsWithPower(EntityLivingBase entity, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValue()) return;
        if (!CreaturePowerApi.isEnabled()
                || !ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.creaturePowers_tweakEnslaveGolemsWithPower) return;
        // Everything else that Witchery checks is kept: a boss, a Witch, an Imp or an Ent is still refused. Golems are the only difference
        if (entity instanceof EntityGolem && entity.isNonBoss() && CreaturePowerApi.hasPower(entity)) {
            cir.setReturnValue(true);
        }
    }

    @SuppressWarnings("ConstantValue")
    @Inject(method = "setEnslaverForMob", remap = false, cancellable = true, at = @At("HEAD"))
    private static void setEnslaverForMob(EntityLiving entity, EntityPlayer player, CallbackInfoReturnable<Boolean> cir) {
        if (!ModConfig.PatchesConfiguration.BrewsTweaks.OtherBrewTweaks.raising_fixNullPlayerName) {
            return;
        }

        if (player == null || player.getName() == null || player.getName().isEmpty()) {
            cir.setReturnValue(false);
        }
    }
}
