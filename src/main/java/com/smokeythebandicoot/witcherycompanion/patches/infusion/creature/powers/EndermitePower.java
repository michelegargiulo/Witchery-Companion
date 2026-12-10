package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.CreaturePowersTweaks;
import com.smokeythebandicoot.witcherycompanion.WitcheryCompanion;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

import java.util.ArrayList;

/**
 * Endermite: no Endermites appear when the player throws an Ender Pearl (see EndermiteEvents), and hitting an Enderman spawns
 * Endermites that attack it, which costs a charge
 */
public class EndermitePower implements CreaturePowerHandler {

    public static final ResourceLocation ID = new ResourceLocation(WitcheryCompanion.MODID, "endermite");

    @Override
    public void onAttack(CreaturePowerContext.Attack context) {
        EntityLivingBase target = context.getTarget();
        int count = CreaturePowersTweaks.endermite_spawnCount;
        int cost = CreaturePowersTweaks.endermite_chargeCost;
        if (!(target instanceof EntityEnderman) || count <= 0 || !context.hasCharges(cost)) return;

        context.consumeCharges(cost);
        World world = context.getWorld();
        for (int i = 0; i < count; i++) {
            EntityEndermite endermite = new EntityEndermite(world);
            endermite.setLocationAndAngles(target.posX + world.rand.nextGaussian(), target.posY, target.posZ + world.rand.nextGaussian(),
                    world.rand.nextFloat() * 360.0F, 0.0F);
            // Spawned by a player: it disappears after a while, like the ones of the pearls
            endermite.setSpawnedByPlayer(true);
            // They hunt players by default, including this one: only the Enderman is the target
            for (EntityAITasks.EntityAITaskEntry entry : new ArrayList<>(endermite.targetTasks.taskEntries)) {
                endermite.targetTasks.removeTask(entry.action);
            }
            endermite.setAttackTarget(target);
            world.spawnEntity(endermite);
        }
    }

}
