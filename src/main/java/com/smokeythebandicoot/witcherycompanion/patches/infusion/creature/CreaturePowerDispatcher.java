package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.msrandom.witchery.infusion.OtherwhereInfusion;
import net.msrandom.witchery.infusion.creature.CreatureAbility;
import net.msrandom.witchery.infusion.creature.CreaturePower;
import net.msrandom.witchery.infusion.creature.CreaturePowerData;
import net.msrandom.witchery.util.WitcheryUtils;

/** Calls the events of the custom creature powers that W:R has no hook for */
public final class CreaturePowerDispatcher {

    /** Range that W:R uses to find what the player is aiming at when a power is activated */
    private static final double ACTIVATION_RANGE = 15.0;

    private CreaturePowerDispatcher() { }

    /** The custom abilities of the creature power that the player has. Empty if the player has none */
    private static java.util.List<ScriptedCreatureAbility> scriptedAbilities(EntityPlayer player) {
        java.util.List<ScriptedCreatureAbility> result = java.util.Collections.emptyList();
        CreaturePowerData data = WitcheryUtils.getExtension(player).creaturePower;
        if (data == null) return result;
        CreaturePower power = data.getPower();
        if (power == null) return result;
        for (CreatureAbility ability : power.getAbilities()) {
            if (ability instanceof ScriptedCreatureAbility) {
                if (result.isEmpty()) result = new java.util.ArrayList<>(2);
                result.add((ScriptedCreatureAbility) ability);
            }
        }
        return result;
    }

    /** True if the player has the creature power of that custom power id (CreaturePowerApi.registerPower) */
    public static boolean hasCustomPower(EntityPlayer player, ResourceLocation powerId) {
        for (ScriptedCreatureAbility ability : scriptedAbilities(player)) {
            if (ability.getPowerId().equals(powerId)) return true;
        }
        return false;
    }

    /** A creature was hurt by the player. Server only */
    public static void dispatchAttack(EntityPlayer player, LivingHurtEvent event) {
        for (ScriptedCreatureAbility ability : scriptedAbilities(player)) {
            ability.onAttack(player.world, player, event);
        }
    }

    /** An effect is about to be applied to the player. Server only. @return true if the effect must be denied */
    public static boolean dispatchPotionApplicable(EntityPlayer player, PotionEffect effect) {
        boolean denied = false;
        for (ScriptedCreatureAbility ability : scriptedAbilities(player)) {
            denied |= ability.onPotionApplicable(player.world, player, effect);
        }
        return denied;
    }

    /** An effect of the player is about to do its work. Server only. @return true if what it does must be canceled */
    public static boolean dispatchPotionEffect(EntityPlayer player, Potion potion, int amplifier, double health,
                                               @Nullable Entity source, @Nullable Entity indirectSource) {
        boolean taken = false;
        for (ScriptedCreatureAbility ability : scriptedAbilities(player)) {
            taken |= ability.onPotionEffect(player.world, player, potion, amplifier, health, source, indirectSource);
        }
        return taken;
    }

    /** Client only. Product of the multipliers that the custom powers of the player give to its movement input */
    public static float getInputMultiplier(EntityPlayer player) {
        float multiplier = 1.0F;
        for (ScriptedCreatureAbility ability : scriptedAbilities(player)) {
            multiplier *= ability.getInputMultiplier(player.world, player);
        }
        return multiplier;
    }

    /**
     * Gives the custom powers of the player the chance to take a release of the Witch's Hand while sneaking. Server only
     * @param useDuration ticks that the Witch's Hand was held
     * @return true if one of them took the action
     */
    public static boolean dispatchSneakActivation(World world, EntityPlayer player, int useDuration) {
        CreaturePowerData data = WitcheryUtils.getExtension(player).creaturePower;
        if (data == null) return false;
        CreaturePower power = data.getPower();
        if (power == null) return false;

        RayTraceResult hit = null;
        boolean handled = false;
        for (CreatureAbility ability : power.getAbilities()) {
            if (!(ability instanceof ScriptedCreatureAbility)) continue;
            // Only computed if there is someone to give it to. Same call and range as W:R for its own activation
            if (hit == null) hit = OtherwhereInfusion.doCustomRayTrace(world, player, true, ACTIVATION_RANGE);
            handled |= ((ScriptedCreatureAbility) ability).onSneakActivate(world, player, useDuration, hit);
        }
        return handled;
    }

}
