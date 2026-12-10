package com.smokeythebandicoot.witcherycompanion.mixins.witchery.item;

import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.ItemTweaks.OtherItemsTweaks;
import com.smokeythebandicoot.witcherycompanion.utils.ArmorProtectionUtils;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraftforge.common.ISpecialArmor.ArmorProperties;
import net.msrandom.witchery.item.ItemVampireClothes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Mixins:
 * [Bugfix] Fix Vampire clothes counting their armor value twice (armor bar and damage reduction)
 * [Bugfix] Fix metallic Vampire armor having the armor value of leather instead of iron, as intended by W:R
 */
@Mixin(ItemVampireClothes.class)
public abstract class ItemVampireClothesMixin extends ItemArmor {

    /** Armor value intended by W:R: leather for cloth sets, iron for the metallic set **/
    @Shadow(remap = false) @Final
    private int realDamageReduction;

    private ItemVampireClothesMixin(ArmorMaterial materialIn, int renderIndexIn, EntityEquipmentSlot equipmentSlotIn) {
        super(materialIn, renderIndexIn, equipmentSlotIn);
    }

    /**
     * The items are built as leather ItemArmor, whose armor value feeds the vanilla armor attribute, while the
     * intended value (iron for the metallic set) was only applied through ISpecialArmor. The intended value is
     * moved to the field behind the attribute, so it stays the one source of truth: tweaker mods that edit the
     * armor value of the item after construction still work
     **/
    @Inject(method = "<init>", remap = false, at = @At("RETURN"))
    private void witcherycompanion$useIntendedArmorValue(EntityEquipmentSlot slot, ItemVampireClothes.Type type, CallbackInfo ci) {
        if (OtherItemsTweaks.vampireClothes_fixDoubleArmorCount) {
            ArmorProtectionUtils.setDamageReduceAmount(this, this.realDamageReduction);
        }
    }

    /** See ItemHunterClothesMixin: Forge adds this on top of the armor attribute, which already counts the item **/
    @Inject(method = "getArmorDisplay", remap = false, at = @At("HEAD"), cancellable = true)
    private void witcherycompanion$noDoubleArmorOnBar(EntityPlayer player, ItemStack armor, int slot,
                                                      CallbackInfoReturnable<Integer> cir) {
        if (OtherItemsTweaks.vampireClothes_fixDoubleArmorCount) {
            cir.setReturnValue(0);
        }
    }

    /** No flat absorb ratio: the vanilla armor attribute already reduces the damage **/
    @Inject(method = "getProperties", remap = false, at = @At("RETURN"), cancellable = true)
    private void witcherycompanion$attributeBasedProtection(EntityLivingBase entity, ItemStack armor, DamageSource source,
                                                            double damage, int slot, CallbackInfoReturnable<ArmorProperties> cir) {
        if (OtherItemsTweaks.vampireClothes_fixDoubleArmorCount) {
            ArmorProperties original = cir.getReturnValue();
            cir.setReturnValue(new ArmorProperties(original.Priority, 0.0D, original.AbsorbMax));
        }
    }

}
