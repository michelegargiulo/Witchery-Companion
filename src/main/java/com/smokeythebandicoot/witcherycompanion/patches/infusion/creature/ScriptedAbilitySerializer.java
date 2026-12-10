package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature;

import com.google.gson.JsonObject;
import com.smokeythebandicoot.witcherycompanion.WitcheryCompanion;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.msrandom.witchery.infusion.creature.CreatureAbility;

/**
 * Serializer of the "witcherycompanion:scripted" creature ability, which runs the handler of a custom power. Only the
 * id of the power travels in the data and in the network packet: the handler is found by id on the side that uses it,
 * so the client needs the same scripts as the server (which it needs anyway for any CraftTweaker content).
 * <p>
 * It also makes the ability usable from the W:R data: {"type": "witcherycompanion:scripted", "power": "mymod:name"}
 */
public class ScriptedAbilitySerializer implements CreatureAbility.AbilitySerializer<ScriptedCreatureAbility> {

    public static final ResourceLocation ID = new ResourceLocation(WitcheryCompanion.MODID, "scripted");
    public static final ScriptedAbilitySerializer INSTANCE = new ScriptedAbilitySerializer();

    private ScriptedAbilitySerializer() { }

    /** Adds the serializer to the registry of W:R. Idempotent. Must run before the creature powers are loaded or synced */
    public static void register() {
        if (!CreatureAbility.AbilitySerializer.REGISTRY.contains(ID)) {
            CreatureAbility.AbilitySerializer.REGISTRY.set(ID, INSTANCE);
        }
    }

    @Override
    public ScriptedCreatureAbility read(JsonObject json) {
        return new ScriptedCreatureAbility(this, new ResourceLocation(JsonUtils.getString(json, "power")));
    }

    @Override
    public ScriptedCreatureAbility read(PacketBuffer buffer) {
        return new ScriptedCreatureAbility(this, new ResourceLocation(buffer.readString(256)));
    }

    @Override
    public void write(PacketBuffer buffer, ScriptedCreatureAbility ability) {
        buffer.writeString(ability.getPowerId().toString());
    }

}
