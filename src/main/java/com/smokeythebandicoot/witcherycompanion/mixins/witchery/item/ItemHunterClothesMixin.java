package com.smokeythebandicoot.witcherycompanion.mixins.witchery.item;

import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.ItemTweaks.OtherItemsTweaks;
import com.smokeythebandicoot.witcherycompanion.utils.ArmorProtectionUtils;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraftforge.common.ISpecialArmor.ArmorProperties;
import net.msrandom.witchery.item.ItemHunterClothes;
import net.msrandom.witchery.util.CreatureUtil;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Mixins:
 * [Bugfix] Fix Witch Hunter armor counting its armor value twice (armor bar and damage reduction)
 * [Tweak] Make the armor bonus against vampires/werewolves configurable and based on the item's armor value
 */
@Mixin(ItemHunterClothes.class)
public abstract class ItemHunterClothesMixin extends ItemArmor {

    @Shadow(remap = false) @Final
    private boolean silvered;

    @Shadow(remap = false) @Final
    private boolean garlicked;

    private ItemHunterClothesMixin(ArmorMaterial materialIn, int renderIndexIn, EntityEquipmentSlot equipmentSlotIn) {
        super(materialIn, renderIndexIn, equipmentSlotIn);
    }

    /**
     * Forge adds getArmorDisplay() on top of the vanilla armor attribute to draw the armor bar. The pieces are plain
     * ItemArmor (leather), so the attribute already counts them: W:R returned the same value again, doubling the bar.
     **/
    @Inject(method = "getArmorDisplay", remap = false, at = @At("HEAD"), cancellable = true)
    private void witcherycompanion$noDoubleArmorOnBar(EntityPlayer player, ItemStack armor, int slot,
                                                      CallbackInfoReturnable<Integer> cir) {
        if (OtherItemsTweaks.hunterClothes_fixDoubleArmorCount) {
            cir.setReturnValue(0);
        }
    }

    /**
     * W:R returns a flat absorb ratio (armor/25) on top of the vanilla armor attribute, so the damage was reduced
     * twice. The original method is still executed (it also has the side effect of burning werewolf attackers), and
     * only its result is replaced: no absorb ratio, so the vanilla attribute does all the work, plus extra armor
     * points against vampires/werewolves, to emulate the set bonus
     **/
    @Inject(method = "getProperties", remap = false, at = @At("RETURN"), cancellable = true)
    private void witcherycompanion$attributeBasedProtection(EntityLivingBase entity, ItemStack armor, DamageSource source,
                                                            double damage, int slot, CallbackInfoReturnable<ArmorProperties> cir) {
        if (!OtherItemsTweaks.hunterClothes_fixDoubleArmorCount) {
            return;
        }

        ArmorProperties original = cir.getReturnValue();
        ArmorProperties fixed = new ArmorProperties(original.Priority, 0.0D, original.AbsorbMax);

        double multiplier = 1.0D;
        Entity attacker = source == null ? null : source.getTrueSource();
        if (attacker != null) {
            if (this.silvered && CreatureUtil.isWerewolf(attacker)) {
                multiplier = OtherItemsTweaks.hunterClothes_tweakWerewolfArmorMultiplier;
            } else if (this.garlicked && CreatureUtil.isVampire(attacker)) {
                multiplier = OtherItemsTweaks.hunterClothes_tweakVampireArmorMultiplier;
            }
        }

        if (multiplier > 1.0D) {
            double armorPoints = ArmorProtectionUtils.getArmorPoints(armor, this.armorType);
            fixed.Armor = ArmorProtectionUtils.getBonusArmor(armorPoints, multiplier);
        }
        cir.setReturnValue(fixed);
    }

}
