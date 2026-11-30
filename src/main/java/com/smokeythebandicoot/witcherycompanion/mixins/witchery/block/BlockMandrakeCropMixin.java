package com.smokeythebandicoot.witcherycompanion.mixins.witchery.block;

import com.smokeythebandicoot.witcherycompanion.api.accessors.blocks.mandrakecrop.IBlockMandrakeCropAccessor;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.BlockTweaks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import net.msrandom.witchery.block.BlockMandrakeCrop;
import net.msrandom.witchery.entity.monster.EntityMandrake;
import net.msrandom.witchery.util.WitcheryUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Random;

/**
 Mixins:
 [Bugfix] Mandrake spawning even when they are not fully mature
 [Tweak] Mandrake spawn rate for both daytime and nighttime
 [Tweak] Mandrake root drop chance
 */
@ParametersAreNonnullByDefault
@Mixin(BlockMandrakeCrop.class)
public abstract class BlockMandrakeCropMixin extends BlockCrops implements IBlockMandrakeCropAccessor {

    /** This mixin replaces the harvestBlock function to improve with a custom shouldSpawnMandrake function */
    @Inject(method = "harvestBlock", remap = false, cancellable = true,
            at = @At(value = "HEAD"))
    private void fixMandrakeSpawnConditions(World world, EntityPlayer player, BlockPos pos, IBlockState state, TileEntity te, ItemStack stack, CallbackInfo ci) {
        if (BlockTweaks.CropTweaks.mandrakeCrop_fixMandrakeSpawningNotMature) {
            // shouldSpawnMandrake has side effects (it rolls the random chance), so it must be called exactly once.
            // It is false for non-mature crops, peaceful difficulty and on the client: those always harvest normally
            if (witcherycompanion$accessor$shouldSpawnMandrake(world, player, pos, state, stack)) {
                witcherycompanion$accessor$spawnMandrake(world, player, pos, state, stack);
            }
            else {
                super.harvestBlock(world, player, pos, state, te, stack);
            }
            ci.cancel();
        }
    }

    /** Overwrites the getDrops function to use doubles as chance **/
    @Inject(method = "getDrops", remap = false, at = @At("HEAD"), cancellable = true)
    private void tweakMandrakeRootDropChance(NonNullList<ItemStack> ret, IBlockAccess access, BlockPos pos, IBlockState state, int fortune, CallbackInfo ci) {
        if (this.isMaxAge(state)) {
            Random random = access instanceof World ? ((World)access).rand : new Random();
            ret.add(new ItemStack(this));
            if (random.nextDouble() < BlockTweaks.CropTweaks.mandrakeCrop_tweakRootDropChance) {
                ret.add(new ItemStack(this.getCrop()));
            }
        } else {
            super.getDrops(ret, access, pos, state, fortune);
        }
        ci.cancel();
    }

    /** Checks all conditions to see if mandrakes should spawn. Does not spawn the mandrake **/
    @Override
    public boolean witcherycompanion$accessor$shouldSpawnMandrake(World world, EntityPlayer player, BlockPos pos, IBlockState state, ItemStack stack) {

        // Pre-conditions
        if (!this.isMaxAge(state) ||
            world.getDifficulty() == EnumDifficulty.PEACEFUL ||
            world.isRemote
        ) {
            return false;
        }

        // Chance
        WorldProvider provider = world.provider;
        double chance = provider.isDaytime() ? BlockTweaks.CropTweaks.mandrakeCrop_tweakDaytimeSpawnChance : BlockTweaks.CropTweaks.mandrakeCrop_tweakNighttimeSpawnChance;

        return world.rand.nextDouble() < chance;
    }

    /** Spawns the mandrake. Code is basically the same as Witchery **/
    @Override
    public void witcherycompanion$accessor$spawnMandrake(World world, EntityPlayer player, BlockPos pos, IBlockState state, ItemStack stack) {
        EntityMandrake mandrake = new EntityMandrake(world);
        mandrake.setLocationAndAngles((double)pos.getX() + 0.5, (double)pos.getY() + 0.05, (double)pos.getZ() + 0.5, 0.0F, 0.0F);
        world.spawnEntity(mandrake);
        WitcheryUtils.addNewParticles(world, EnumParticleTypes.EXPLOSION_NORMAL, mandrake.posX, mandrake.posY, mandrake.posZ, 0.0, 0, 0.5, 0.0);
        player.addStat(StatList.getBlockStats((Block)this));
        player.addExhaustion(0.005F);
    }
}
