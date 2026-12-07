package com.smokeythebandicoot.witcherycompanion.api.content;

import net.minecraftforge.fml.common.eventhandler.Event;

/**
 * Fired on the Forge event bus (MinecraftForge.EVENT_BUS) after a Witchery content registry has been reloaded or
 * updated. Documentation mods (like Patchouli Mania) listen to it to refresh whatever they derive from that
 * content. May be fired from the server thread (singleplayer) or the client thread: listeners must not assume which
 */
public class WitcheryContentReloadEvent extends Event {

    public enum EContentType {
        RITES,
        SYMBOL_EFFECTS,
        BREW_ACTIONS,
        CAULDRON_RECIPES,
        SPIRIT_EFFECTS,
        MUTATIONS
    }

    public final EContentType type;

    public WitcheryContentReloadEvent(EContentType type) {
        this.type = type;
    }

}
