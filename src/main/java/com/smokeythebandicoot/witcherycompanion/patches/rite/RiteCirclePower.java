package com.smokeythebandicoot.witcherycompanion.patches.rite;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.CircleMagicTweaks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.msrandom.witchery.block.entity.TileEntityCircle;
import net.msrandom.witchery.rite.RiteHandler;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * The altar that pays for a rite performed at a Bound Waystone. Once the waystone is sacrificed, RiteHandler.run gives
 * every following step the position of the waystone instead of the one of the circle. That is right for what the rite
 * does, but the altar was then searched there too: the altar is checked next to the circle when the rite starts, and
 * the power was taken from next to the waystone, so the rite failed without a message.
 * <p>
 * The circle remembers its position here while it runs a step, and the altar lookups use it.
 */
public final class RiteCirclePower {

    /** Position of the circle that is running a step, only while it is running it (server thread) */
    private static BlockPos circlePosition;

    private RiteCirclePower() { }

    /** Runs a step of a rite (see RiteRange), remembering the position of its circle */
    public static RiteHandler.Result run(RiteHandler handler, World world, BlockPos circle, int tick, AtomicInteger stage,
                                         TileEntityCircle.ActivatedRitual ritual, Operation<RiteHandler.Result> original) {
        circlePosition = circle;
        try {
            return RiteRange.run(handler, world, circle, tick, stage, ritual, original);
        } finally {
            circlePosition = null;
        }
    }

    /**
     * Where to look for the altar that powers a rite: next to the circle. Outside a circle, or with the fix disabled,
     * the position that Witchery uses
     */
    public static BlockPos altarSearchPosition(BlockPos ritePosition) {
        BlockPos circle = circlePosition;
        return circle != null && CircleMagicTweaks.circle_fixRemoteRitePower ? circle : ritePosition;
    }

}
