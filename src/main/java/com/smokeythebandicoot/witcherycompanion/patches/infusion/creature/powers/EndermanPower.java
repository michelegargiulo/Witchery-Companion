package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.EndermanTweaks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

/** Enderman: the teleport of Witchery, but the player is hurt by water, and by rain and snow */
public class EndermanPower implements CreaturePowerHandler {

    @Override
    public void onServerTick(CreaturePowerContext context) {
        EntityPlayer player = context.getPlayer();
        if (player.isCreative() || player.isSpectator()) return;
        if (!PowerMath.isDue(player.ticksExisted, EndermanTweaks.enderman_damageInterval)) return;

        if (player.isInWater() || isPrecipitating(context.getWorld(), player)) {
            player.attackEntityFrom(DamageSource.DROWN, (float) EndermanTweaks.enderman_damage);
        }
    }

    /** Rain or snow falls on the head of the player. Not in the Nether (no weather) nor in deserts (no precipitation) */
    private static boolean isPrecipitating(World world, EntityPlayer player) {
        BlockPos head = new BlockPos(player.posX, player.posY + player.getEyeHeight(), player.posZ);
        Biome biome = world.getBiome(head);
        return PowerMath.isPrecipitating(world.isRaining() && world.provider.hasSkyLight(), world.canSeeSky(head),
                world.getPrecipitationHeight(head).getY() <= head.getY(), biome.canRain(), biome.getEnableSnow());
    }

}
