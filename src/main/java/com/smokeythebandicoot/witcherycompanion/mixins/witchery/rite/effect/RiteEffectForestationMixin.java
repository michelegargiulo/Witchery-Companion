package com.smokeythebandicoot.witcherycompanion.mixins.witchery.rite.effect;

import com.smokeythebandicoot.witcherycompanion.patches.rite.ForestationRites;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.msrandom.witchery.rite.effect.RiteEffectForestation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mixins:
 * [Tweak] Rite of the Forest: additional saplings (config), Dark Oak and Acacia. W:R only keeps fertilizing the sapling
 *      it planted if it is Blocks.SAPLING or a W:R sapling, so a sapling of any other mod (Natura...) was planted and
 *      left there. Also, saplings with a footprint need free space around them and the ones that only grow in groups
 *      (Dark Oak) are planted in a group. Saplings of W:R are not affected
 */
@Mixin(RiteEffectForestation.class)
public abstract class RiteEffectForestationMixin {

    /** Before planting: checks the space that the tree needs and plants the rest of the group of saplings, if any.
     * Cancelling skips the position, as W:R does when its position is not valid */
    @Inject(method = "drawPixel", remap = false, at = @At("HEAD"), cancellable = true)
    private void witcherycompanion$prepareForest(World world, BlockPos pos, IBlockState state, CallbackInfo ci) {
        if (!ForestationRites.prepare(world, pos, state)) ci.cancel();
    }

    /** Replaces the "is it a W:R sapling" check of the bone meal loop: the saplings of the additional rites also qualify */
    @Redirect(method = "drawPixel", remap = false, at = @At(value = "INSTANCEOF", remap = false,
            args = "class=net/msrandom/witchery/block/WitcheryBlockSapling"))
    private boolean witcherycompanion$keepFertilizingConfiguredSaplings(Object block) {
        return block instanceof net.msrandom.witchery.block.WitcheryBlockSapling || ForestationRites.growsWithBonemeal(block);
    }

}
