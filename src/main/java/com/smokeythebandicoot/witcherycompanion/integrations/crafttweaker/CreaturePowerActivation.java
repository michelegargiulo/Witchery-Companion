package com.smokeythebandicoot.witcherycompanion.integrations.crafttweaker;

import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenDoc;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.world.IWorld;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.RayTraceResult;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;

import javax.annotation.Nullable;

@ModOnly(value = "witchery")
@ZenClass("mods.smokeythebandicoot.witcherycompanion.CreaturePowerActivation")
@ZenRegister
public class CreaturePowerActivation {

    private final com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext.Activation context;

    public CreaturePowerActivation(com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext.Activation context) {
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

    // ------------------------------------------------------------------------------------------ Activation

    @ZenGetter("useDuration")
    @ZenDoc(value = "Ticks that the player held the Witch's Hand before releasing it")
    public int getUseDuration() {
        return context.getUseDuration();
    }

    @ZenGetter("hasTarget")
    @ZenDoc(value = "True if the player was looking at a block or at a creature (within the range of the powers of Witchery)")
    public boolean hasTarget() {
        RayTraceResult hit = context.getHit();
        return hit != null && hit.typeOfHit != RayTraceResult.Type.MISS;
    }

    @ZenGetter("target")
    @ZenDoc(value = "What the player was looking at. Null if nothing (check hasTarget)")
    @Nullable
    public CreaturePowerTarget getTarget() {
        RayTraceResult hit = context.getHit();
        return hit == null || hit.typeOfHit == RayTraceResult.Type.MISS ? null : new CreaturePowerTarget(hit);
    }

    @ZenGetter("extraCost")
    @ZenDoc(value = "The extra cost set so far")
    public int getExtraCost() {
        return context.getExtraCost();
    }

    @ZenMethod
    @ZenDoc(value = "Makes the activation fail without spending anything: the player hears the failure sound. Only works in the " +
            "function of onActivationCost: use it to refuse an activation that cannot work (no target, not enough energy), " +
            "or the 1 charge and 1 energy that Witchery charges for any activation would be lost")
    public void deny() {
        context.deny();
    }

    @ZenMethod
    @ZenDoc(value = "Only in onSneakActivate: lets Witchery do what it does when the Witch's Hand is released while sneaking " +
            "(send the enslaved creatures to a block) instead of the function. By default the function takes the action")
    public void pass() {
        context.setHandled(false);
    }

    @ZenMethod
    @ZenDoc(value = "Sets the charges that the activation costs, on top of the 1 that Witchery always charges. Only used " +
            "in the function of onActivationCost. The activation fails if the player does not have that many charges. " +
            "Negative values count as 0")
    public void setExtraCost(int cost) {
        context.setExtraCost(cost);
    }

}
