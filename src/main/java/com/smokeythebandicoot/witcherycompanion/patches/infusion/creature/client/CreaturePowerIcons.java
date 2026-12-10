package com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.client;

import com.smokeythebandicoot.witcherycompanion.WitcheryCompanion;
import com.smokeythebandicoot.witcherycompanion.api.CreaturePowerApi;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nullable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Chooses the icon that the bar of the creature power charges shows. W:R looks for
 * textures/creature_powers/(entity).png in the namespace of the creature: the creatures of other mods have no such
 * texture, unless a resource pack adds it. Without a texture, this uses a fallback icon.
 */
@SideOnly(Side.CLIENT)
public final class CreaturePowerIcons {

    /** The icon for creatures that have no icon. Provided by the resources of Witchery: Companion */
    public static final ResourceLocation FALLBACK = new ResourceLocation(WitcheryCompanion.MODID, "textures/creature_powers/_fallback.png");

    /** Which textures exist. Rebuilt when the resources are reloaded (a resource pack can add them) */
    private static final Map<ResourceLocation, Boolean> EXISTS = new HashMap<>();
    private static boolean listening = false;

    private CreaturePowerIcons() { }

    /**
     * @param icon the texture that W:R chose for the creature
     * @return the texture to draw: the icon that the API gives to the creature (the one of the creature whose power it got, or
     *         the one of the custom power), if there is one; otherwise the one of W:R if it exists; otherwise the fallback
     */
    @Nullable
    public static ResourceLocation resolve(@Nullable ResourceLocation icon) {
        if (!CreaturePowerApi.isEnabled()) return icon;
        ResourceLocation chosen = CreaturePowerApi.getIconOverride(icon);
        if (chosen == null) return null;
        return exists(chosen) ? chosen : FALLBACK;
    }

    private static boolean exists(ResourceLocation texture) {
        listenToReloads();
        Boolean known = EXISTS.get(texture);
        if (known != null) return known;

        boolean found;
        try (IResource ignored = Minecraft.getMinecraft().getResourceManager().getResource(texture)) {
            found = true;
        } catch (IOException e) {
            found = false;
        }
        EXISTS.put(texture, found);
        return found;
    }

    private static void listenToReloads() {
        if (listening) return;
        listening = true;
        ((IReloadableResourceManager) Minecraft.getMinecraft().getResourceManager()).registerReloadListener(
                resourceManager -> EXISTS.clear());
    }

}
