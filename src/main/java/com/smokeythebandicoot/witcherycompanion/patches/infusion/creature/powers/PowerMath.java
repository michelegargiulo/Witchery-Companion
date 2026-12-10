package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

/** The numbers and conditions of the extended creature powers that do not need Minecraft, so they can be tested alone */
public final class PowerMath {

    /** Hunger points of a full hunger bar */
    public static final int FULL_HUNGER = 20;

    private PowerMath() { }

    /**
     * Infusion energy that refilling the hunger bar costs
     * @param hunger current hunger points (0 to 20)
     * @param perPoint energy for each point that is refilled
     */
    public static int huskInfusionCost(int hunger, int perPoint) {
        int missing = FULL_HUNGER - Math.max(0, Math.min(FULL_HUNGER, hunger));
        return missing * Math.max(0, perPoint);
    }

    /** Infusion energy that moving health points costs, rounded up so that any health point costs something (unless it is free) */
    public static int zombieInfusionCost(float healthPoints, double perPoint) {
        if (healthPoints <= 0 || perPoint <= 0) return 0;
        return (int) Math.ceil(healthPoints * perPoint);
    }

    /** What is left of a duration after removing a fraction of it (0 to 1) */
    public static int shortenedDuration(int duration, double fraction) {
        double kept = 1.0 - Math.max(0.0, Math.min(1.0, fraction));
        return (int) Math.floor(duration * kept);
    }

    /** True once every {@code interval} ticks (an interval below 1 counts as 1) */
    public static boolean isDue(int ticks, int interval) {
        return ticks % Math.max(1, interval) == 0;
    }

    /**
     * True if rain or snow falls on a point. Same rules of the world for rain, plus snow: the weather must be on, the sky
     * visible, nothing above the point, and a biome where something falls (not deserts, not the Nether)
     * @param raining the weather is rain or snow, in a dimension that has weather
     * @param canSeeSky the point sees the sky
     * @param atOrAbovePrecipitation nothing blocks the precipitation above the point
     * @param biomeRains the biome has rain
     * @param biomeSnows the biome has snow
     */
    public static boolean isPrecipitating(boolean raining, boolean canSeeSky, boolean atOrAbovePrecipitation, boolean biomeRains, boolean biomeSnows) {
        return raining && canSeeSky && atOrAbovePrecipitation && (biomeRains || biomeSnows);
    }

}
