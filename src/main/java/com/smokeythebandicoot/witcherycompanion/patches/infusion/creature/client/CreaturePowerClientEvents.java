package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.client;

import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.CreaturePowerDispatcher;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MovementInput;
import net.minecraftforge.client.event.InputUpdateEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/** Client events of the custom creature powers */
@SideOnly(Side.CLIENT)
public class CreaturePowerClientEvents {

    public static final CreaturePowerClientEvents INSTANCE = new CreaturePowerClientEvents();

    private CreaturePowerClientEvents() { }

    /** Lets the powers slow down (or speed up) the keys that move the player, as sneaking does */
    @SubscribeEvent
    public void onInputUpdate(InputUpdateEvent event) {
        if (event.getEntityPlayer() != Minecraft.getMinecraft().player) return;
        float multiplier = CreaturePowerDispatcher.getInputMultiplier(event.getEntityPlayer());
        if (multiplier == 1.0F) return;
        MovementInput input = event.getMovementInput();
        input.moveForward *= multiplier;
        input.moveStrafe *= multiplier;
    }

}
