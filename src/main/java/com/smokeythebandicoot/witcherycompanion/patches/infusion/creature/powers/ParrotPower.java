package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerContext;
import com.smokeythebandicoot.witcherycompanion.api.creaturepower.CreaturePowerHandler;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig.PatchesConfiguration.InfusionTweaks.CreaturePowersTweaks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;

/** Parrot: activating the power makes a random sound: a Creeper fuse, a Spider or a Zombie */
public class ParrotPower implements CreaturePowerHandler {

    private static final SoundEvent[] SOUNDS = new SoundEvent[] {
            SoundEvents.ENTITY_CREEPER_PRIMED, SoundEvents.ENTITY_SPIDER_AMBIENT, SoundEvents.ENTITY_ZOMBIE_AMBIENT
    };

    @Override
    public void onActivate(CreaturePowerContext.Activation context) {
        EntityPlayer player = context.getPlayer();
        SoundEvent sound = SOUNDS[context.getWorld().rand.nextInt(SOUNDS.length)];
        context.getWorld().playSound(null, player.posX, player.posY, player.posZ, sound, SoundCategory.PLAYERS, 1.0F, 1.0F);
    }

}
