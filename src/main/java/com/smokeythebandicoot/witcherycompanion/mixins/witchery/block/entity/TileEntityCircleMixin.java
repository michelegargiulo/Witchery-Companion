package com.smokeythebandicoot.witcherycompanion.mixins.witchery.block.entity;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.smokeythebandicoot.witcherycompanion.api.progress.ProgressUtils;
import com.smokeythebandicoot.witcherycompanion.api.progress.WitcheryProgressEvent;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import com.smokeythebandicoot.witcherycompanion.patches.rite.RiteCirclePower;
import com.smokeythebandicoot.witcherycompanion.utils.CovenSummonPositions;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.msrandom.witchery.block.entity.TileEntityCircle;
import net.msrandom.witchery.block.entity.WitcheryTileEntity;
import net.msrandom.witchery.rite.RiteHandler;
import net.msrandom.witchery.rite.effect.RiteEffect;
import net.msrandom.witchery.rite.sacrifice.RiteSacrifice;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Mixins:
 * [Feature] Unlock secret recipes
 * [Bugfix] Crash (IndexOutOfBoundsException) when a rite is started with a Seer Stone by a player that has no coven
 * [Bugfix] Crash (ArrayIndexOutOfBoundsException) when a circle summons more than 6 Coven Witches
 * [Tweak] Configurable range that each witch of the coven adds to the range of a rite (see RiteRange)
 * [Bugfix] Altar power of rites performed at a Bound Waystone (see RiteCirclePower)
 */
@Mixin(TileEntityCircle.class)
public abstract class TileEntityCircleMixin extends WitcheryTileEntity {

    /**
     * Both calls of a rite effect, and the call of the sacrifices, go through the run method of RiteHandler, which has the range
     * of the rite. See RiteRange: the method is run again, with the range of the config. RiteCirclePower also keeps the position
     * of the circle while the step runs
     */
    @WrapOperation(method = "update", at = @At(value = "INVOKE", remap = false,
            target = "Lnet/msrandom/witchery/rite/effect/RiteEffect;run(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;ILjava/util/concurrent/atomic/AtomicInteger;Lnet/msrandom/witchery/block/entity/TileEntityCircle$ActivatedRitual;)Lnet/msrandom/witchery/rite/RiteHandler$Result;"))
    private RiteHandler.Result witcherycompanion$effectRangePerWitch(RiteEffect instance, World world, BlockPos blockPos, int ticks, AtomicInteger stage, TileEntityCircle.ActivatedRitual ritual, Operation<RiteHandler.Result> original) {
        return RiteCirclePower.run(instance, world, blockPos, ticks, stage, ritual, original);
    }

    @WrapOperation(method = "update", at = @At(value = "INVOKE", remap = false,
            target = "Lnet/msrandom/witchery/rite/sacrifice/RiteSacrifice;run(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;ILjava/util/concurrent/atomic/AtomicInteger;Lnet/msrandom/witchery/block/entity/TileEntityCircle$ActivatedRitual;)Lnet/msrandom/witchery/rite/RiteHandler$Result;"))
    private RiteHandler.Result witcherycompanion$sacrificeRangePerWitch(RiteSacrifice instance, World world, BlockPos blockPos, int ticks, AtomicInteger stage, TileEntityCircle.ActivatedRitual ritual, Operation<RiteHandler.Result> original) {
        return RiteCirclePower.run(instance, world, blockPos, ticks, stage, ritual, original);
    }

    @WrapOperation(method = "update", at = @At(value = "INVOKE", ordinal = 1, remap = false,
            target = "Lnet/msrandom/witchery/rite/effect/RiteEffect;run(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;ILjava/util/concurrent/atomic/AtomicInteger;Lnet/msrandom/witchery/block/entity/TileEntityCircle$ActivatedRitual;)Lnet/msrandom/witchery/rite/RiteHandler$Result;"))
    private RiteHandler.Result unlockProgress(RiteEffect instance, World world, BlockPos blockPos, int ticks, AtomicInteger stage, TileEntityCircle.ActivatedRitual ritual, Operation<RiteHandler.Result> original) {

        // Store initial result, it should not be modified
        RiteHandler.Result result = original.call(instance, world, blockPos, ticks, stage, ritual);
        EntityPlayer player = ritual.getInitiatingPlayer(world);

        // If rite is hidden and player is not null, unlock progress for him
        if (player != null && ritual.rite != null && ritual.rite.getHidden()) {
            ProgressUtils.unlockProgress(player, ritual.rite.getId().toString(),
                    WitcheryProgressEvent.EProgressTriggerActivity.CIRCLE_MAGIC.activityTrigger);

        }

        // Return original result
        return result;
    }

    /**
     * Witchery has a position for each of the 6 witches of a coven, and reads it with the index of the witch being
     * summoned. With a bigger coven (maximum coven size raised) the index is out of the array. The array is replaced by
     * one with the same first entries and more positions on outer rings. Each witch is read once, so replacing the
     * array does not change when the index is advanced
     */
    @ModifyExpressionValue(method = "update", at = @At(value = "FIELD", remap = false,
            target = "Lnet/msrandom/witchery/block/entity/TileEntityCircle;COVEN_WITCH_POSITIONS:[Lnet/minecraft/util/math/BlockPos;"))
    private BlockPos[] witcherycompanion$extendCovenWitchPositions(BlockPos[] original) {
        if (ModConfig.PatchesConfiguration.CircleMagicTweaks.circle_fixCovenSummonPositions) {
            return CovenSummonPositions.extendPositions(original);
        }
        return original;
    }

    /**
     * Starting a rite with a Seer Stone makes the circle summon the coven of the player before the rite. W:R enables this
     * stage even when the coven is empty, and then reads the first witch of an empty coven, which crashes the game.
     * The summoning stage is enabled only when there is at least one coven member to summon
     */
    @WrapOperation(method = "queueRitual", remap = false, at = @At(value = "INVOKE", remap = false,
            target = "Lnet/msrandom/witchery/block/entity/TileEntityCircle$ActivatedRitual;access$202(Lnet/msrandom/witchery/block/entity/TileEntityCircle$ActivatedRitual;Z)Z"))
    private boolean witcherycompanion$skipCovenSummonWithoutCoven(TileEntityCircle.ActivatedRitual ritual, boolean summoningCoven, Operation<Boolean> original) {
        boolean value = summoningCoven;
        if (ModConfig.PatchesConfiguration.CircleMagicTweaks.circle_fixCovenSummonWithoutCoven && ritual.covenSize <= 0) {
            value = false;
        }
        return original.call(ritual, value);
    }

}
