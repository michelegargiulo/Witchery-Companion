package com.smokeythebandicoot.witcherycompanion.mixins.witchery.rite.effect;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.smokeythebandicoot.witcherycompanion.patches.rite.RiteCirclePower;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.msrandom.witchery.common.IPowerSource;
import net.msrandom.witchery.rite.effect.RiteEffectProtectionCircle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Mixins:
 * [Bugfix] Upkeep of a Rite of Protection performed at a Bound Waystone: taken from the altar next to the circle, like
 *      the initial power (see RiteCirclePower)
 */
@Mixin(value = RiteEffectProtectionCircle.class, remap = false)
public abstract class RiteEffectProtectionCircleMixin {

    @WrapOperation(method = "process", remap = false, at = @At(value = "INVOKE", remap = false,
            target = "Lnet/msrandom/witchery/rite/effect/RiteEffectProtectionCircle;findNewPowerSource(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Lnet/msrandom/witchery/common/IPowerSource;"))
    private IPowerSource witcherycompanion$upkeepFromCircleAltar(RiteEffectProtectionCircle instance, World world, BlockPos position,
            Operation<IPowerSource> original) {
        return original.call(instance, world, RiteCirclePower.altarSearchPosition(position));
    }

}
