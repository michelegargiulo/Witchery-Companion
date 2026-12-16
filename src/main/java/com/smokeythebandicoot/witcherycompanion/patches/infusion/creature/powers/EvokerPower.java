package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.EvokerTweaks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityVex;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;

import javax.annotation.Nullable;

/**
 * Evoker: the abilities of the Zombie power of Witchery, and when the power is activated aiming at a creature, a Vex is
 * summoned to attack it. Each Vex costs infusion energy, on top of what any activation costs
 */
public class EvokerPower implements CreaturePowerHandler {

    /** Refuses the activation before anything is spent if there is no creature to attack or the energy is not enough */
    @Override
    public int getActivationCost(CreaturePowerContext.Activation context) {
        // +1: the energy that every activation costs, which W:R charges before the Vex is summoned
        if (target(context) == null || !context.hasInfusionEnergy(EvokerTweaks.evoker_infusionCost + 1)) {
            context.deny();
        }
        return 0;
    }

    @Override
    public void onActivate(CreaturePowerContext.Activation context) {
        EntityLivingBase target = target(context);
        if (target == null) return;
        if (!context.consumeInfusionEnergy(EvokerTweaks.evoker_infusionCost)) return;

        EntityPlayer player = context.getPlayer();
        World world = context.getWorld();
        BlockPos spawn = new BlockPos(player.posX + (world.rand.nextDouble() - 0.5) * 2.0, player.posY + 1.0,
                player.posZ + (world.rand.nextDouble() - 0.5) * 2.0);

        EntityVex vex = new EntityVex(world);
        vex.moveToBlockPosAndAngles(spawn, 0.0F, 0.0F);
        vex.onInitialSpawn(world.getDifficultyForLocation(spawn), null);
        vex.setBoundOrigin(player.getPosition());
        vex.setLimitedLife(EvokerTweaks.evoker_vexLifetime);
        // A Vex looks for the nearest player: it would attack its summoner
        PowerMobs.huntOnly(vex, target);
        world.spawnEntity(vex);
    }

    /** The creature that the player aimed at, if any (not the player itself) */
    @Nullable
    private static EntityLivingBase target(CreaturePowerContext.Activation context) {
        RayTraceResult hit = context.getHit();
        if (hit == null || hit.typeOfHit != RayTraceResult.Type.ENTITY) return null;
        Entity entity = hit.entityHit;
        return entity instanceof EntityLivingBase && entity != context.getPlayer() && entity.isEntityAlive() ? (EntityLivingBase) entity : null;
    }

}
