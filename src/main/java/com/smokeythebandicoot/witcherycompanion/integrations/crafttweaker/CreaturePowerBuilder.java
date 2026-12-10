package com.smokeythebandicoot.witcherycompanion.integrations.crafttweaker;

import com.smokeythebandicoot.witcherycompanion.WitcheryCompanion;
import com.smokeythebandicoot.witcherycompanion.api.CreaturePowerApi;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerDefinition;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.IAction;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenDoc;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.util.IEventHandler;
import net.minecraft.util.ResourceLocation;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;

import java.util.ArrayList;
import java.util.List;

/**
 * Builds a custom creature power. Everything the power does is a ZenScript function: they get a context with the
 * player, the world and the event, like the abilities of Witchery do.
 */
@ModOnly(value = "witchery")
@ZenClass("mods.smokeythebandicoot.witcherycompanion.CreaturePowerBuilder")
@ZenRegister
public class CreaturePowerBuilder {

    private CreaturePowerDefinition definition;
    private boolean registered = false;

    private IEventHandler<CreaturePowerActivation> onActivationCost;
    private IEventHandler<CreaturePowerActivation> onActivate;
    private IEventHandler<CreaturePowerActivation> onSneakActivate;
    private IEventHandler<CreaturePowerContext> onTick;
    private IEventHandler<CreaturePowerContext> onClientTick;
    private IEventHandler<CreaturePowerAttack> onAttack;
    private IEventHandler<CreaturePowerHurt> onHurt;
    private IEventHandler<CreaturePowerFall> onFall;
    private boolean allowSpeedUp = true;

    public CreaturePowerBuilder(String id) {
        try {
            this.definition = new CreaturePowerDefinition(CreaturePowerApi.parseId(id, WitcheryCompanion.MODID));
        } catch (IllegalArgumentException e) {
            CraftTweakerAPI.logError("CreaturePowers.create: " + e.getMessage());
        }
    }

    private boolean ok() {
        return definition != null && !registered;
    }

    // ------------------------------------------------------------------------------------------ Data

    @ZenMethod
    @ZenDoc(value = "Charges that a sacrifice gives, from 1 to 20. Default 10")
    public CreaturePowerBuilder setSacrificeCharges(int charges) {
        if (ok()) definition.setSacrificeCharges(charges);
        return this;
    }

    @ZenMethod
    @ZenDoc(value = "Texture of the icon that is shown in the charges bar while the player has this power, for example " +
            "\"mymod:textures/creature_powers/golden_touch.png\". The icons of Witchery are 8x8 pixels. Creatures of other mods " +
            "have no icon unless the power gives them one")
    public CreaturePowerBuilder setIcon(String texture) {
        if (!ok()) return this;
        try {
            definition.setIcon(CreaturePowerApi.parseId(texture, WitcheryCompanion.MODID));
        } catch (IllegalArgumentException e) {
            CraftTweakerAPI.logError("CreaturePowerBuilder.setIcon: " + e.getMessage());
        }
        return this;
    }

    @ZenMethod
    @ZenDoc(value = "The power also does everything that the power of that creature does, in Witchery's data (for example " +
            "\"minecraft:skeleton\" to also shoot arrows). Can be called several times. Those abilities come before the functions")
    public CreaturePowerBuilder includePower(String entityId) {
        if (!ok()) return this;
        try {
            definition.includePower(CreaturePowerApi.parseId(entityId, "minecraft"));
        } catch (IllegalArgumentException e) {
            CraftTweakerAPI.logError("CreaturePowerBuilder.includePower: " + e.getMessage());
        }
        return this;
    }

    @ZenMethod
    @ZenDoc(value = "The power also does the abilities of that creature's power that have one of the given types, and not the other " +
            "ones. The type is the \"type\" of the ability in Witchery's data, for example \"witchery:fly\" (the passive ability " +
            "of the Bat) or \"witchery:drown_prevention\". Use it to take only the passive ability of a power that has an active one too")
    public CreaturePowerBuilder includeAbilities(String entityId, String[] abilityTypes) {
        if (!ok()) return this;
        try {
            List<ResourceLocation> types = new ArrayList<>();
            for (String type : abilityTypes) types.add(CreaturePowerApi.parseId(type, "witchery"));
            definition.includeAbilities(CreaturePowerApi.parseId(entityId, "minecraft"), types);
        } catch (IllegalArgumentException e) {
            CraftTweakerAPI.logError("CreaturePowerBuilder.includeAbilities: " + e.getMessage());
        }
        return this;
    }

    // ------------------------------------------------------------------------------------------ Behaviour

    @ZenMethod
    @ZenDoc(value = "Function that sets the extra charges that activating the power costs (context.setExtraCost), on top of the " +
            "1 that Witchery always charges. The activation fails if the player has fewer. It runs on the server, before every " +
            "activation attempt: it must not change anything")
    public CreaturePowerBuilder onActivationCost(IEventHandler<CreaturePowerActivation> function) {
        this.onActivationCost = function;
        return this;
    }

    @ZenMethod
    @ZenDoc(value = "Function that runs when the player activates the power: holds right-click with the Witch's Hand and " +
            "releases it, with the Infernal infusion. It runs on the server, after the charges were checked and the infusion energy was spent")
    public CreaturePowerBuilder onActivate(IEventHandler<CreaturePowerActivation> function) {
        this.onActivate = function;
        return this;
    }

    @ZenMethod
    @ZenDoc(value = "Function that runs when the player releases the Witch's Hand while sneaking: a second activation for the " +
            "power. Witchery uses that action to send enslaved creatures to a block and never activates the power, so by default " +
            "the function takes the action and Witchery's one is skipped (call context.pass() to leave it to Witchery). " +
            "Nothing is charged: check and spend with the context, and set a cooldown with context.setCooldown. Server only")
    public CreaturePowerBuilder onSneakActivate(IEventHandler<CreaturePowerActivation> function) {
        this.onSneakActivate = function;
        return this;
    }

    @ZenMethod
    @ZenDoc(value = "Function that runs every tick on the server, for every player that has the power (passive powers that " +
            "change the world). Use context.ticks to run it less often")
    public CreaturePowerBuilder onTick(IEventHandler<CreaturePowerContext> function) {
        this.onTick = function;
        return this;
    }

    @ZenMethod
    @ZenDoc(value = "Function that runs every tick on the client of the player that has the power: the tick that Witchery gives " +
            "to its own passive abilities, which use it to change the movement of the player")
    public CreaturePowerBuilder onClientTick(IEventHandler<CreaturePowerContext> function) {
        this.onClientTick = function;
        return this;
    }

    @ZenMethod
    @ZenDoc(value = "Function that runs when the player that has the power is about to be hurt (server). It can change the " +
            "damage or cancel it")
    public CreaturePowerBuilder onHurt(IEventHandler<CreaturePowerHurt> function) {
        this.onHurt = function;
        return this;
    }

    @ZenMethod
    @ZenDoc(value = "Function that runs when the player that has the power hits a creature (server). It can change the damage " +
            "or cancel it. It does not run when the player hurts itself")
    public CreaturePowerBuilder onAttack(IEventHandler<CreaturePowerAttack> function) {
        this.onAttack = function;
        return this;
    }

    @ZenMethod
    @ZenDoc(value = "Function that runs when the player that has the power is falling (on both sides: check context.remote). It " +
            "can change the fall or cancel it")
    public CreaturePowerBuilder onFall(IEventHandler<CreaturePowerFall> function) {
        this.onFall = function;
        return this;
    }

    @ZenMethod
    @ZenDoc(value = "If false, the player does not move faster while using the Witch's Hand with this power. Default true")
    public CreaturePowerBuilder setAllowSpeedUp(boolean allow) {
        this.allowSpeedUp = allow;
        return this;
    }

    @ZenMethod
    @ZenDoc(value = "Validates the power and registers it. Errors are written in the CraftTweaker log. Then give it to " +
            "creatures with CreaturePowers.associate(creature, \"namespace:id\")")
    public void register() {
        if (definition == null) return;
        if (registered) {
            CraftTweakerAPI.logError("CreaturePowerBuilder.register was already called on the power " + definition.getId());
            return;
        }
        if (!CreaturePowersHandler.enabled()) return;
        registered = true;

        definition.setHandler(new ScriptHandler(onActivationCost, onActivate, onSneakActivate, onTick, onClientTick, onHurt, onAttack, onFall, allowSpeedUp));
        CraftTweakerAPI.apply(new AddPower(definition));
    }

    // ------------------------------------------------------------------------------------------ Helpers

    private static class AddPower implements IAction {
        private final CreaturePowerDefinition definition;

        AddPower(CreaturePowerDefinition definition) {
            this.definition = definition;
        }

        @Override
        public void apply() {
            List<String> problems = CreaturePowerApi.registerPower(definition);
            for (String problem : problems) {
                CraftTweakerAPI.logError("Creature power " + definition.getId() + " was not added: " + problem);
            }
        }

        @Override
        public String describe() {
            return "Adding creature power " + definition.getId();
        }
    }

    /** Bridges the Java handler of the API to the ZenScript functions. Not a mixin: lambdas are fine */
    private static class ScriptHandler implements CreaturePowerHandler {
        private final IEventHandler<CreaturePowerActivation> onActivationCost;
        private final IEventHandler<CreaturePowerActivation> onActivate;
        private final IEventHandler<CreaturePowerActivation> onSneakActivate;
        private final IEventHandler<CreaturePowerContext> onTick;
        private final IEventHandler<CreaturePowerContext> onClientTick;
        private final IEventHandler<CreaturePowerHurt> onHurt;
        private final IEventHandler<CreaturePowerAttack> onAttack;
        private final IEventHandler<CreaturePowerFall> onFall;
        private final boolean allowSpeedUp;

        ScriptHandler(IEventHandler<CreaturePowerActivation> onActivationCost, IEventHandler<CreaturePowerActivation> onActivate,
                      IEventHandler<CreaturePowerActivation> onSneakActivate, IEventHandler<CreaturePowerContext> onTick, IEventHandler<CreaturePowerContext> onClientTick,
                      IEventHandler<CreaturePowerHurt> onHurt, IEventHandler<CreaturePowerAttack> onAttack,
                      IEventHandler<CreaturePowerFall> onFall, boolean allowSpeedUp) {
            this.onActivationCost = onActivationCost;
            this.onActivate = onActivate;
            this.onSneakActivate = onSneakActivate;
            this.onTick = onTick;
            this.onClientTick = onClientTick;
            this.onHurt = onHurt;
            this.onAttack = onAttack;
            this.onFall = onFall;
            this.allowSpeedUp = allowSpeedUp;
        }

        @Override
        public int getActivationCost(com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext.Activation context) {
            if (onActivationCost != null) onActivationCost.handle(new CreaturePowerActivation(context));
            return context.getExtraCost();
        }

        @Override
        public void onActivate(com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext.Activation context) {
            if (onActivate != null) onActivate.handle(new CreaturePowerActivation(context));
        }

        @Override
        public boolean onSneakActivate(com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext.Activation context) {
            if (onSneakActivate == null) return false;
            onSneakActivate.handle(new CreaturePowerActivation(context));
            return context.isHandled();
        }

        @Override
        public void onServerTick(com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext context) {
            if (onTick != null) onTick.handle(new CreaturePowerContext(context));
        }

        @Override
        public void onClientTick(com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext context) {
            if (onClientTick != null) onClientTick.handle(new CreaturePowerContext(context));
        }

        @Override
        public void onHurt(com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext.Hurt context) {
            if (onHurt != null) onHurt.handle(new CreaturePowerHurt(context));
        }

        @Override
        public void onAttack(com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext.Attack context) {
            if (onAttack != null) onAttack.handle(new CreaturePowerAttack(context));
        }

        @Override
        public void onFall(com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext.Fall context) {
            if (onFall != null) onFall.handle(new CreaturePowerFall(context));
        }

        @Override
        public boolean allowSpeedUp() {
            return allowSpeedUp;
        }
    }

}
