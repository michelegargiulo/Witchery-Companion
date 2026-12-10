package com.smokeythebandicoot.witcherycompanion.integrations.crafttweaker;

import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenDoc;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.world.IWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;

import javax.annotation.Nullable;

@ModOnly(value = "witchery")
@ZenClass("mods.smokeythebandicoot.witcherycompanion.CreaturePowerHurt")
@ZenRegister
public class CreaturePowerHurt {

    private final com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext.Hurt context;

    public CreaturePowerHurt(com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext.Hurt context) {
        this.context = context;
    }

    // ------------------------------------------------------------------------------------------ Common

    @ZenGetter("player")
    @ZenDoc(value = "The player that has the power")
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(context.getPlayer());
    }

    @ZenGetter("world")
    @ZenDoc(value = "The world of the player")
    public IWorld getWorld() {
        return CraftTweakerMC.getIWorld(context.getWorld());
    }

    @ZenGetter("remote")
    @ZenDoc(value = "True if the function runs on the client (the world is a client world), false on the server. " +
            "Anything that changes the world must run on the server")
    public boolean isRemote() {
        return context.isRemote();
    }

    @ZenGetter("powerId")
    @ZenDoc(value = "Id of the custom power that is running")
    public String getPowerId() {
        return context.getPowerId().toString();
    }

    @ZenGetter("sacrificedEntityId")
    @ZenDoc(value = "Id of the creature that was sacrificed to get the power (the last one, if several were sacrificed), " +
            "for example \"minecraft:skeleton\". Null if unknown")
    @Nullable
    public String getSacrificedEntityId() {
        ResourceLocation id = context.getSacrificedEntityId();
        return id == null ? null : id.toString();
    }

    @ZenGetter("ticks")
    @ZenDoc(value = "Ticks that the player has existed in the world: use it with % to do something every few ticks")
    public int getTicks() {
        return context.getPlayer().ticksExisted;
    }

    @ZenGetter("charges")
    @ZenDoc(value = "Charges of the creature power that the player has left (the little bar with the icon of the creature)")
    public int getCharges() {
        return context.getCharges();
    }

    @ZenMethod
    @ZenDoc(value = "Spends charges. Returns false and spends nothing if the player has fewer. Players in creative mode " +
            "do not lose charges. Server only (it does nothing on the client)")
    public boolean consumeCharges(int amount) {
        return context.consumeCharges(amount);
    }

    @ZenMethod
    @ZenDoc(value = "True if the player has at least that many charges. Use it to check before spending, when several things must be paid together")
    public boolean hasCharges(int amount) {
        return context.hasCharges(amount);
    }

    @ZenMethod
    @ZenDoc(value = "True if the player has at least that much infusion energy (players in creative mode always do)")
    public boolean hasInfusionEnergy(int amount) {
        return context.hasInfusionEnergy(amount);
    }

    @ZenMethod
    @ZenDoc(value = "Puts the Witch's Hand of the player on cooldown: it cannot be used for that many ticks. Server only")
    public void setCooldown(int ticks) {
        context.setCooldown(ticks);
    }

    @ZenMethod
    @ZenDoc(value = "Plays the sound that Witchery plays when a power cannot be used. Server only")
    public void playFailSound() {
        context.playFailSound();
    }

    @ZenGetter("infusionEnergy")
    @ZenDoc(value = "Energy of the infusion that the player has left (the bar with the symbol of the infusion)")
    public int getInfusionEnergy() {
        return context.getInfusionEnergy();
    }

    @ZenGetter("maxInfusionEnergy")
    @ZenDoc(value = "Maximum energy of the infusion of the player")
    public int getMaxInfusionEnergy() {
        return context.getMaxInfusionEnergy();
    }

    @ZenMethod
    @ZenDoc(value = "Spends infusion energy. Returns false and spends nothing if there is not enough. Players in creative " +
            "mode do not lose any. Running out of energy does not end the infusion. Server only (it does nothing on the client)")
    public boolean consumeInfusionEnergy(int amount) {
        return context.consumeInfusionEnergy(amount);
    }

    // ------------------------------------------------------------------------------------------ Hurt

    @ZenGetter("amount")
    @ZenDoc(value = "Damage that the player is about to take, after armor and effects")
    public float getAmount() {
        return context.getEvent().getAmount();
    }

    @ZenMethod
    @ZenDoc(value = "Changes the damage that the player takes. 0 or less means no damage")
    public void setAmount(float amount) {
        context.getEvent().setAmount(amount);
    }

    @ZenMethod
    @ZenDoc(value = "Cancels the damage: the player takes none")
    public void cancel() {
        context.getEvent().setCanceled(true);
    }

    @ZenGetter("canceled")
    @ZenDoc(value = "True if the damage was already canceled")
    public boolean isCanceled() {
        return context.getEvent().isCanceled();
    }

    @ZenGetter("damageType")
    @ZenDoc(value = "Type of the damage, for example \"fall\", \"lava\", \"mob\", \"player\", \"arrow\", \"magic\"")
    public String getDamageType() {
        return context.getEvent().getSource().getDamageType();
    }

    @ZenGetter("fire")
    @ZenDoc(value = "True if the damage is fire damage")
    public boolean isFire() {
        return context.getEvent().getSource().isFireDamage();
    }

    @ZenGetter("magic")
    @ZenDoc(value = "True if the damage is magic damage")
    public boolean isMagic() {
        return context.getEvent().getSource().isMagicDamage();
    }

    @ZenGetter("explosion")
    @ZenDoc(value = "True if the damage is an explosion")
    public boolean isExplosion() {
        return context.getEvent().getSource().isExplosion();
    }

    @ZenGetter("projectile")
    @ZenDoc(value = "True if the damage was caused by a projectile")
    public boolean isProjectile() {
        return context.getEvent().getSource().isProjectile();
    }

    @ZenGetter("unblockable")
    @ZenDoc(value = "True if the damage ignores armor")
    public boolean isUnblockable() {
        return context.getEvent().getSource().isUnblockable();
    }

    @ZenGetter("attacker")
    @ZenDoc(value = "The creature that is responsible for the damage (the owner of an arrow, for example). Null if none")
    @Nullable
    public IEntity getAttacker() {
        Entity attacker = context.getEvent().getSource().getTrueSource();
        return attacker == null ? null : CraftTweakerMC.getIEntity(attacker);
    }

    @ZenGetter("directAttacker")
    @ZenDoc(value = "The entity that dealt the damage directly (the arrow, for example). Null if none")
    @Nullable
    public IEntity getDirectAttacker() {
        Entity attacker = context.getEvent().getSource().getImmediateSource();
        return attacker == null ? null : CraftTweakerMC.getIEntity(attacker);
    }

}
