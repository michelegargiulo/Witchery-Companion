package com.smokeythebandicoot.witcherycompanion.api.progress;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.msrandom.witchery.transformation.CreatureTraitType;

/**
 * Fired on the Forge event bus (server-side) when the level of a creature trait (vampire, werewolf...) of a player
 * is about to change, before the matching progress is unlocked or locked.
 * Use ProgressUtils.getCreatureTraitSecret(traitType, level) to get the secret id for each level.
 */
public class WitcheryCreatureTraitLevelEvent extends Event {

    public final EntityPlayer player;
    public final CreatureTraitType<?> traitType;
    public final int newLevel;

    public WitcheryCreatureTraitLevelEvent(EntityPlayer player, CreatureTraitType<?> traitType, int newLevel) {
        this.player = player;
        this.traitType = traitType;
        this.newLevel = newLevel;
    }

}
