package com.smokeythebandicoot.witcherycompanion.api.creaturepower;

import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.init.SoundEvents;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.msrandom.witchery.extensions.PlayerExtendedData;
import net.msrandom.witchery.infusion.Infusion;
import net.msrandom.witchery.infusion.creature.CreaturePowerData;
import net.msrandom.witchery.item.ItemWitchHand;
import net.msrandom.witchery.util.WitcheryUtils;

import javax.annotation.Nullable;

/**
 * What a handler of a custom creature power knows when it is called: the same inputs that W:R gives to the creature
 * abilities (world, player and the event), plus helpers to spend the two resources of the infernal infusion.
 * <ul>
 *     <li>Charges: the ones of the sacrificed creature (the little bar with the icon of the creature)</li>
 *     <li>Infusion energy: the energy of the infusion itself (the bar with the infusion symbol)</li>
 * </ul>
 */
public class CreaturePowerContext {

    private final World world;
    private final EntityPlayer player;
    private final ResourceLocation powerId;

    public CreaturePowerContext(World world, EntityPlayer player, ResourceLocation powerId) {
        this.world = world;
        this.player = player;
        this.powerId = powerId;
    }

    public World getWorld() {
        return world;
    }

    public EntityPlayer getPlayer() {
        return player;
    }

    /** Id of the custom power that is running */
    public ResourceLocation getPowerId() {
        return powerId;
    }

    public boolean isRemote() {
        return world.isRemote;
    }

    /** Id of the creature that was sacrificed to get the power (the last one, when several were sacrificed). Null if unknown */
    @Nullable
    public ResourceLocation getSacrificedEntityId() {
        CreaturePowerData data = data();
        return data == null ? null : EntityList.getKey(data.getEntityType());
    }

    /** Charges that the player has left. 0 if the player has no creature power (it can happen on the client, before the sync) */
    public int getCharges() {
        CreaturePowerData data = data();
        return data == null ? 0 : data.getCharges();
    }

    /**
     * Spends charges, like W:R does for the cost of its abilities: fails (false, nothing spent) if the player has fewer
     * than that, and players in creative mode do not lose them. Server only: on the client it does nothing and
     * returns false
     */
    public boolean consumeCharges(int amount) {
        if (amount <= 0) return true;
        if (world.isRemote) return false;
        PlayerExtendedData extension = WitcheryUtils.getExtension(player);
        CreaturePowerData data = extension.creaturePower;
        if (data == null || data.getCharges() < amount) return false;
        if (player.capabilities.isCreativeMode) return true;
        extension.creaturePower = new CreaturePowerData(data.getEntityType(), data.getCharges() - amount);
        Infusion.syncPlayer(world, player);
        return true;
    }

    /** True if the player has at least that many charges. Use it to check before spending, when several things must be paid together */
    public boolean hasCharges(int amount) {
        return getCharges() >= amount;
    }

    /** True if the player has at least that much infusion energy (players in creative mode always do) */
    public boolean hasInfusionEnergy(int amount) {
        return player.capabilities.isCreativeMode || Infusion.getCurrentEnergy(player) >= amount;
    }

    /**
     * Puts the Witch's Hand of the player on cooldown: it cannot be used (and so the powers cannot be activated) for that
     * many ticks. It is the cooldown that W:R uses for its own items. Server only. Does nothing if the player does not
     * hold a Witch's Hand
     */
    public void setCooldown(int ticks) {
        if (world.isRemote || ticks <= 0) return;
        ItemStack stack = player.getActiveItemStack();
        if (!(stack.getItem() instanceof ItemWitchHand)) stack = player.getHeldItem(EnumHand.MAIN_HAND);
        if (!(stack.getItem() instanceof ItemWitchHand)) stack = player.getHeldItem(EnumHand.OFF_HAND);
        if (stack.getItem() instanceof ItemWitchHand) Infusion.setCooldown(world, stack, ticks);
    }

    /** True while the player holds right-click with the Witch's Hand (the power is "charging", it activates when released) */
    public boolean isUsingWitchHand() {
        return player.isHandActive() && player.getActiveItemStack().getItem() instanceof ItemWitchHand;
    }

    /** Plays the sound that W:R plays when a power cannot be used. Server only */
    public void playFailSound() {
        if (world.isRemote) return;
        world.playSound(null, player.posX, player.posY, player.posZ, SoundEvents.BLOCK_NOTE_SNARE, SoundCategory.PLAYERS, 0.5F, 0.4F);
    }

    /** Energy of the infusion that the player has left */
    public int getInfusionEnergy() {
        return Infusion.getCurrentEnergy(player);
    }

    public int getMaxInfusionEnergy() {
        return Infusion.getMaxEnergy(player);
    }

    /**
     * Spends infusion energy, like the Fire Protection ability of W:R does: fails (false, nothing spent) if there is
     * not enough, and players in creative mode do not lose any. Unlike the activation of a W:R power, running out of
     * energy does NOT end the infusion. Server only: on the client it does nothing and returns false
     */
    public boolean consumeInfusionEnergy(int amount) {
        if (amount <= 0) return true;
        if (world.isRemote) return false;
        if (player.capabilities.isCreativeMode) return true;
        int current = Infusion.getCurrentEnergy(player);
        if (current < amount) return false;
        Infusion.setCurrentEnergy(player, current - amount);
        return true;
    }

    @Nullable
    private CreaturePowerData data() {
        return WitcheryUtils.getExtension(player).creaturePower;
    }

    // ------------------------------------------------------------------------------------------ Events

    /** The power is being activated (see CreaturePowerHandler.getActivationCost and onActivate) */
    public static class Activation extends CreaturePowerContext {
        private final int useDuration;
        @Nullable
        private final RayTraceResult hit;
        private int extraCost = 0;
        private boolean denied = false;
        private boolean handled = true;

        public Activation(World world, EntityPlayer player, ResourceLocation powerId, int useDuration, @Nullable RayTraceResult hit) {
            super(world, player, powerId);
            this.useDuration = useDuration;
            this.hit = hit;
        }

        /** Ticks that the player held the Witch's Hand before releasing it (what W:R passes as the use count) */
        public int getUseDuration() {
            return useDuration;
        }

        /** What the player is looking at (within the range that W:R uses for its powers). Null if nothing, or not computed */
        @Nullable
        public RayTraceResult getHit() {
            return hit;
        }

        public int getExtraCost() {
            return extraCost;
        }

        /** Extra charges that the activation costs. Only used when the handler is asked for the cost */
        public void setExtraCost(int extraCost) {
            this.extraCost = extraCost;
        }

        /**
         * Makes the activation fail without spending anything: the player hears the failure sound, like when the charges
         * are not enough. Only used when the handler is asked for the cost: use it to refuse an activation that cannot work
         * (no target, not enough infusion energy), or the 1 charge and 1 energy that W:R charges would be lost
         */
        public void deny() {
            this.denied = true;
        }

        public boolean isDenied() {
            return denied;
        }

        /** Only for onSneakActivate: false lets W:R do what it does when the Witch's Hand is released while sneaking */
        public void setHandled(boolean handled) {
            this.handled = handled;
        }

        public boolean isHandled() {
            return handled;
        }
    }

    /** The player is about to be hurt. Server only */
    public static class Hurt extends CreaturePowerContext {
        private final LivingHurtEvent event;

        public Hurt(World world, EntityPlayer player, ResourceLocation powerId, LivingHurtEvent event) {
            super(world, player, powerId);
            this.event = event;
        }

        /** The Forge event: change the damage, or cancel it */
        public LivingHurtEvent getEvent() {
            return event;
        }
    }

    /** A creature was hurt by the player. Server only */
    public static class Attack extends CreaturePowerContext {
        private final LivingHurtEvent event;

        public Attack(World world, EntityPlayer player, ResourceLocation powerId, LivingHurtEvent event) {
            super(world, player, powerId);
            this.event = event;
        }

        /** The Forge event: change the damage, or cancel it */
        public LivingHurtEvent getEvent() {
            return event;
        }

        /** The creature that was hit */
        public EntityLivingBase getTarget() {
            return event.getEntityLiving();
        }
    }

    /** An effect is about to be applied to the player. Server only */
    public static class PotionApplicable extends CreaturePowerContext {
        private final PotionEffect effect;
        private boolean denied = false;

        public PotionApplicable(World world, EntityPlayer player, ResourceLocation powerId, PotionEffect effect) {
            super(world, player, powerId);
            this.effect = effect;
        }

        public PotionEffect getEffect() {
            return effect;
        }

        /** The effect is not applied */
        public void deny() {
            this.denied = true;
        }

        public boolean isDenied() {
            return denied;
        }
    }

    /** An effect of the player is about to do its work (see CreaturePowerHandler.onPotionEffect). Server only */
    public static class PotionPulse extends CreaturePowerContext {
        private final Potion potion;
        private final int amplifier;
        private final double health;
        @Nullable
        private final Entity source;
        @Nullable
        private final Entity indirectSource;

        /**
         * @param health 1 for the instant effects of a drunk potion, less for splashes far from the center. Not used by the others
         * @param source the entity that applied the effect, if instant
         * @param indirectSource the entity that threw it, if instant
         */
        public PotionPulse(World world, EntityPlayer player, ResourceLocation powerId, Potion potion, int amplifier, double health,
                           @Nullable Entity source, @Nullable Entity indirectSource) {
            super(world, player, powerId);
            this.potion = potion;
            this.amplifier = amplifier;
            this.health = health;
            this.source = source;
            this.indirectSource = indirectSource;
        }

        public Potion getPotion() {
            return potion;
        }

        public int getAmplifier() {
            return amplifier;
        }

        /** Scale of an instant effect: 1 for a drunk potion */
        public double getHealth() {
            return health;
        }

        @Nullable
        public Entity getSource() {
            return source;
        }

        @Nullable
        public Entity getIndirectSource() {
            return indirectSource;
        }
    }

    /** The player is falling. Both sides */
    public static class Fall extends CreaturePowerContext {
        private final LivingFallEvent event;

        public Fall(World world, EntityPlayer player, ResourceLocation powerId, LivingFallEvent event) {
            super(world, player, powerId);
            this.event = event;
        }

        /** The Forge event: change the distance or the damage multiplier, or cancel it */
        public LivingFallEvent getEvent() {
            return event;
        }
    }

}
