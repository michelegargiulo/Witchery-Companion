package com.smokeythebandicoot.witcherycompanion.mixins.witchery.rite.effect;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.smokeythebandicoot.witcherycompanion.utils.TeleportationRiteUtils;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.msrandom.witchery.block.entity.TileEntityCircle.ActivatedRitual;
import net.msrandom.witchery.common.IPowerSource;
import net.msrandom.witchery.rite.effect.RiteEffectTeleportEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Mixins:
 * [Tweak] Extra altar power cost (by distance, or flat for cross-dimension) for the Entity Transposition rite,
 * scaled differently if the pulled entity is a player or any other entity. Cross-dimension teleportation can be
 * disabled
 */
@Mixin(RiteEffectTeleportEntity.class)
public abstract class RiteEffectTeleportEntityMixin {

    @Unique private World witcherycompanion$world;
    @Unique private BlockPos witcherycompanion$pos;
    @Unique private ActivatedRitual witcherycompanion$ritual;
    @Unique private boolean witcherycompanion$aborted;

    /** The rite runs synchronously on the server thread, so the context of the current run can be kept in fields */
    @Inject(method = "teleport", remap = false, at = @At("HEAD"))
    private void witcherycompanion$captureContext(World world, BlockPos pos, ActivatedRitual ritual,
                                                  CallbackInfoReturnable<Boolean> cir) {
        this.witcherycompanion$world = world;
        this.witcherycompanion$pos = pos;
        this.witcherycompanion$ritual = ritual;
        this.witcherycompanion$aborted = false;
    }

    /** If the teleportation was refused for the lack of power or by the dimension policy, the rite fails (and refunds) */
    @Inject(method = "teleport", remap = false, at = @At("RETURN"), cancellable = true)
    private void witcherycompanion$finish(World world, BlockPos pos, ActivatedRitual ritual,
                                          CallbackInfoReturnable<Boolean> cir) {
        if (this.witcherycompanion$aborted) {
            cir.setReturnValue(false);
        }
        this.witcherycompanion$world = null;
        this.witcherycompanion$pos = null;
        this.witcherycompanion$ritual = null;
        this.witcherycompanion$aborted = false;
    }

    /**
     * Wraps the final teleportation of the bound entity, reached only after all of Witchery's checks (immunity,
     * poppets, Ender Inhibition, Spirit World) passed. The entity is pulled to the circle, so the distance is the
     * one between the entity and the circle
     */
    @WrapOperation(method = "teleport", remap = false, at = @At(value = "INVOKE", remap = false,
            target = "Lnet/msrandom/witchery/util/TeleportationUtil;teleportToLocation(Lnet/minecraft/util/math/BlockPos;ILnet/minecraft/entity/Entity;Z)V"))
    private void witcherycompanion$chargeTeleportation(BlockPos destination, int dimension, Entity entity,
                                                       boolean presetPosition, Operation<Void> original) {
        World world = this.witcherycompanion$world;
        boolean crossDimension = entity.dimension != dimension;
        if (crossDimension && !TeleportationRiteUtils.isCrossDimensionAllowed()) {
            TeleportationRiteUtils.sendCrossDimensionDisabled(world, this.witcherycompanion$ritual);
            this.witcherycompanion$aborted = true;
            return;
        }

        double distance = crossDimension ? 0.0 :
                entity.getDistance(destination.getX() + 0.5, destination.getY(), destination.getZ() + 0.5);
        double cost = TeleportationRiteUtils.computeExtraCost(distance, crossDimension,
                TeleportationRiteUtils.isPlayer(entity));

        IPowerSource altar = null;
        if (cost > 0.0) {
            altar = TeleportationRiteUtils.findAltarToPay(world, this.witcherycompanion$ritual,
                    this.witcherycompanion$pos, cost, true);
            if (altar == null) {
                this.witcherycompanion$aborted = true;
                return;
            }
        }

        original.call(destination, dimension, entity, presetPosition);
        TeleportationRiteUtils.charge(altar, cost);
    }

}
