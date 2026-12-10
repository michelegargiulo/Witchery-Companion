package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;

/**
 * The intangible state of the Vex power. While it lasts the player flies and goes through blocks (the effect
 * {@link IntangibleEffect} does the second part). When it ends the player goes back to where it activated the power, if it
 * ended inside blocks or below the world, or if the config says to always return.
 * <p>
 * Where the player came from and what it had before are kept in its persistent data, so a player that leaves the game
 * while intangible is put back the same way when it returns.
 */
public final class Intangibility {

    private static final String TAG = "witcherycompanion_phase";

    private Intangibility() { }

    public static boolean isPhasing(EntityPlayer player) {
        return player.getEntityData().hasKey(TAG);
    }

    /** Starts the state. Server only */
    public static void begin(EntityPlayer player, int duration) {
        NBTTagCompound tag = new NBTTagCompound();
        tag.setDouble("X", player.posX);
        tag.setDouble("Y", player.posY);
        tag.setDouble("Z", player.posZ);
        tag.setInteger("Dim", player.dimension);
        tag.setBoolean("AllowFlying", player.capabilities.allowFlying);
        tag.setBoolean("IsFlying", player.capabilities.isFlying);
        tag.setBoolean("NoGravity", player.hasNoGravity());
        player.getEntityData().setTag(TAG, tag);

        player.addPotionEffect(new PotionEffect(IntangibleEffect.INSTANCE, duration, 0, false, false));
        player.capabilities.allowFlying = true;
        player.capabilities.isFlying = true;
        player.setNoGravity(true);
        player.fallDistance = 0.0F;
        player.sendPlayerAbilities();
    }

    /** Ends the state if the effect is gone (expired, or removed by milk or a command). Server only, every tick */
    public static void tick(EntityPlayer player) {
        if (!isPhasing(player) || player.isPotionActive(IntangibleEffect.INSTANCE)) return;
        end(player);
    }

    private static void end(EntityPlayer player) {
        NBTTagCompound tag = player.getEntityData().getCompoundTag(TAG);
        player.getEntityData().removeTag(TAG);

        boolean wasAllowed = tag.getBoolean("AllowFlying");
        player.capabilities.allowFlying = wasAllowed;
        player.capabilities.isFlying = wasAllowed && tag.getBoolean("IsFlying");
        player.setNoGravity(tag.getBoolean("NoGravity"));
        player.fallDistance = 0.0F;

        // Inside blocks, or below the world (intangible players can go there, and would fall into the void): not safe
        boolean unsafe = !player.world.getCollisionBoxes(player, player.getEntityBoundingBox()).isEmpty() || player.posY < 0.0;
        if ((unsafe || ModConfig.PatchesConfiguration.InfusionTweaks.CreaturePowersTweaks.vex_alwaysReturn) && player.dimension == tag.getInteger("Dim")) {
            player.setPositionAndUpdate(tag.getDouble("X"), tag.getDouble("Y"), tag.getDouble("Z"));
        }
        player.sendPlayerAbilities();
    }

}
