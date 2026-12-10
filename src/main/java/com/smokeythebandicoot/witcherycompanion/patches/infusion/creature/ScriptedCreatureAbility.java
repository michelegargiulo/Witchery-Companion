package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature;

import com.smokeythebandicoot.witcherycompanion.api.CreaturePowerApi;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerDefinition;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.msrandom.witchery.infusion.creature.CreatureAbility;

import javax.annotation.Nullable;

/**
 * Creature ability that hands every event of W:R to the handler of a custom creature power (CreaturePowerApi). It only
 * holds the id of the power, and looks the handler up at every call: this way a copy of the ability created from a
 * network packet or from the data works like the original, and re-registering a power takes effect immediately.
 * If the power does not exist (a client with different scripts than the server) the ability does nothing.
 */
public class ScriptedCreatureAbility extends CreatureAbility {

    /** A cost that no player can pay (the most charges that a player can hold is 20) */
    private static final int DENIED_COST = 1000;

    private final ResourceLocation powerId;

    public ScriptedCreatureAbility(CreatureAbility.AbilitySerializer<?> serializer, ResourceLocation powerId) {
        super(serializer);
        this.powerId = powerId;
    }

    public ResourceLocation getPowerId() {
        return powerId;
    }

    @Nullable
    private CreaturePowerDefinition definition() {
        return CreaturePowerApi.getDefinition(powerId);
    }

    @Override
    public int activateCost(World world, EntityPlayer player, int useDuration, RayTraceResult hit) {
        CreaturePowerDefinition definition = definition();
        if (definition == null) return 0;
        try {
            CreaturePowerContext.Activation context = new CreaturePowerContext.Activation(world, player, powerId, useDuration, hit);
            int cost = definition.getHandler().getActivationCost(context);
            // More than the charges a player can ever have: W:R refuses the activation before spending anything
            if (context.isDenied()) return DENIED_COST;
            return Math.max(0, cost);
        } catch (RuntimeException e) {
            definition.reportFailure("activation cost", e);
            return 0;
        }
    }

    @Override
    public void onActivate(World world, EntityPlayer player, int useDuration, RayTraceResult hit) {
        CreaturePowerDefinition definition = definition();
        if (definition == null) return;
        try {
            definition.getHandler().onActivate(new CreaturePowerContext.Activation(world, player, powerId, useDuration, hit));
        } catch (RuntimeException e) {
            definition.reportFailure("activation", e);
        }
    }

    /**
     * The Witch's Hand was released while sneaking (see InfernalInfusionMixin). W:R has no hook for it
     * @return true if the handler took the action
     */
    public boolean onSneakActivate(World world, EntityPlayer player, int useDuration, @Nullable RayTraceResult hit) {
        CreaturePowerDefinition definition = definition();
        if (definition == null) return false;
        try {
            return definition.getHandler().onSneakActivate(new CreaturePowerContext.Activation(world, player, powerId, useDuration, hit));
        } catch (RuntimeException e) {
            definition.reportFailure("sneak activation", e);
            return false;
        }
    }

    /** W:R calls this one on the client of the player only (see CreaturePowerTickHandler for the server) */
    @Override
    public void onUpdate(World world, EntityPlayer player) {
        if (!world.isRemote) return;
        CreaturePowerDefinition definition = definition();
        if (definition == null) return;
        try {
            definition.getHandler().onClientTick(new CreaturePowerContext(world, player, powerId));
        } catch (RuntimeException e) {
            definition.reportFailure("client tick", e);
        }
    }

    /** Called by CreaturePowerTickHandler. W:R has no server tick for the abilities */
    public void onServerTick(World world, EntityPlayer player) {
        if (world.isRemote) return;
        CreaturePowerDefinition definition = definition();
        if (definition == null) return;
        try {
            definition.getHandler().onServerTick(new CreaturePowerContext(world, player, powerId));
        } catch (RuntimeException e) {
            definition.reportFailure("server tick", e);
        }
    }

    @Override
    public void onDamage(World world, EntityPlayer player, LivingHurtEvent event) {
        CreaturePowerDefinition definition = definition();
        if (definition == null) return;
        try {
            definition.getHandler().onHurt(new CreaturePowerContext.Hurt(world, player, powerId, event));
        } catch (RuntimeException e) {
            definition.reportFailure("hurt", e);
        }
    }

    @Override
    public void onFalling(World world, EntityPlayer player, LivingFallEvent event) {
        CreaturePowerDefinition definition = definition();
        if (definition == null) return;
        try {
            definition.getHandler().onFall(new CreaturePowerContext.Fall(world, player, powerId, event));
        } catch (RuntimeException e) {
            definition.reportFailure("fall", e);
        }
    }

    /** @see com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler#onAttack */
    public void onAttack(World world, EntityPlayer player, LivingHurtEvent event) {
        CreaturePowerDefinition definition = definition();
        if (definition == null) return;
        try {
            definition.getHandler().onAttack(new CreaturePowerContext.Attack(world, player, powerId, event));
        } catch (RuntimeException e) {
            definition.reportFailure("attack", e);
        }
    }

    /** @return true if the handler denied the effect */
    public boolean onPotionApplicable(World world, EntityPlayer player, PotionEffect effect) {
        CreaturePowerDefinition definition = definition();
        if (definition == null) return false;
        try {
            CreaturePowerContext.PotionApplicable context = new CreaturePowerContext.PotionApplicable(world, player, powerId, effect);
            definition.getHandler().onPotionApplicable(context);
            return context.isDenied();
        } catch (RuntimeException e) {
            definition.reportFailure("potion applicable", e);
            return false;
        }
    }

    /** @return true if the handler took over what the effect does */
    public boolean onPotionEffect(World world, EntityPlayer player, net.minecraft.potion.Potion potion, int amplifier, double health,
                                  @Nullable net.minecraft.entity.Entity source, @Nullable net.minecraft.entity.Entity indirectSource) {
        CreaturePowerDefinition definition = definition();
        if (definition == null) return false;
        try {
            return definition.getHandler().onPotionEffect(new CreaturePowerContext.PotionPulse(world, player, powerId, potion, amplifier,
                    health, source, indirectSource));
        } catch (RuntimeException e) {
            definition.reportFailure("potion effect", e);
            return false;
        }
    }

    /** Client only */
    public float getInputMultiplier(World world, EntityPlayer player) {
        CreaturePowerDefinition definition = definition();
        if (definition == null) return 1.0F;
        try {
            return definition.getHandler().getInputMultiplier(new CreaturePowerContext(world, player, powerId));
        } catch (RuntimeException e) {
            definition.reportFailure("input multiplier", e);
            return 1.0F;
        }
    }

    @Override
    public boolean allowSpeedUp() {
        CreaturePowerDefinition definition = definition();
        if (definition == null) return true;
        try {
            return definition.getHandler().allowSpeedUp();
        } catch (RuntimeException e) {
            definition.reportFailure("allow speed up", e);
            return true;
        }
    }

}
