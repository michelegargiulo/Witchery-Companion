package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAITasks;

import java.util.ArrayList;

/** Helpers for the creatures that the powers spawn */
public final class PowerMobs {

    private PowerMobs() { }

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
