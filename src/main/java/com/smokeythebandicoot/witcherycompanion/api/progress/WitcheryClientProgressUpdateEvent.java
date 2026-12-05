package com.smokeythebandicoot.witcherycompanion.api.progress;

import net.minecraftforge.fml.common.eventhandler.Event;

/**
 * Fired on the Forge event bus, client-side, when the progress that the local client knows about has changed (for
 * example after it is synced from the server). Used by documentation mods to refresh what depends on progress
 */
public class WitcheryClientProgressUpdateEvent extends Event {

}
