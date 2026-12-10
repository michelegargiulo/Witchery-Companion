package com.smokeythebandicoot.witcherycompanion.mixins.witchery.item;

import com.google.common.collect.Multimap;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.ItemTweaks.OtherItemsTweaks;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemSword;
import net.msrandom.witchery.item.ItemHuntsmanSpear;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Mixins:
 * [Bugfix] Huntsman's Spear has no attack speed attribute, so it swings as fast as a bare hand (and the tooltip does not show it)
 */
@Mixin(ItemHuntsmanSpear.class)
public abstract class ItemHuntsmanSpearMixin extends ItemSword {

    private ItemHuntsmanSpearMixin(ToolMaterial material) {
        super(material);
    }

    /**
     * W:R rebuilds the attribute modifiers of the item (damage only) instead of calling the ones of ItemSword, which
     * is where the attack speed of a sword comes from. The modifier is added to the result. The attack speed of a player
     * is 4.0 (bare hand), so the modifier is the wanted speed minus 4.0, like Minecraft does for the swords (1.6 = -2.4)
     **/
    @Inject(method = "getItemAttributeModifiers", remap = true, at = @At("RETURN"))
    private void witcherycompanion$addAttackSpeed(EntityEquipmentSlot slot, CallbackInfoReturnable<Multimap<String, AttributeModifier>> cir) {
        if (slot != EntityEquipmentSlot.MAINHAND || !OtherItemsTweaks.huntsmanSpear_fixMissingAttackSpeed) return;
        cir.getReturnValue().put(SharedMonsterAttributes.ATTACK_SPEED.getName(),
                new AttributeModifier(ATTACK_SPEED_MODIFIER, "Weapon modifier", OtherItemsTweaks.huntsmanSpear_tweakAttackSpeed - 4.0, 0));
    }

}
