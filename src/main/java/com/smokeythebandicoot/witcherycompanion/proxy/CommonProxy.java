package com.smokeythebandicoot.witcherycompanion.proxy;

import com.smokeythebandicoot.witcherycompanion.api.progress.CapabilityWitcheryProgress;
import com.smokeythebandicoot.witcherycompanion.commands.WitcheryBloodCommand;
import com.smokeythebandicoot.witcherycompanion.commands.WitcheryInfusionCommand;
import com.smokeythebandicoot.witcherycompanion.commands.WitcheryCovenCommand;
import com.smokeythebandicoot.witcherycompanion.commands.WitcheryProgressCommand;
import com.smokeythebandicoot.witcherycompanion.commands.WitcherySkillCommand;
import com.smokeythebandicoot.witcherycompanion.api.SpiritWorldTransferApi;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import com.smokeythebandicoot.witcherycompanion.integrations.baubles.spiritworld.BaublesExtraSlotsProvider;
import com.smokeythebandicoot.witcherycompanion.integrations.cosmeticarmor.spiritworld.CosmeticArmorExtraSlotsProvider;
import com.smokeythebandicoot.witcherycompanion.integrations.justenoughresources.JERIntegration;
import com.smokeythebandicoot.witcherycompanion.integrations.quark.BlockMandrakeCropIntegration;
import com.smokeythebandicoot.witcherycompanion.integrations.quark.RowanDoorIntegration;
import com.smokeythebandicoot.witcherycompanion.integrations.thaumcraft.ThaumcraftIntegration;
import com.smokeythebandicoot.witcherycompanion.integrations.theoneprobe.TOPPlugin;
import com.smokeythebandicoot.witcherycompanion.network.CompanionNetworkChannel;
import com.smokeythebandicoot.witcherycompanion.patches.block.AltarDyePatch;
import com.smokeythebandicoot.witcherycompanion.patches.block.BlockMandrakeCropPatch;
import com.smokeythebandicoot.witcherycompanion.patches.common.CommonEventsPatch;
import com.smokeythebandicoot.witcherycompanion.patches.entity.familiar.FamiliarPatches;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.CreaturePowerEventHandler;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.CreaturePowerTickHandler;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.ExtendedCreaturePowers;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.creature.ScriptedAbilitySerializer;
import com.smokeythebandicoot.witcherycompanion.patches.infusion.symbol.SymbolEffectPatch;
import com.smokeythebandicoot.witcherycompanion.patches.triggerdispersal.TileEntityCursedTrigger;
import com.smokeythebandicoot.witcherycompanion.utils.LootConditionKilledInSpiritWorld;
import com.smokeythebandicoot.witcherycompanion.utils.Mods;
import net.minecraft.world.storage.loot.conditions.LootConditionManager;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.event.*;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class CommonProxy {

    public void preInit(FMLPreInitializationEvent event) {

        registerTileEntities();

        registerCapabilities();

        registerNetworkHandlers();

        registerLootConditions();

        // Dyeable Altar cloth (the handler checks the config itself)
        MinecraftForge.EVENT_BUS.register(AltarDyePatch.class);


        if (ModConfig.PatchesConfiguration.InfusionTweaks.soulBrews_fixPersistency)
            MinecraftForge.EVENT_BUS.register(SymbolEffectPatch.INSTANCE);

        if (ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.creaturePowers_tweakEnableApi ||
                ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.creaturePowers_fixRemovedPower ||
                ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.creaturePowers_tweakUndeadBurnInSun)
            MinecraftForge.EVENT_BUS.register(CreaturePowerTickHandler.INSTANCE);

        if (ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.creaturePowers_tweakEnableApi)
            MinecraftForge.EVENT_BUS.register(CreaturePowerEventHandler.INSTANCE);

        if (ModConfig.PatchesConfiguration.RiteEffectsTweaks.PriorIncarnationTweaks.priorIncarnation_fixNbtNotRemoved)
            MinecraftForge.EVENT_BUS.register(CommonEventsPatch.INSTANCE);

        if (ModConfig.PatchesConfiguration.EntityTweaks.FamiliarsTweaks.cat_fixOwnerDisconnect ||
            ModConfig.PatchesConfiguration.EntityTweaks.FamiliarsTweaks.owl_fixOwnerDisconnect ||
            ModConfig.PatchesConfiguration.EntityTweaks.FamiliarsTweaks.toad_fixOwnerDisconnect)
            MinecraftForge.EVENT_BUS.register(FamiliarPatches.getInstance());

        if (ModConfig.IntegrationConfigurations.QuarkIntegration.fixMandrakesRightClickHarvest &&
                Loader.isModLoaded(Mods.QUARK))
            MinecraftForge.EVENT_BUS.register(BlockMandrakeCropIntegration.INSTANCE);

        if (ModConfig.IntegrationConfigurations.QuarkIntegration.fixRowanDoorsDoubleDoorOpening &&
                Loader.isModLoaded(Mods.QUARK))
            MinecraftForge.EVENT_BUS.register(RowanDoorIntegration.INSTANCE);

        if (ModConfig.IntegrationConfigurations.ThaumcraftIntegration.enableThaumcraftIntegration &&
                Loader.isModLoaded(Mods.THAUMCRAFT))
            MinecraftForge.EVENT_BUS.register(ThaumcraftIntegration.class);

        if (ModConfig.IntegrationConfigurations.TopIntegration.enableTopIntegration && Loader.isModLoaded(Mods.TOP))
            FMLInterModComms.sendFunctionMessage(Mods.TOP, "getTheOneProbe", TOPPlugin.class.getName());

        if (ModConfig.PatchesConfiguration.BlockTweaks.CropTweaks.mandrakeCrop_fixMandrakeSpawningTicKama &&
                Loader.isModLoaded(Mods.TINKERS_CONSTRUCT))
            MinecraftForge.EVENT_BUS.register(BlockMandrakeCropPatch.class);

    }

    public void init(FMLInitializationEvent event) {
        // Reload configs
        ModConfig.ConfigSyncHandler.reloadConfig();

        // Adds the ability type of the custom creature powers to the registry of W:R. After W:R filled it (its preInit)
        if (ModConfig.PatchesConfiguration.InfusionTweaks.InfernalInfusionTweaks.CreaturePowersTweaks.creaturePowers_tweakEnableApi) {
            ScriptedAbilitySerializer.register();

            // The extended powers that are enabled in the config. They are defaults: whatever a script says about a creature
            // wins over them, whichever runs first
            ExtendedCreaturePowers.register();
        }

        // Init compats
        if (Loader.isModLoaded(Mods.JER) &&
                ModConfig.IntegrationConfigurations.JerIntegration.enableJerIntegration) {
            JERIntegration.init();
        }

        // Extra inventory slots that follow the Spirit World transfer lists. Bring Me The Rings is covered by Baubles
        if (Loader.isModLoaded(Mods.BAUBLES)) {
            SpiritWorldTransferApi.registerExtraSlotsProvider(new BaublesExtraSlotsProvider());
        }
        if (Loader.isModLoaded(Mods.COSMETIC_ARMOR)) {
            SpiritWorldTransferApi.registerExtraSlotsProvider(new CosmeticArmorExtraSlotsProvider());
        }
    }

    public void load(FMLLoadCompleteEvent event) {

    }

    public void serverStarting(FMLServerStartingEvent event) {
        registerCommands(event);
    }


    protected void registerTileEntities() {
        GameRegistry.registerTileEntity(TileEntityCursedTrigger.class, TileEntityCursedTrigger.getRegistryName());
    }

    protected void registerCapabilities() {
        CapabilityWitcheryProgress.register();
    }

    protected void registerNetworkHandlers() {
        CompanionNetworkChannel.registerMessages();
    }

    protected void registerCommands(FMLServerStartingEvent event) {
        event.registerServerCommand(new WitcheryProgressCommand());
        event.registerServerCommand(new WitcheryBloodCommand());
        event.registerServerCommand(new WitcheryCovenCommand());
        event.registerServerCommand(new WitcherySkillCommand());
        event.registerServerCommand(new WitcheryInfusionCommand());
    }

    protected void registerLootConditions() {
        LootConditionManager.registerCondition(new LootConditionKilledInSpiritWorld.Serializer());
    }

}
