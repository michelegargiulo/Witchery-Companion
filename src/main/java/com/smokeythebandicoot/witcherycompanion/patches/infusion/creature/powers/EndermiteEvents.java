package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.CreaturePowerDispatcher;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/**
 * Stops the Endermite that Minecraft may spawn when a player teleports with an Ender Pearl, if the player has the Endermite
 * power. Minecraft decides on the spawn right after the teleport event, and creates the Endermite where the player was: the
 * event is used to remember where and when, and the Endermite that appears there at that moment is not allowed to join
 */
public class EndermiteEvents {

    public static final EndermiteEvents INSTANCE = new EndermiteEvents();

    private World world = null;
    private long time = -1;
    private double x, y, z;

    private EndermiteEvents() { }

    @SubscribeEvent
    public void onEnderTeleport(EnderTeleportEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayer)) return;
        EntityPlayer player = (EntityPlayer) event.getEntityLiving();
        if (player.world.isRemote || !CreaturePowerDispatcher.hasCustomPower(player, EndermitePower.ID)) return;
        world = player.world;
        time = world.getTotalWorldTime();
        x = player.posX;
        y = player.posY;
        z = player.posZ;
    }

    @SubscribeEvent
    public void onEntityJoinWorld(EntityJoinWorldEvent event) {
        if (!(event.getEntity() instanceof EntityEndermite) || event.getWorld() != world || event.getWorld().getTotalWorldTime() != time) return;
        if (event.getEntity().getDistanceSq(x, y, z) < 4.0) {
            event.setCanceled(true);
        }
    }

}
