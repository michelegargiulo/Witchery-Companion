package com.smokeythebandicoot.witcherycompanion.api.creaturepower;

/**
 * The behaviour of a custom creature power. Every method has an empty default, so a handler only overrides the
 * events it needs. The events are the ones that W:R gives to its own creature abilities (CreatureAbility), plus a
 * server tick: W:R only ticks the abilities on the client of the player, which is not enough to change the world.
 * <p>
 * Exceptions thrown by a handler are caught and logged (once per event), they do not crash the game.
 */
public interface CreaturePowerHandler {

    /**
     * Charges that an activation costs, on top of the 1 that W:R always charges. The charges are checked before the
     * power is activated (the activation fails if the player does not have enough) and spent after it, exactly like
     * the cost of the W:R abilities. Called on the server, once per activation attempt. Must not change anything
     * (it can be called and then followed by a failed activation, for example if the infusion energy is not enough).
     * To refuse the activation instead, see {@link CreaturePowerContext.Activation#deny()}
     * @return extra charges, 0 or more (a negative value counts as 0)
     */
    default int getActivationCost(CreaturePowerContext.Activation context) {
        return 0;
    }

    /**
     * The player activated the power (held right-click with the Witch's Hand and released it, with the Infernal infusion).
     * Called on the server only, after the charges were checked and the infusion energy was spent. W:R charges 1 charge and
     * 1 infusion energy for every activation of any power, plus what {@link #getActivationCost} adds
     */
    default void onActivate(CreaturePowerContext.Activation context) { }

    /**
     * The player released the Witch's Hand while sneaking. W:R uses that to send the enslaved creatures to a block, and
     * never activates the creature power, so this is the way to give a power a second activation. Called on the server
     * only. Nothing is charged: check and spend the resources with the context, and set a cooldown if needed
     * ({@link CreaturePowerContext#setCooldown(int)}).
     * @return true if the power took the action: W:R's own sneaking action (commanding the enslaved creatures) is skipped.
     *         False (the default) leaves it as it is
     */
    default boolean onSneakActivate(CreaturePowerContext.Activation context) {
        return false;
    }

    /** Every tick, on the server, for every player that has this power. The power must have been sacrificed, charges are not required */
    default void onServerTick(CreaturePowerContext context) { }

    /**
     * Every tick, on the client of the player that has this power (and only there). This is the tick that W:R gives to
     * its own abilities, which use it to change the movement of the player (the only thing that the client decides)
     */
    default void onClientTick(CreaturePowerContext context) { }

    /** The player that has this power is about to be hurt. Server only. The event can be changed or canceled */
    default void onHurt(CreaturePowerContext.Hurt context) { }

    /** The player that has this power is falling. Called on both sides. The event can be changed or canceled */
    default void onFall(CreaturePowerContext.Fall context) { }

    /**
     * A creature was hurt by the player that has this power. Server only. Called before the damage is applied: the event can
     * be changed or canceled. Not called when the victim is the player itself
     */
    default void onAttack(CreaturePowerContext.Attack context) { }

    /**
     * An effect is about to be applied to the player that has this power. Server only. Deny it with
     * {@link CreaturePowerContext.PotionApplicable#deny()}: it is not applied, like when a creature is immune to it. Effects that
     * the handler applies itself while handling this event go through the handlers again
     */
    default void onPotionApplicable(CreaturePowerContext.PotionApplicable context) { }

    /**
     * An effect of the player that has this power is about to do its work: Regeneration and Poison do it every few ticks,
     * Instant Health and Instant Damage once, when they are applied. Server only.
     * @return true to cancel what Minecraft would do (heal, damage...): the handler does something else
     */
    default boolean onPotionEffect(CreaturePowerContext.PotionPulse context) {
        return false;
    }

    /**
     * Multiplier of the movement input of the player that has this power (the keys that move the player). 0.3 is what
     * sneaking does. Called on the client, every tick. Return 1 for no change
     */
    default float getInputMultiplier(CreaturePowerContext context) {
        return 1.0F;
    }

    /**
     * False to stop the player from moving faster while using the Witch's Hand (W:R lets the speed ability run while
     * the hand is used, for example). Called on the client every tick
     */
    default boolean allowSpeedUp() {
        return true;
    }

}
