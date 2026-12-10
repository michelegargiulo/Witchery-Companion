package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.powers;

import com.smokeythebandicoot.witcherycompanion.WitcheryCompanion;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/**
 * Hidden effect that marks a player that is intangible (the Vex power): it can go through blocks while it lasts. It is an
 * effect because Minecraft already sends the effects of a player to its client, which has to move it through blocks too.
 * It has no icon, no particles and does nothing by itself: PlayerMixin makes the player not collide while it is active.
 * It is always registered, even when the powers are off, so the registry is the same with any configuration.
 */
public class IntangibleEffect extends Potion {

    /** Set when the potions are registered */
    public static Potion INSTANCE = null;

    public IntangibleEffect() {
        super(false, 0x9EA7D6);
        setRegistryName(WitcheryCompanion.MODID, "intangible");
        setPotionName("effect." + WitcheryCompanion.MODID + ".intangible");
    }

    @Override
    public boolean hasStatusIcon() {
        return false;
    }

    @Override
    public boolean shouldRender(PotionEffect effect) {
        return false;
    }

    @Override
    public boolean shouldRenderInvText(PotionEffect effect) {
        return false;
    }

    @Override
    public boolean shouldRenderHUD(PotionEffect effect) {
        return false;
    }

    @Override
    public boolean isReady(int duration, int amplifier) {
        return false;
    }

    /** True if the entity is intangible. Cheap: used every tick of every player */
    public static boolean isIntangible(EntityLivingBase entity) {
        return INSTANCE != null && entity.isPotionActive(INSTANCE);
    }

    @Mod.EventBusSubscriber(modid = WitcheryCompanion.MODID)
    public static class Registration {
        @SubscribeEvent
        public static void registerPotions(RegistryEvent.Register<Potion> event) {
            INSTANCE = new IntangibleEffect();
            event.getRegistry().register(INSTANCE);
        }
    }

}
