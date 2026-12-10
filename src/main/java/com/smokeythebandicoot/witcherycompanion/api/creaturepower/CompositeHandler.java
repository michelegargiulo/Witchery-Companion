package com.smokeythebandicoot.witcherycompanion.api.creaturepower;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Several handlers that act as one: a power can have the behaviours of other powers plus its own. Every event goes to all
 * of them, in order. Costs add up, a refusal ({@link CreaturePowerContext.Activation#deny()}) by any of them stands, a
 * sneak activation is taken if any takes it, an effect is canceled or denied if any does, movement multipliers multiply,
 * and the speed-up is allowed only if all allow it.
 */
public class CompositeHandler implements CreaturePowerHandler {

    private final List<CreaturePowerHandler> handlers;

    public CompositeHandler(CreaturePowerHandler... handlers) {
        this.handlers = new ArrayList<>(Arrays.asList(handlers));
    }

    @Override
    public int getActivationCost(CreaturePowerContext.Activation context) {
        int cost = 0;
        for (CreaturePowerHandler handler : handlers) cost += Math.max(0, handler.getActivationCost(context));
        return cost;
    }

    @Override
    public void onActivate(CreaturePowerContext.Activation context) {
        for (CreaturePowerHandler handler : handlers) handler.onActivate(context);
    }

    @Override
    public boolean onSneakActivate(CreaturePowerContext.Activation context) {
        boolean taken = false;
        for (CreaturePowerHandler handler : handlers) taken |= handler.onSneakActivate(context);
        return taken;
    }

    @Override
    public void onServerTick(CreaturePowerContext context) {
        for (CreaturePowerHandler handler : handlers) handler.onServerTick(context);
    }

    @Override
    public void onClientTick(CreaturePowerContext context) {
        for (CreaturePowerHandler handler : handlers) handler.onClientTick(context);
    }

    @Override
    public void onHurt(CreaturePowerContext.Hurt context) {
        for (CreaturePowerHandler handler : handlers) handler.onHurt(context);
    }

    @Override
    public void onFall(CreaturePowerContext.Fall context) {
        for (CreaturePowerHandler handler : handlers) handler.onFall(context);
    }

    @Override
    public void onAttack(CreaturePowerContext.Attack context) {
        for (CreaturePowerHandler handler : handlers) handler.onAttack(context);
    }

    @Override
    public void onPotionApplicable(CreaturePowerContext.PotionApplicable context) {
        for (CreaturePowerHandler handler : handlers) handler.onPotionApplicable(context);
    }

    @Override
    public boolean onPotionEffect(CreaturePowerContext.PotionPulse context) {
        boolean taken = false;
        for (CreaturePowerHandler handler : handlers) taken |= handler.onPotionEffect(context);
        return taken;
    }

    @Override
    public float getInputMultiplier(CreaturePowerContext context) {
        float multiplier = 1.0F;
        for (CreaturePowerHandler handler : handlers) multiplier *= handler.getInputMultiplier(context);
        return multiplier;
    }

    @Override
    public boolean allowSpeedUp() {
        for (CreaturePowerHandler handler : handlers) {
            if (!handler.allowSpeedUp()) return false;
        }
        return true;
    }

}
