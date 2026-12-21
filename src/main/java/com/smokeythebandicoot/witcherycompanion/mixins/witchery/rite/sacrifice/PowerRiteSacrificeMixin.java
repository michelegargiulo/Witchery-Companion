package com.smokeythebandicoot.witcherycompanion.mixins.witchery.rite.sacrifice;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.smokeythebandicoot.witcherycompanion.patches.rite.RiteCirclePower;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.msrandom.witchery.common.IPowerSource;
import net.msrandom.witchery.rite.sacrifice.PowerRiteSacrifice;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Mixins:
 * [Bugfix] Rites performed at a Bound Waystone fail (items returned, no message): the altar power was taken from an
 *      altar next to the waystone instead of the one next to the circle (see RiteCirclePower)
 */
@Mixin(value = PowerRiteSacrifice.class, remap = false)
public abstract class PowerRiteSacrificeMixin {

    @WrapOperation(method = "process", remap = false, at = @At(value = "INVOKE", remap = false,
            target = "Lnet/msrandom/witchery/rite/sacrifice/PowerRiteSacrifice;findNewPowerSource(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Lnet/msrandom/witchery/common/IPowerSource;"))
    private IPowerSource witcherycompanion$powerFromCircleAltar(PowerRiteSacrifice instance, World world, BlockPos position,
            Operation<IPowerSource> original) {
        return original.call(instance, world, RiteCirclePower.altarSearchPosition(position));
    }

}
