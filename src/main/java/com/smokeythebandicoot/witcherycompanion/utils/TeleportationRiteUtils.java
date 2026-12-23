package com.smokeythebandicoot.witcherycompanion.utils;

import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.msrandom.witchery.block.entity.TileEntityCircle.ActivatedRitual;
import net.msrandom.witchery.common.IPowerSource;
import net.msrandom.witchery.common.PowerSources;
import net.msrandom.witchery.item.ItemTaglockKit;
import net.msrandom.witchery.resources.RiteManager;
import net.msrandom.witchery.rite.Rite;
import net.msrandom.witchery.rite.effect.RiteEffect;
import net.msrandom.witchery.rite.effect.RiteEffectTeleportation;
import net.msrandom.witchery.rite.sacrifice.PowerRiteSacrifice;
import net.msrandom.witchery.rite.sacrifice.RiteSacrifice;
import net.msrandom.witchery.util.TeleportationUtil;

import java.util.Iterator;

/**
 * Shared logic for the "Teleportation Rites" tweaks: computes the extra altar power that a teleportation rite
 * (Waystone transposition, Creature Waystone transposition, Entity transposition) charges for each teleported
 * entity, and takes it from the altar powering the rite.
 *
 * With the default configuration the extra cost is always zero, so Witchery: Resurrected behaviour is unchanged
 */
public final class TeleportationRiteUtils {

    private TeleportationRiteUtils() {}

    private static ModConfig.PatchesConfiguration.RiteEffectsTweaks.TeleportationRitesTweaks cfg() {
        return ModConfig.PatchesConfiguration.RiteEffectsTweaks.teleportation;
    }

    /** @return true if rites are allowed to send entities to a different dimension than the one they are in */
    public static boolean isCrossDimensionAllowed() {
        return cfg().teleportationRites_allowCrossDimension;
    }

    /**
     * Computes the extra power charged for teleporting a single entity, on top of whatever the rite already costs
     * @param distance distance in blocks between the entity and its destination (ignored when changing dimension)
     * @param crossDimension true if the entity changes dimension
     * @param isPlayer true if the teleported entity is a player, false for any other entity
     * @return the extra power required, never negative. Can be infinite if the configured formula overflows, which
     * means that no altar can afford it
     */
    public static double computeExtraCost(double distance, boolean crossDimension, boolean isPlayer) {
        double cost;
        if (crossDimension) {
            cost = cfg().teleportationRites_crossDimensionFlatCost;
        } else {
            switch (cfg().teleportationRites_distanceCostMode) {
                case LINEAR_PER_BLOCK:
                    cost = TeleportationCostFormula.linear(cfg().teleportationRites_linearCostPerBlock, distance);
                    break;
                case LINEAR_PER_CHUNK:
                    cost = TeleportationCostFormula.linear(cfg().teleportationRites_linearCostPerChunk,
                            TeleportationCostFormula.blocksToChunks(distance));
                    break;
                case EXPONENTIAL_PER_CHUNK:
                    cost = TeleportationCostFormula.exponential(cfg().teleportationRites_exponentialScale,
                            cfg().teleportationRites_exponentialGrowthPerChunk,
                            TeleportationCostFormula.blocksToChunks(distance));
                    break;
                case EXPONENTIAL_PER_BLOCK:
                    cost = TeleportationCostFormula.exponential(cfg().teleportationRites_exponentialScale,
                            cfg().teleportationRites_exponentialGrowthPerBlock, distance);
                    break;
                default:
                    cost = 0.0;
            }
        }

        cost = TeleportationCostFormula.finish(cost,
                isPlayer ? cfg().teleportationRites_playerCostMultiplier : cfg().teleportationRites_otherEntityCostMultiplier,
                cfg().teleportationRites_maxExtraCost);
        return cost;
    }

    /** Finds the altar powering the ritual: same criteria used by Witchery for the power of a rite (closest source) */
    public static IPowerSource findAltar(World world, ActivatedRitual ritual, BlockPos fallbackPos) {
        IPowerSource source = null;
        if (ritual != null && ritual.bounds != null) {
            source = PowerSources.findClosestPowerSource(world, new BlockPos(ritual.bounds.getCenter()));
        }
        if (source == null && fallbackPos != null) {
            source = PowerSources.findClosestPowerSource(world, fallbackPos);
        }
        return source;
    }

    /**
     * Finds the altar that will pay a (positive) extra cost, checking that it has enough power. A cost of zero never
     * reaches this method: it does not require an altar at all, as in Witchery
     * @param notify if true and the cost cannot be paid, tells the initiating player why
     * @return the altar to charge, or null if there is no altar or its power is not enough
     */
    public static IPowerSource findAltarToPay(World world, ActivatedRitual ritual, BlockPos pos, double cost, boolean notify) {
        EntityPlayer player = ritual != null ? ritual.getInitiatingPlayer(world) : null;
        IPowerSource altar = findAltar(world, ritual, pos);
        if (altar == null) {
            if (notify) sendStatus(player, new TextComponentTranslation("rite.witchery.no_altar"));
            return null;
        }

        float available = altar.getCurrentPower();
        if (!(available >= cost)) {
            if (notify) {
                sendStatus(player, new TextComponentTranslation("rite.witcherycompanion.teleportation_insufficient_power",
                        formatPower(cost), formatPower(available)));
            }
            return null;
        }
        return altar;
    }

    /** Takes the cost from the altar returned by {@link #canAfford}. Does nothing for a null altar */
    public static void charge(IPowerSource altar, double cost) {
        if (altar != null && cost > 0.0) {
            altar.consumePower((float) cost);
        }
    }

    public static void sendCrossDimensionDisabled(World world, ActivatedRitual ritual) {
        EntityPlayer player = ritual != null ? ritual.getInitiatingPlayer(world) : null;
        sendStatus(player, new TextComponentTranslation("rite.witcherycompanion.teleportation_cross_dimension_disabled"));
    }

    private static void sendStatus(EntityPlayer player, TextComponentTranslation message) {
        if (player != null && !player.world.isRemote) {
            player.sendStatusMessage(message.setStyle(new Style().setColor(TextFormatting.RED)), true);
        }
    }

    private static String formatPower(double power) {
        if (Double.isInfinite(power)) return "∞";
        return String.valueOf((long) Math.ceil(power));
    }

    /**
     * Where a Waystone (or a creature-bound Waystone) sends the entities. Mirrors the logic of
     * TeleportationUtil#teleportToLocation(World, ItemStack, Entity, int, boolean)
     * @return {x, y, z, dimension}, or null if the item has no valid destination
     */
    public static double[] resolveWaystoneDestination(World world, ItemStack stack) {
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null) return null;

        if (TeleportationUtil.hasLocationBinding(stack)) {
            return new double[] { tag.getInteger("X"), tag.getInteger("Y"), tag.getInteger("Z"), tag.getInteger("Dimension") };
        }

        EntityLivingBase target = ItemTaglockKit.getBoundEntity(world, stack, 0);
        if (target == null) return null;
        return new double[] { target.posX, target.posY, target.posZ, target.dimension };
    }

    /**
     * Removes the fixed power requirement (PowerRiteSacrifice) from every rite that has a teleportation effect.
     * Must run after the rites are parsed and before they are sent to the clients
     */
    public static void removeBasePowerCost(RiteManager manager) {
        if (!cfg().teleportationRites_removeBasePowerCost) return;

        for (Rite rite : manager.getRiteMap().values()) {
            if (!hasTeleportationEffect(manager, rite)) continue;

            Iterator<RiteSacrifice> sacrifices = rite.getSacrifices().iterator();
            while (sacrifices.hasNext()) {
                if (sacrifices.next() instanceof PowerRiteSacrifice) {
                    sacrifices.remove();
                }
            }
        }
    }

    private static boolean hasTeleportationEffect(RiteManager manager, Rite rite) {
        for (RiteEffect effect : manager.getEffects(rite)) {
            if (effect instanceof RiteEffectTeleportation) return true;
        }
        return false;
    }

    /** Convenience: true if the entity is a player, false for any other entity */
    public static boolean isPlayer(Entity entity) {
        return entity instanceof EntityPlayer;
    }

}
