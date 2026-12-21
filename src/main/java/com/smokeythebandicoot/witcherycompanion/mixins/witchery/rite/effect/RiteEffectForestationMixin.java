package com.smokeythebandicoot.witcherycompanion.mixins.witchery.rite.effect;

import com.smokeythebandicoot.witcherycompanion.patches.rite.ForestationRites;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.msrandom.witchery.block.WitcheryBlockSapling;
import net.msrandom.witchery.rite.effect.RiteEffectForestation;
import net.msrandom.witchery.util.MutableBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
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

    /**
     * Makes forestation rites apply bonemeal to all plants, not only minecraft and witchery saplings,
     * but also to the ones specified in config (for example, saplings from other mods).
     * Also optimizes the loop avoiding the instantiation of a bonemeal itemstack at every iteration
     */
    @Inject(method = "drawPixel", remap = false, cancellable = true, at = @At(value = "INVOKE", ordinal = 0, shift = At.Shift.AFTER,
            target = "Lnet/minecraft/item/ItemDye;applyBonemeal(Lnet/minecraft/item/ItemStack;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z"))
    protected void witcherycompanion$fertilizeAnyGrowable(World world, BlockPos pos, IBlockState state, CallbackInfo ci) {
        // Create bonemeal stack just once
        ItemStack bonemeal = new ItemStack(Items.DYE, 1, EnumDyeColor.WHITE.getDyeDamage());

        // Fertilize the plant 10 times
        for (int count = 0; count < 10; count++) {
            Block block = world.getBlockState(pos).getBlock();
            if (!witcherycompanion$canBeFertilized(block)) {
                break;
            }
            // Applying bone meal uses up the item: W:R gives it a new stack each time, so the stack is not left empty
            bonemeal.setCount(1);
            ItemDye.applyBonemeal(bonemeal, world, pos);
        }

        // Return early from the function to prevent the original loop from running
        ci.cancel();
    }

    @Unique
    private boolean witcherycompanion$canBeFertilized(Block block) {
        return block == Blocks.SAPLING ||
                block instanceof WitcheryBlockSapling ||
                ForestationRites.growsWithBonemeal(block);
    }

}
