package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature;

import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.PowerMath;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.world.World;
import net.msrandom.witchery.infusion.creature.CreaturePowerData;

import java.util.HashMap;
import java.util.Map;

/**
 * Players that have the creature power of an undead creature burn in the sunlight, like undead creatures do. W:R already does
 * it for vampires (the Sun Allergy effect: a hit every second, ignoring helmets), so this is a much slower version: it only
 * checks every few seconds, it sets the player on fire for a short time, and a helmet protects. The conditions of the sun are
 * the same as the ones of W:R: daytime, bright enough, sky visible, not in water, and a chance that grows with the brightness.
 */
public final class UndeadSunlight {

    /** Whether the creature of each entity class is undead. Filled the first time a class is seen */
    private static final Map<Class<? extends Entity>, Boolean> UNDEAD = new HashMap<>();

    private UndeadSunlight() { }

    /** Called every tick for every player that has a creature power. Server only */
    public static void tick(EntityPlayer player, CreaturePowerData data) {
        if (player.isCreative() || player.isSpectator()) return;
        if (!PowerMath.isDue(player.ticksExisted, CreaturePowersTweaks.undeadSun_burnInterval)) return;

        World world = player.world;
        if (!world.isDaytime() || !isUndead(world, data.getEntityType())) return;

        boolean burns = PowerMath.sunBurns(world.isDaytime(), player.getBrightness(), player.isInWater(), world.rand.nextFloat(),
                world.canSeeSky(player.getPosition()), !player.getItemStackFromSlot(EntityEquipmentSlot.HEAD).isEmpty(),
                CreaturePowersTweaks.undeadSun_helmetProtects);
        if (burns) {
            player.setFire(CreaturePowersTweaks.undeadSun_fireSeconds);
        }
    }

    /** True if the creature is undead for Minecraft (the same that decides what Smite works on, or if poison affects it) */
    private static boolean isUndead(World world, Class<? extends Entity> entityClass) {
        Boolean known = UNDEAD.get(entityClass);
        if (known != null) return known;

        boolean undead = false;
        try {
            // The only way to ask: the attribute belongs to the instance. It is not added to the world
            Entity entity = EntityList.newEntity(entityClass, world);
            undead = entity instanceof EntityLivingBase && ((EntityLivingBase) entity).isEntityUndead();
        } catch (RuntimeException e) {
            // A creature that cannot be created without its own setup counts as not undead
        }
        UNDEAD.put(entityClass, undead);
        return undead;
    }

}
