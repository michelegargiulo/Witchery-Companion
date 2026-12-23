package com.smokeythebandicoot.witcherycompanion.utils;

/**
 * Pure math of the Teleportation Rites cost tweak, with no Minecraft types so it can be unit-tested on its own
 */
public final class TeleportationCostFormula {

    public static final double BLOCKS_PER_CHUNK = 16.0;

    private TeleportationCostFormula() {}

    public static double blocksToChunks(double blocks) {
        return blocks / BLOCKS_PER_CHUNK;
    }

    /** cost = perUnit * units */
    public static double linear(double perUnit, double units) {
        return perUnit * units;
    }

    /** cost = scale * (growth ^ units - 1): zero at distance zero, can overflow to infinity for huge distances */
    public static double exponential(double scale, double growth, double units) {
        return scale * (Math.pow(growth, units) - 1.0);
    }

    /**
     * Applies the player/entity multiplier and the cap, and sanitizes the result
     * @param max cap of the cost, a value of zero or less means no cap
     * @return a cost that is never negative nor NaN. It can be infinite (nobody can pay it)
     */
    public static double finish(double cost, double multiplier, double max) {
        cost *= multiplier;
        if (max > 0.0 && cost > max) cost = max;
        if (Double.isNaN(cost) || cost < 0.0) cost = 0.0;
        return cost;
    }

}
