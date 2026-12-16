package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature;

import com.smokeythebandicoot.witcherycompanion.api.CreaturePowerApi;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers.Intangibility;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.msrandom.witchery.extensions.PlayerExtendedData;
import net.msrandom.witchery.infusion.Infusion;
import net.msrandom.witchery.infusion.creature.CreatureAbility;
import net.msrandom.witchery.infusion.creature.CreaturePower;
import net.msrandom.witchery.infusion.creature.CreaturePowerData;
import net.msrandom.witchery.util.WitcheryUtils;

/**
 * W:R ticks the passive creature abilities only on the client of the player (ClientEvents.onClientTick), which can only
 * move the player. This gives the abilities of the custom powers a tick on the server too, where they can change the
 * world, with the same condition that W:R uses on the client: the player has a creature power.
 * <p>
 * It also drops the creature power of a player when the creature does not give any anymore (see the "Fix Removed Power" option)
 */
public class CreaturePowerTickHandler {

    public static final CreaturePowerTickHandler INSTANCE = new CreaturePowerTickHandler();

    private CreaturePowerTickHandler() { }

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        // Same phase that W:R uses for the client tick of the abilities
        if (event.phase != TickEvent.Phase.START || event.side != Side.SERVER) return;

        EntityPlayer player = event.player;
        if (player == null || player instanceof FakePlayer) return;

        // Not tied to the power: the player must be put back even if it lost the power while intangible
        Intangibility.tick(player);

        PlayerExtendedData extension = WitcheryUtils.getExtension(player);
        CreaturePowerData data = extension.creaturePower;
        if (data == null) return;

        CreaturePower power = data.getPower();
        if (power == null) {
            // The creature does not give a power anymore (removed or replaced with the API): the player never had it
            if (ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.creaturePowers_fixRemovedPower) {
                extension.creaturePower = null;
                Infusion.syncPlayer(player.world, player);
            }
            return;
        }

        if (ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.creaturePowers_tweakUndeadBurnInSun) {
            UndeadSunlight.tick(player, data);
        }

        if (!CreaturePowerApi.isEnabled()) return;
        for (CreatureAbility ability : power.getAbilities()) {
            if (ability instanceof ScriptedCreatureAbility) {
                ((ScriptedCreatureAbility) ability).onServerTick(player.world, player);
            }
        }
    }

}
