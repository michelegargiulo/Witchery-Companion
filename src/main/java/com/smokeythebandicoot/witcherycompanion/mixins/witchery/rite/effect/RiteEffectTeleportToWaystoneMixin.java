package com.smokeythebandicoot.witcherycompanion.mixins.witchery.rite.effect;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.smokeythebandicoot.witcherycompanion.utils.TeleportationRiteUtils;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.msrandom.witchery.block.entity.TileEntityCircle.ActivatedRitual;
import net.msrandom.witchery.common.IPowerSource;
import net.msrandom.witchery.rite.effect.RiteEffectTeleportToWaystone;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Mixins:
 * [Tweak] Extra altar power cost (by distance, or flat for cross-dimension) for the Waystone Transposition rites
 * (position waystone and creature waystone), charged for each entity that is actually teleported. Cross-dimension
 * teleportation can be disabled
 */
@Mixin(RiteEffectTeleportToWaystone.class)
public abstract class RiteEffectTeleportToWaystoneMixin {

    @Unique private BlockPos witcherycompanion$pos;
    @Unique private ActivatedRitual witcherycompanion$ritual;
    @Unique private boolean witcherycompanion$messageSent;

    /** The rite runs synchronously on the server thread, so the context of the current run can be kept in fields */
    @Inject(method = "teleport", remap = false, at = @At("HEAD"))
    private void witcherycompanion$captureContext(World world, BlockPos pos, ActivatedRitual ritual,
                                                  CallbackInfoReturnable<Boolean> cir) {
        this.witcherycompanion$pos = pos;
        this.witcherycompanion$ritual = ritual;
        this.witcherycompanion$messageSent = false;
    }

    @Inject(method = "teleport", remap = false, at = @At("RETURN"))
    private void witcherycompanion$releaseContext(World world, BlockPos pos, ActivatedRitual ritual,
                                                  CallbackInfoReturnable<Boolean> cir) {
        this.witcherycompanion$pos = null;
        this.witcherycompanion$ritual = null;
    }

    /**
     * Wraps the teleportation of each single entity: checks the dimension policy and the altar power before, and
     * charges the power after, only if the entity has really been teleported
     */
    @WrapOperation(method = "teleport", remap = false, at = @At(value = "INVOKE", remap = false,
            target = "Lnet/msrandom/witchery/util/TeleportationUtil;teleportToLocation(Lnet/minecraft/world/World;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/Entity;IZ)Z"))
    private boolean witcherycompanion$chargeTeleportation(World world, ItemStack waystone, Entity entity, int radius,
                                                          boolean presetPosition, Operation<Boolean> original) {
        double[] destination = TeleportationRiteUtils.resolveWaystoneDestination(world, waystone);
        if (destination == null) {
            return original.call(world, waystone, entity, radius, presetPosition);
        }

        boolean crossDimension = entity.dimension != (int) destination[3];
        if (crossDimension && !TeleportationRiteUtils.isCrossDimensionAllowed()) {
            if (!this.witcherycompanion$messageSent) {
                this.witcherycompanion$messageSent = true;
                TeleportationRiteUtils.sendCrossDimensionDisabled(world, this.witcherycompanion$ritual);
            }
            return false;
        }

        double distance = crossDimension ? 0.0 : entity.getDistance(destination[0], destination[1], destination[2]);
        double cost = TeleportationRiteUtils.computeExtraCost(distance, crossDimension,
                TeleportationRiteUtils.isPlayer(entity));

        IPowerSource altar = null;
        if (cost > 0.0) {
            // The player is notified only once per rite run, to not spam when many entities cannot be paid
            altar = TeleportationRiteUtils.findAltarToPay(world, this.witcherycompanion$ritual,
                    this.witcherycompanion$pos, cost, !this.witcherycompanion$messageSent);
            if (altar == null) {
                this.witcherycompanion$messageSent = true;
                return false;
            }
        }

        boolean teleported = original.call(world, waystone, entity, radius, presetPosition);
        if (teleported) TeleportationRiteUtils.charge(altar, cost);
        return teleported;
    }

}
