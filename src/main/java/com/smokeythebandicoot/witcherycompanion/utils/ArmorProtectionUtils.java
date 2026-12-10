package com.smokeythebandicoot.witcherycompanion.utils;

import com.google.common.collect.Multimap;
import com.smokeythebandicoot.witcherycompanion.WitcheryCompanion;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

import java.util.Collection;

/** Helpers for the Witch Hunter and Vampire armor protection fixes. Plain code, no lambdas (usable from mixins) **/
public class ArmorProtectionUtils {

    /**
     * Returns the armor points that the stack gives to its wearer in the given slot, i.e. the sum of the flat
     * (operation 0) modifiers of the vanilla armor attribute. It is the very same value that feeds the armor bar
     * and the vanilla damage formula, so it includes whatever a tweaker mod has changed on the item
     **/
    public static double getArmorPoints(ItemStack stack, EntityEquipmentSlot slot) {
        Multimap<String, AttributeModifier> modifiers = stack.getAttributeModifiers(slot);
        Collection<AttributeModifier> armorModifiers = modifiers.get(SharedMonsterAttributes.ARMOR.getName());
        double total = 0.0D;
        for (AttributeModifier modifier : armorModifiers) {
            if (modifier.getOperation() == 0) {
                total += modifier.getAmount();
            }
        }
        return total;
    }

    /** Extra armor points that bring base armor points up to base * multiplier. Never negative **/
    public static double getBonusArmor(double baseArmorPoints, double multiplier) {
        return Math.max(0.0D, baseArmorPoints * (multiplier - 1.0D));
    }

    /**
     * Sets ItemArmor.damageReduceAmount (final) of an armor item. This is the field that feeds the vanilla
     * armor attribute modifier. Failure is not fatal: the item keeps the value it already had
     **/
    public static void setDamageReduceAmount(ItemArmor armor, int value) {
        try {
            net.minecraftforge.fml.relauncher.ReflectionHelper.setPrivateValue(ItemArmor.class, armor, value,
                    "damageReduceAmount", "field_77879_b");
        } catch (RuntimeException e) {
            WitcheryCompanion.logger.warn("Could not set the armor value of " + armor.getRegistryName() + ": " + e);
        }
    }

}
