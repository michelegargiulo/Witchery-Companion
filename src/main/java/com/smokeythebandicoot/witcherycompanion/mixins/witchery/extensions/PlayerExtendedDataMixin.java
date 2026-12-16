package com.smokeythebandicoot.witcherycompanion.mixins.witchery.extensions;

import com.smokeythebandicoot.witcherycompanion.api.accessors.extensions.IPlayerSkillsAccessor;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.msrandom.witchery.extensions.PlayerExtendedData;
import net.msrandom.witchery.extensions.WitcheryExtendedData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Mixins:
 * [Feature] Implement Throwing Skill
 * [Feature] Accessor to set the skills (used by the /witcheryskill command)
 * [Bugfix] Creature power of a creature that does not exist anymore crashes the loading of the player data
 */
@Mixin(PlayerExtendedData.class)
public abstract class PlayerExtendedDataMixin extends WitcheryExtendedData<EntityPlayer> implements IPlayerSkillsAccessor {

    @Shadow(remap = false)
    private int throwingSkill;

    @Shadow(remap = false)
    private int bottlingSkill;

    @Override
    public int witcherycompanion$accessor$getBottlingSkillRaw() { return this.bottlingSkill; }

    @Override
    public void witcherycompanion$accessor$setBottlingSkill(int skill) { this.bottlingSkill = skill; }

    @Override
    public int witcherycompanion$accessor$getThrowingSkillRaw() { return this.throwingSkill; }

    @Override
    public void witcherycompanion$accessor$setThrowingSkill(int skill) { this.throwingSkill = skill; }

    /** This Mixin actually implements reading the Throwing Skill from player NBT **/
    @Inject(method = "read", remap = false, at = @At("HEAD"))
    private void readThrowingSkill(NBTTagCompound tag, CallbackInfo ci) {
        if (!ModConfig.PatchesConfiguration.BrewsTweaks.common_fixThrowingSkill) return;
        //this.throwingSkill = tag.getInteger("ThrowingSkill");
        this.throwingSkill = 0;
    }

    /** W:R rebuilds the creature power from the id of the creature, and the constructor refuses a creature that is not
     * registered anymore (the mod was removed): the player data cannot be loaded. The power is dropped before it is read **/
    @Inject(method = "read", remap = false, at = @At("HEAD"))
    private void witcherycompanion$dropUnknownCreaturePower(NBTTagCompound tag, CallbackInfo ci) {
        if (!ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.creaturePowers_fixRemovedPower) return;
        if (!tag.hasKey("CreatureAbility")) return;
        String id = tag.getCompoundTag("CreatureAbility").getString("ID");
        if (id.isEmpty() || EntityList.getClass(new ResourceLocation(id)) == null) {
            tag.removeTag("CreatureAbility");
        }
    }

    /** Getting the throwing skill actually returns it, instead of the bottling skill **/
    @Inject(method = "getThrowingSkill", remap = false, cancellable = true, at = @At("HEAD"))
    public void getThrowingSkill(CallbackInfoReturnable<Integer> cir) {
        if (!ModConfig.PatchesConfiguration.BrewsTweaks.common_fixThrowingSkill) return;
        cir.setReturnValue(this.throwingSkill);
    }

    /** Increments the throwing skill actually and returns the new value **/
    @Inject(method = "increaseThrowingSkill", remap = false, cancellable = true, at = @At("HEAD"))
    public void increaseThrowingSkill(CallbackInfoReturnable<Integer> cir) {
        if (!ModConfig.PatchesConfiguration.BrewsTweaks.common_fixThrowingSkill) return;
        this.throwingSkill = Math.min(this.throwingSkill + 1, 100);
        cir.setReturnValue(throwingSkill);
    }

}
