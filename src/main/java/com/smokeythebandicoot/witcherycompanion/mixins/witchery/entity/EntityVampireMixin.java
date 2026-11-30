package com.smokeythebandicoot.witcherycompanion.mixins.witchery.entity;

import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.EntityTweaks;
import com.smokeythebandicoot.witcherycompanion.patches.entity.vampire.VampireAIPatch;
import com.smokeythebandicoot.witcherycompanion.utils.LootTables;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.item.Item;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.msrandom.witchery.entity.EntityVampire;
import net.msrandom.witchery.util.WitcheryUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Mixins:
 * [Tweak] Introduce own loot table
 * [Bugfix] Fix Vampires never attacking: the melee attack AI was missing (see VampireAIPatch)
 * [Tweak] Blood drinking particles every time a Vampire hits a villager (see VampireParticlePatch)
 */
@Mixin(EntityVampire.class)
public abstract class EntityVampireMixin extends EntityCreature {

    private EntityVampireMixin(World worldIn) {
        super(worldIn);
    }

    @Inject(method = "getDropItem", remap = false, cancellable = true, at = @At("HEAD"))
    protected void dropFewItems(CallbackInfoReturnable<Item> cir) {
        if (ModConfig.PatchesConfiguration.LootTweaks.vampire_tweakLootTable) {
            cir.cancel();
        }
    }

    /** Fixes the AI tasks after W:R has set them up in the constructor */
    @Inject(method = "<init>", remap = false, at = @At("TAIL"))
    private void witcherycompanion$fixMeleeAI(World world, CallbackInfo ci) {
        if (EntityTweaks.OtherEntitiesTweaks.vampireMob_fixAI) {
            VampireAIPatch.fixMeleeAI(this);
        }
    }

    /** Witchery only spawns particles when the blood drain succeeds, which is one hit out of ten. The Vampire drinks the
     * blood of a villager only at that moment, but a hit is the visible part, so the particles are shown at every hit */
    @Inject(method = "attackEntityAsMob", remap = false, at = @At("RETURN"))
    private void witcherycompanion$bloodDrinkParticles(Entity target, CallbackInfoReturnable<Boolean> cir) {
        Boolean hit = cir.getReturnValue();
        if (EntityTweaks.OtherEntitiesTweaks.vampireMob_tweakBloodDrinkParticles && hit != null && hit && target instanceof EntityVillager && !this.world.isRemote) {
            WitcheryUtils.addNewParticles(world, EnumParticleTypes.REDSTONE,
                    target.posX, target.posY + target.height * 0.8D, target.posZ, 0.0D, 20, 0.5D, 0.2D);
        }
    }

    @Override
    public ResourceLocation getLootTable() {
        return ModConfig.PatchesConfiguration.LootTweaks.vampire_tweakLootTable ? LootTables.VAMPIRE : null;
    }

}
