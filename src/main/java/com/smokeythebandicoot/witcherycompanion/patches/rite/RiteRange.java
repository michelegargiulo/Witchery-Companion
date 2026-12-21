package com.smokeythebandicoot.witcherycompanion.patches.rite;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.CircleMagicTweaks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import net.msrandom.witchery.block.entity.TileEntityCircle;
import net.msrandom.witchery.rite.RiteHandler;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * The range that a rite can be performed at, from the circle, when its location is a Bound Waystone: Witchery allows
 * (coven size + 1) * 50 blocks (see RiteHandler.run). This runs that same method with the 50 of the config.
 * <p>
 * The 50 used to be changed with a mixin on the RiteHandler interface, but a mixin cannot add a method to an interface
 * that is called correctly on Java 8: the game crashed (IncompatibleClassChangeError) the first time a rite with a location ran.
 * So the call of the method is wrapped in the circle instead, which is a class.
 */
public final class RiteRange {

    /** What Witchery uses: the range that each witch of the coven adds */
    private static final int WITCHERY_RANGE_PER_WITCH = 50;

    /** Whether the handler of each class uses the run method of RiteHandler (a handler can override it) */
    private static final Map<Class<?>, Boolean> USES_DEFAULT_RUN = new ConcurrentHashMap<>();

    private RiteRange() { }

    /**
     * Same as RiteHandler.run, with the range per witch of the config. If the config has the value of Witchery, or the handler has
     * its own run method, the original is called, so by default nothing changes
     */
    public static RiteHandler.Result run(RiteHandler handler, World world, BlockPos position, int tick, AtomicInteger stage,
                                         TileEntityCircle.ActivatedRitual ritual, Operation<RiteHandler.Result> original) {
        int perWitch = CircleMagicTweaks.circle_tweakRiteRangePerWitch;
        if (perWitch == WITCHERY_RANGE_PER_WITCH || !usesDefaultRun(handler.getClass())) {
            return original.call(handler, world, position, tick, stage, ritual);
        }

        // The code of RiteHandler.run, with the constant of the config. The position that the rite works on is the location, if any
        BlockPos current = position;
        BlockPos location = ritual.getLocation();
        if (location != null) {
            long range = (long) (ritual.covenSize + 1) * perWitch;
            if (location.distanceSq(position) > (double) (range * range)) {
                EntityPlayer player = ritual.getInitiatingPlayer(world);
                if (player != null) {
                    player.sendMessage(new TextComponentTranslation("rite.witchery.rite_too_far"));
                }
                return RiteHandler.Result.ABORTED_REFUND;
            }
            current = location;
        }
        return tick % handler.getRunTime() == 0 ? handler.process(world, current, tick, stage, ritual) : RiteHandler.Result.STARTING;
    }

    private static boolean usesDefaultRun(Class<?> handlerClass) {
        Boolean known = USES_DEFAULT_RUN.get(handlerClass);
        if (known != null) return known;
        boolean uses;
        try {
            uses = handlerClass.getMethod("run", World.class, BlockPos.class, int.class, AtomicInteger.class,
                    TileEntityCircle.ActivatedRitual.class).getDeclaringClass() == RiteHandler.class;
        } catch (NoSuchMethodException e) {
            uses = false;
        }
        USES_DEFAULT_RUN.put(handlerClass, uses);
        return uses;
    }

}
