package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

/** The numbers and conditions of the extended creature powers that do not need Minecraft, so they can be tested alone */
public final class PowerMath {

    /** What Minecraft adds to the speed of a swimming player every tick, in the direction of the keys (blocks per tick) */
    public static final float SWIM_ACCELERATION = 0.02F;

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

    /**
     * True if the sun burns. Same rules as W:R uses for vampires
     * @param brightness light level where the creature is, 0 to 1
     * @param roll a random number from 0 to 1: the chance grows with the brightness
     * @param helmetProtects if a helmet stops the sun
     */
    public static boolean sunBurns(boolean daytime, float brightness, boolean inWater, float roll, boolean canSeeSky,
                                   boolean wearsHelmet, boolean helmetProtects) {
        return daytime && brightness > 0.5F && !inWater && roll < brightness - 0.45F && canSeeSky && !(wearsHelmet && helmetProtects);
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
