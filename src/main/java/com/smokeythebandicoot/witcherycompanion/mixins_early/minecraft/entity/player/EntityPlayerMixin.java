package com.smokeythebandicoot.witcherycompanion.mixins_early.minecraft.entity.player;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.smokeythebandicoot.witcherycompanion.api.vanillaaccessors.player.IEntityPlayerAccessor;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.IntangibleEffect;
import com.smokeythebandicoot.witcherycompanion.utils.Mods;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.Loader;
import net.msrandom.witchery.init.WitcheryPotionEffects;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 Mixins:
 [Bugfix] Fix eyeHeight not scaling with Player height
 [Integration] Creature Powers API: the player does not collide with blocks while it has the Intangible effect (Vex power)
 [Priority] After Aqua Acrobatics (1000). It cancels the event and patch is not executed
    if AA is installed. AA compat is added in other ways
 */
@Mixin(value = EntityPlayer.class, priority = 1001)
public abstract class EntityPlayerMixin extends EntityLivingBase implements IEntityPlayerAccessor {

    @Unique
    public float witchery_Patcher$currentResizingScale = 1.0f;

    @Unique
    private float witchery_Patcher$currentFormWidthScale = 1.0f;

    @Unique
    private float witchery_Patcher$currentFormHeightScale = 1.5f;

    @Unique
    private float witchery_Patcher$currentFormEyeHeightScale = 1.0f;

    @Unique
    private float witchery_Patcher$currentFormStepHeightScale = 1.0f;

    @Shadow(remap = false)
    public float eyeHeight;

    @Shadow(remap = false)
    public abstract float getDefaultEyeHeight();

    private EntityPlayerMixin(World worldIn) {
        super(worldIn);
    }

    /** Minecraft sets noClip from the spectator mode at the start of every update of the player, which would undo it: it is set
     * again right after, on both sides because the client moves the player and the server checks the movement **/
    @Inject(method = "onUpdate", remap = true, at = @At(value = "FIELD", opcode = Opcodes.PUTFIELD, shift = At.Shift.AFTER,
            target = "Lnet/minecraft/entity/player/EntityPlayer;noClip:Z"))
    private void witcherycompanion$intangibleNoClip(CallbackInfo ci) {
        if (IntangibleEffect.isIntangible(this)) {
            this.noClip = true;
        }
    }

    /** This Mixin updates player size accounting for Resizing Potion and player transformation. This patch
     * disables itself if Aqua Acrobatic is loaded, as it is handled on AA side */
    @Inject(method = "updateSize", remap = true, cancellable = true, at = @At(value = "HEAD"))
    private void updateSizeBeforeWitcheryAsm(CallbackInfo ci) {
        // If Aqua Acrobatics mod is loaded, then do not perform this. AA compat
        // is handled on the AA side
        if (!ModConfig.PatchesConfiguration.PotionTweaks.ResizingPotionTweaks.resizing_fixEffectOnPlayers ||
                Loader.isModLoaded(Mods.AQUAACROBATICS)) {
            return;
        }

        float width;
        float height;

        if (this.isElytraFlying()) {
            width = 0.6F;
            height = 0.6F;
        } else if (this.isPlayerSleeping()) {
            width = 0.2F;
            height = 0.2F;
        } else if (this.isSneaking()) {
            width = 0.6F;
            height = 1.65F;
        } else {
            width = 0.6F;
            height = 1.8F;
        }

        // Include this so that when effect wears off the player is forced into
        // it's original size
        if (this.isPotionActive(WitcheryPotionEffects.RESIZING)) {
            width *= witchery_Patcher$currentResizingScale;
            height *= witchery_Patcher$currentResizingScale;
        } else {
            witchery_Patcher$currentResizingScale = 1.0f;
        }
        this.stepHeight = witchery_Patcher$currentResizingScale * 0.6f;

        // Account for transformation when computing size
        // Those params are set in ShapeShiftMixin class
        width *= witchery_Patcher$currentFormWidthScale;
        height *= witchery_Patcher$currentFormHeightScale;
        this.eyeHeight = height * witchery_Patcher$currentFormEyeHeightScale;
        this.stepHeight *= witchery_Patcher$currentFormStepHeightScale;

        if (width != this.width || height != this.height) {
            AxisAlignedBB axisalignedbb = this.getEntityBoundingBox();
            axisalignedbb = new AxisAlignedBB(axisalignedbb.minX, axisalignedbb.minY, axisalignedbb.minZ, axisalignedbb.minX + (double)width, axisalignedbb.minY + (double)height, axisalignedbb.minZ + (double)width);

            if (!this.world.collidesWithAnyBlock(axisalignedbb)) {
                this.setSize(width, height);
            }
        }

        ci.cancel();
        net.minecraftforge.fml.common.FMLCommonHandler.instance().onPlayerPostTick((EntityPlayer)(Object)this);
    }

    /** This Mixin updates player eye height by cancelling Witchery ASM-injected call to ResizingUtils.getPlayerEyeHeight
     * and replacing it with a version that uses the injected variables. This patch
     *  disables itself if Aqua Acrobatic is loaded, as it is handled on AA side */
    @Dynamic("Injection point added by Witchery")
    @WrapOperation(method = "getEyeHeight", remap = true, at = @At(value = "INVOKE", remap = false,
            target = "Lnet/msrandom/witchery/util/ResizingUtils;getPlayerEyeHeight(Lnet/minecraft/entity/player/EntityPlayer;F)F"))
    private float updateEyeHeightBeforeWitcheryAsm(EntityPlayer player, float eyeHeight, Operation<Float> original) {
        if (!ModConfig.PatchesConfiguration.PotionTweaks.ResizingPotionTweaks.resizing_fixEffectOnPlayers ||
                Loader.isModLoaded(Mods.AQUAACROBATICS)) {
            return original.call(player, eyeHeight);
        }
        return eyeHeight;
    }

    @Override
    public float witcherycompanion$accessor$getCurrentResizingScale() {
        return witchery_Patcher$currentResizingScale;
    }

    @Override
    public void witcherycompanion$accessor$setCurrentResizingScale(float scale) {
        this.witchery_Patcher$currentResizingScale = scale;
    }

    @Override
    public float witcherycompanion$accessor$getCurrentFormWidthScale() {
        return witchery_Patcher$currentFormWidthScale;
    }

    @Override
    public void witcherycompanion$accessor$setCurrentFormWidthScale(float scale) {
        this.witchery_Patcher$currentFormWidthScale = scale;
    }

    @Override
    public float witcherycompanion$accessor$getCurrentFormHeightScale() {
        return witchery_Patcher$currentFormHeightScale;
    }

    @Override
    public void witcherycompanion$accessor$setCurrentFormHeightScale(float scale) {
        this.witchery_Patcher$currentFormHeightScale = scale;
    }

    @Override
    public float witcherycompanion$accessor$getCurrentFormEyeHeightScale() {
        return witchery_Patcher$currentFormEyeHeightScale;
    }

    @Override
    public void witcherycompanion$accessor$setCurrentFormEyeHeightScale(float scale) {
        this.witchery_Patcher$currentFormEyeHeightScale = scale;
    }

    @Override
    public float witcherycompanion$accessor$getCurrentFormStepHeightScale() {
        return witchery_Patcher$currentFormStepHeightScale;
    }

    @Override
    public void witcherycompanion$accessor$setCurrentFormStepHeightScale(float scale) {
        this.witchery_Patcher$currentFormStepHeightScale = scale;
    }

}
