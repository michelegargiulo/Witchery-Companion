package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/**
 * Removes the creatures that a power spawned to hunt a target (see PowerMobs.huntOnly) when their time is over, or when
 * their target is dead. Minecraft only makes Endermites disappear after two minutes, which is too long for a helper
 */
public class HuntedMobsEvents {

    public static final HuntedMobsEvents INSTANCE = new HuntedMobsEvents();

    private HuntedMobsEvents() { }

    @SubscribeEvent
    public void onLivingUpdate(LivingEvent.LivingUpdateEvent event) {
        if (!(event.getEntityLiving() instanceof EntityEndermite) || event.getEntityLiving().world.isRemote) return;

        EntityEndermite mob = (EntityEndermite) event.getEntityLiving();
        if (!mob.getEntityData().hasKey(PowerMobs.UNTIL_TAG)) return;

        World world = mob.world;
        long now = world.getTotalWorldTime();
        if (now >= mob.getEntityData().getLong(PowerMobs.UNTIL_TAG)) {
            mob.setDead();
            return;
        }
        if (now % 20 == 0 && mob.getEntityData().hasUniqueId(PowerMobs.TARGET_TAG) && world instanceof WorldServer) {
            Entity target = ((WorldServer) world).getEntityFromUuid(mob.getEntityData().getUniqueId(PowerMobs.TARGET_TAG));
            if (target == null || !target.isEntityAlive()) {
                mob.setDead();
            }
        }
    }

}
