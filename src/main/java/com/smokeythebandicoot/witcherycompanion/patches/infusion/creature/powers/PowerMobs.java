package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAITasks;

import java.util.ArrayList;

/** Helpers for the creatures that the powers spawn */
public final class PowerMobs {

    /** Persistent data of a hunting creature: when it must disappear (world time) and the target that it hunts */
    public static final String UNTIL_TAG = "witcherycompanion_hunt_until";
    public static final String TARGET_TAG = "witcherycompanion_hunt_target";

    private PowerMobs() { }

    /**
     * Same as {@link #huntOnly(EntityLiving, EntityLivingBase)}, and the creature also disappears after that many ticks, or when
     * the target is dead (see HuntedMobsEvents, which only runs for Endermites)
     */
    public static void huntOnly(EntityLiving mob, EntityLivingBase target, int lifetimeTicks) {
        huntOnly(mob, target);
        mob.getEntityData().setLong(UNTIL_TAG, mob.world.getTotalWorldTime() + lifetimeTicks);
        mob.getEntityData().setUniqueId(TARGET_TAG, target.getUniqueID());
    }

    /**
     * Makes a creature that was just spawned attack only that target. Creatures such as the Vex and the Endermite look for
     * the nearest player by themselves, which would be the owner of the power, so their target selection is emptied first:
     * when the target dies they have nothing to attack
     */
    public static void huntOnly(EntityLiving mob, EntityLivingBase target) {
        for (EntityAITasks.EntityAITaskEntry entry : new ArrayList<>(mob.targetTasks.taskEntries)) {
            mob.targetTasks.removeTask(entry.action);
        }
        mob.setAttackTarget(target);
    }

}
