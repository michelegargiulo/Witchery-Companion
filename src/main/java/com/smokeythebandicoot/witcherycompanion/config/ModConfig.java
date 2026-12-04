package com.smokeythebandicoot.witcherycompanion.config;

import com.smokeythebandicoot.witcherycompanion.WitcheryCompanion;
import com.smokeythebandicoot.witcherycompanion.integrations.patchouli.PatchouliApiIntegration;
import com.smokeythebandicoot.witcherycompanion.utils.Mods;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.HashMap;

@Config(modid = WitcheryCompanion.MODID, name = "witchery_patches")
@Mod.EventBusSubscriber(modid = WitcheryCompanion.MODID)
public class ModConfig {

    @Config.Comment("Patches configuration.\n" +
            "Bugfixes fix bugs and crashes, and are enabled by default.\n" +
            "Tweaks alter the behaviour of Witchery, and are disabled by default")
    @Config.Name("Patches Configuration")
    public static PatchesConfiguration mixins;

    @Config.Name("Integration Configuration")
    public static IntegrationConfigurations integrations;


    public static class PatchesConfiguration {

        @Config.Comment("Configuration for common bugs")
        @Config.Name("Common Tweaks")
        public static CommonTweaks common;

        @Config.Comment("Configuration for patches related to brews and brew effects")
        @Config.Name("Brews Tweaks")
        public static BrewsTweaks brews;

        @Config.Comment("Configuration for patches related to infusions")
        @Config.Name("Infusion Tweaks")
        public static InfusionTweaks infusions;

        @Config.Comment("Configuration for patches related to Blocks")
        @Config.Name("Block Tweaks")
        public static BlockTweaks blocks;

        @Config.Comment("Configuration for patches related to Items")
        @Config.Name("Item Tweaks")
        public static ItemTweaks items;

        @Config.Comment("Configuration for patches related to Rites")
        @Config.Name("Rites Tweaks")
        public static RitesTweaks rites;

        @Config.Comment("Configuration for patches related to Potions")
        @Config.Name("Potion Tweaks")
        public static PotionTweaks potions;

        @Config.Comment("Configuration for patches related to Books")
        @Config.Name("Book Tweaks")
        public static BookTweaks books;

        @Config.Comment("Configuration for patches related to Entities")
        @Config.Name("Entity Tweaks")
        public static EntityTweaks entities;

        @Config.Comment("Configuration for patches related to Loot")
        @Config.Name("Loot Tweaks")
        public static LootTweaks loot;

        @Config.Comment("Configuration for patches related to Dimensions")
        @Config.Name("Dimension Tweaks")
        public static DimensionTweaks dimensions;

        @Config.Comment("Configuration for patches related to Transformations")
        @Config.Name("Transformation Tweaks")
        public static TransformationTweaks transformations;

        @Config.Comment("Configuration for patches related to World Generation")
        @Config.Name("Worldgen Tweaks")
        public static WorldGenTweaks worldgen;


        public static class BrewsTweaks {

            @Config.Comment("Configuration for patches related to Triggered Dispersal")
            @Config.Name("Triggered Dispersal Tweaks")
            public static TriggeredDispersalTweaks triggeredDispersal;

            @Config.Comment("Factor of the range at which a Brew Ritual can be cast from the circle. With a coven of N witches (less " +
                    "than 6) the maximum distance is 2 * ((N + 1) * factor)^2 blocks, in the same dimension. Default: 4, as in " +
                    "Witchery. Lower values mean that more witches are needed to reach the same range. A coven of 6 or more witches " +
                    "has no distance limit (and no dimension limit, with a Leonard's potion), whatever this value")
            @Config.Name("Brew Ritual - Tweak Range Factor Per Witch")
            @Config.RangeInt(min = 1, max = 1000)
            public static int brewRitual_tweakRangeFactorPerWitch = 4;

            @Config.Comment("Needs to be enabled for some Brew Patches to work. Enabled for extended flexibility on when certain" +
                    "brews should be applied")
            @Config.Name("Common - Extend Flexibility")
            public static boolean common_tweakBrewApplications = true;

            @Config.Comment("Disables Strength Ceiling. Fixes some 'non-bugs' related to Potion Brews not scaling their " +
                    "effects despite their power increasing (Harm I deals same damage as Harm III)")
            @Config.Name("Common - Disable Strength Ceiling")
            public static boolean common_tweakDisableStrengthCeiling = true;

            @Config.Comment("By default, Witchery puts a hard cap to the total amount of power (number and strength of effects) that can " +
                    "be put into a brew. After such amount, a Nether Star (by default) is required to disable this ceiling. Witchery Default Ceiling is 7. " +
                    "Can be set to Integer.MAX_VALUE (" + Integer.MAX_VALUE + ") to disable Power Ceiling altogether")
            @Config.Name("Common - Tweak Custom Power Ceiling")
            @Config.RangeInt(min = 1)
            public static int common_tweakCustomPowerCeiling = 7;

            @Config.Comment("If true, completes implementation of the throwing skill, that is used to throw splash brews further. To improve " +
                    "this skill, launch more splash brews. Max distance is controlled by the Tweak Throwing Skill Max Power config")
            @Config.Name("Common - Fix Throwing Skill")
            public static boolean common_fixThrowingSkill = true;

            @Config.Comment("Controls how powerful the throws of a lvl100 throwing skill compared to a lvl1. Defaults to 2.0. " +
                    "Higher values may result in weird behavior, so it's capped at 3.0")
            @Config.RangeDouble(min = 1.0f, max = 3.0f)
            @Config.Name("Common - Tweak Throwing Skill Max Power")
            public static float common_tweakThrowingSkillMaxPower = 2.0f;

            @Config.Comment("If true, fixes Cauldron rituals with Liquid Dispersal not having any effect. Also" +
                    " should improve performance and memory usage by 0.00000001%")
            @Config.Name("Liquid Dispersal - Fix Cauldron Ritual No Effect")
            public static boolean common_fixCauldronRitualLiquidDispersalNoEffect = true;

            @Config.Comment("If true, fixes the brew from breaking blocks even if the 'ignore blocks' modifier has been added")
            @Config.Name("Brew of Blast - Fix Terrain Damage")
            public static boolean blast_fixExplosionBreakingBlocks = true;

            @Config.Comment("Fixes brew of erosion crash while attempting to generate a random int with a negative bound")
            @Config.Name("Brew of Erosion - Fix Random Integer Bound Crash")
            public static boolean erosion_fixRandomIntegerCrash = true;

            @Config.Comment("If true, it adds more blocks to the unbreakable blocks list (Torment floor and portal, Mirror walls, etc.)")
            @Config.Name("Brew of Erosion - Fix Breaking Unbreakable Blocks")
            public static boolean erosion_fixUnbreakables = true;

            @Config.Comment("If true, gives CraftTweaker integration total control about which blocks can be mined or destroyed, " +
                    "enabling a much more in-depth customizability. If set to True, but no script changes it, behaviour is default Witchery")
            @Config.Name("Brew of Erosion - Tweak Effect With Crafttweaker")
            public static boolean erosion_tweakEnableCrafttweaker = true;

            @Config.Comment("If true, gives CraftTweaker integration total control about which blocks are considered flowers and " +
                    "can be spawned by the brew. Crafttweaker also gives control about which biomes can spawn which flowers.")
            @Config.Name("Brew of Flowers - Tweak Effect With Crafttweaker")
            public static boolean flowers_tweakEnableCrafttweakerCompat = true;

            @Config.Comment("Fixes crash if players accidentally drink the potion instead of throwing it")
            @Config.Name("Brew of Frogs Tongue - Fix Pull Null Entity Crash")
            public static boolean frogsTongue_fixPullNullEntity = true;

            @Config.Comment("Fixes entities suffocating while traversing blocks removed by Tidal Hold brew")
            @Config.Name("Brew of Tidal Hold - Fix Entity Suffocation")
            public static boolean tidalHold_fixEntitySuffocation = true;

            @Config.Comment("Fixes some dispersal methods of the brew of raising causing a crash")
            @Config.Name("Brew of Raising - Fix Null Player Name Crash")
            public static boolean raising_fixNullPlayerName = true;

            public static class TriggeredDispersalTweaks {

                @Config.Comment("If true, Companion will replace the entire logic and inner workings of the Triggered " +
                        "Dispersal. This will make this dispersal work in the first place and improves several aspects")
                @Config.Name("Common - Enable Trigger Dispersal Rework")
                public static boolean enable_dispersalRework = true;

                @Config.Comment("If true, Doors will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Door")
                public static boolean enable_door = true;

                @Config.Comment("If true, Trap Doors will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Trap Door")
                public static boolean enable_trapdoor = true;

                @Config.Comment("If true, Levers will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Lever")
                public static boolean enable_lever = true;

                @Config.Comment("If true, Buttons will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Button")
                public static boolean enable_button = true;

                @Config.Comment("If true, Pressure Plates will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Pressure Plate")
                public static boolean enable_pressurePlate = true;

                @Config.Comment("If true, Fence Gates will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Fence Gate")
                public static boolean enable_fenceGate = true;

                @Config.Comment("If true, Tripwires will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Tripwire")
                public static boolean enable_tripwireHook = true;

                @Config.Comment("If true, Chests will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Chest")
                public static boolean enable_chest = true;

                @Config.Comment("If true, Ender Chests will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Ender Chest")
                public static boolean enable_enderChest = true;

                @Config.Comment("If true, Crafting Tables will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Crafting Table")
                public static boolean enable_craftingTable = true;

                @Config.Comment("If true, Beds will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Bed")
                public static boolean enable_beds = true;

                @Config.Comment("If true, Grasspers will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Grassper")
                public static boolean enable_grasspers = true;

            }
        }

        public static class InfusionTweaks {

            @Config.Comment("Fixes weird behaviour when Alohomora is used on Rowan Doors")
            @Config.Name("Alohomora Symbol Effect - Fix Effect On Rowan Doors")
            @Config.RequiresMcRestart
            public static boolean alohomora_fixOnRowanDoors = true;

            @Config.Comment("If true, players in creative can kill everything with Avada Kedavra")
            @Config.Name("Avada Kadavra Symbol Effect - Tweak Creative Instakill")
            @Config.RequiresMcRestart
            public static boolean avadaKedavra_tweakAlwaysInstakillWhenInCreative = true;

            @Config.Comment("Sets the behavior for when an Avada Kedavra hits Players. Set to -1 to insta-kill, 0 to do " +
                    "nothing, or specify an amount of damage. Default -1")
            @Config.Name("Avada Kadavra Symbol Effect - Player Damage")
            @Config.RequiresMcRestart
            public static float avadaKedavra_tweakPlayerDamage = -1.0f;

            @Config.Comment("Sets the behavior for when an Avada Kedavra hits Golems. Set to -1 to insta-kill, 0 to do " +
                    "nothing, or specify an amount of damage. Default 200")
            @Config.Name("Avada Kadavra Symbol Effect - Golem Damage")
            @Config.RequiresMcRestart
            public static float avadaKedavra_tweakGolemDamage = 200.0f;

            @Config.Comment("Sets the behavior for when an Avada Kedavra hits Witches. Set to -1 to insta-kill, 0 to do " +
                    "nothing, or specify an amount of damage. Default -1")
            @Config.Name("Avada Kadavra Symbol Effect - Witch Damage")
            @Config.RequiresMcRestart
            public static float avadaKedavra_tweakWitchDamage = 200.0f;

            @Config.Comment("Sets the behavior for when an Avada Kedavra hits Demons. Set to -1 to insta-kill, 0 to do " +
                    "nothing, or specify an amount of damage")
            @Config.Name("Avada Kadavra Symbol Effect - Demon Damage")
            @Config.RequiresMcRestart
            public static float avadaKedavra_tweakDemonDamage = 25.0f;

            @Config.Comment("Sets the behavior for when an Avada Kedavra hits Bosses. Set to -1 to insta-kill, 0 to do " +
                    "nothing, or specify an amount of damage")
            @Config.Name("Avada Kadavra Symbol Effect - Boss Damage")
            @Config.RequiresMcRestart
            public static float avadaKedavra_tweakBossDamage = 25.0f;

            @Config.Comment("Sets the behavior for when an Avada Kedavra hits anything else from the above. Set to -1 " +
                    "to insta-kill, 0 to do nothing, or specify an amount of damage")
            @Config.Name("Avada Kadavra Symbol Effect - Standard Damage")
            @Config.RequiresMcRestart
            public static float avadaKedavra_tweakNormalDamage = 200.0f;

            @Config.Comment("Fixes doors having different hinge position and facing on transformation")
            @Config.Name("Colloportus Symbol Effect - Fix Preserve Door Properties")
            @Config.RequiresMcRestart
            public static boolean colloportus_fixPreserveDoorProperties = true;

            @Config.Comment("Fix Soul Infusions progress reset when player dies")
            @Config.Name("Soul Brews - Fix Persistency After Death")
            @Config.RequiresMcRestart
            public static boolean soulBrews_fixPersistency = true;

            @Config.Comment("If true, enables CraftTweaker compat for Earth Infusion")
            @Config.Name("Overworld Infusion - Tweak Enable Crafttweaker Compat")
            @Config.RequiresMcRestart
            public static boolean overworldInfusion_tweakEnableCrafttweakerCompat = true;

            @Config.Comment("If true, adds more items that are considered 'metallic' and thus can be stolen from other entities/players " +
                    "using Earth Infusion powers. CraftTweaker compat can remove the added items. Complete list in the Wiki")
            @Config.Name("Overworld Infusion - Tweak Attract Extra Items")
            @Config.RequiresMcRestart
            public static boolean overworldInfusion_tweakAttractExtraItems = true;

            @Config.Comment("If true, adds more blocks that are considered 'rocky' and thus can be thrown as rocks")
            @Config.Name("Overworld Infusion - Tweak Throw Extra Blocks")
            @Config.RequiresMcRestart
            public static boolean overworldInfusion_tweakThrowExtraBlocks = true;

            @Config.Comment("If true, the Overworld Infusion can knockback Metal entities (by default only Iron Golems) " +
                    "even if they are not working any metal armor. More entities can be added using CraftTweaker.")
            @Config.Name("Overworld Infusion - Tweak Knockback Metal Entities")
            public static boolean overworldInfusion_tweakKnockbackMetalEntities = true;

            @Config.Comment("Add here any Ore Dictionary prefixes that might be useful in Ore Transformation. " +
                    "Witchery only uses 'ingot', which means it transforms oreAbc into ingotAbc. Add more to another fallbacks " +
                    "so that if ingotAbc does not exist, something else can be returned, like dustAbc. " +
                    "NOTE: Requires 'Earth Infusion - Tweak Enable Crafttweaker Compat' to be enabled. " +
                    "NOTE: Blocks transformed by fallback transformation will always be replaced by Stone")
            @Config.Name("Overworld Infusion - Tweak Ore To Ingot Fallbacks")
            @Config.RequiresMcRestart
            public static String[] overworldInfusion_tweakOreToIngotFallbacks = new String[] { "ingot" };

            @Config.Comment("Sets the amount of ticks between Sentinel effect activations")
            @Config.Name("Sentinel Effect - Tweak Cooldown")
            public static int infusedSpiritSentinel_tweakCooldown = 600;

            @Config.Comment("Sets the amount of ticks between Twister effect activations")
            @Config.Name("Twister Effect - Tweak Cooldown")
            public static int infusedSpiritTwister_tweakCooldown = 10;

            @Config.Comment("Sets the amount of ticks between Twister effect activations")
            @Config.Name("Infusion Energy Bar - Offset X")
            public static float infusion_tweakEnergyBarOffsetX = 0;

            @Config.Comment("Sets the amount of ticks between Twister effect activations")
            @Config.Name("Infusion Energy Bar - Offset Y")
            public static float infusion_tweakEnergyBarOffsetY = 0;

            @Config.Comment("Sets the amount of ticks between Twister effect activations")
            @Config.Name("Infusion Creature Energy Bar - Offset X")
            public static float infusion_tweakCreatureBarOffsetX = 0;

            @Config.Comment("Sets the amount of ticks between Twister effect activations")
            @Config.Name("Infusion Creature Energy Bar - Offset Y")
            public static float infusion_tweakCreatureBarOffsetY = 0;

        }

        public static class CommonTweaks {

            @Config.Comment("Custom Recipes in Mods' data folder is fundamentally broken in W:R. If true, this fixes " +
                    "resource loading and allows Mod Authors to define custom .jsons and override custom ones in " +
                    "resources/data/<modid>/brewing|mutations|... folders, creating custom recipes. This does not " +
                    "touch data folders inside of the World save folder")
            @Config.Name("Custom Recipes - Fix Resource Loading")
            public static boolean customRecipes_fixResourceLoading = true;

            @Config.Comment("Fix crash when trying to pull a null entity. Overshadows Frogs Tongue brew fix")
            @Config.Name("Entity Utils - Fix Null Pointer On Pull Entity")
            public static boolean entityUtils_fixNullPointer = true;

            @Config.Comment("Fix crash when loot function is applied and a Null Random is passed to it (JER does this)")
            @Config.Name("Loot Utils - Fix NPE on JER Integration")
            public static boolean levelledRandomEnchant_fixCrashNullRandom = true;

            @Config.Comment("Fix crash an Entity (such as Lord of Torment, or Lilith) uses a Spell that has been disabled. " +
                    "As a side effect of enabling this, spell projectiles will have a default size and a random color.")
            @Config.Name("Spell Effect Render - Fix Crash On Disabled Spell Cast")
            public static boolean renderSpellEffect_fixCrashOnDisabledSpell = true;

            @Config.Comment("If true, reduces to a single line an exception logging occuring because a Spell Effect " +
                    "has been disabled in config. As the log spam only happens at load-time, this option requires a MC restart")
            @Config.Name("Spell Effect - Tweak Reduce Logging On Disabled Effects")
            @Config.RequiresMcRestart
            public static boolean spellEffect_tweakMuteLogSpamOnDisable = true;

            @Config.Comment("Fix 'ghost entities' being rendered in world when player changes dimension")
            @Config.Name("Shape Shifting - Fix Floating Entities")
            public static boolean shapeShift_fixFloatingEntities = true;

            @Config.Comment("If true, when player shapeshifts into a form that has more HP, its health percentage is perserved")
            @Config.Name("Shape Shifting - Tweak Preserve HP Ratio on Trasform")
            public static boolean shapeShift_tweakPreserveHpPercentOnTransform = false;

            @Config.Comment("If true, when player transforms back into its normal form, its health percentage is perserved")
            @Config.Name("Shape Shifting - Tweak Preserve HP Ratio on Detransform")
            public static boolean shapeShift_tweakPreserveHpPercentOnDetransform = false;

            @Config.Comment("Fixes an edge-case crash that happens when villagers try to sleep")
            @Config.Name("Villager - Fix Crash On Sleeping")
            public static boolean villagerExtendedData_fixCrashOnSleeping = true;

            @Config.Comment("Disallow Elytra usage when the entity is Resized or Transformed")
            @Config.Name("Elytra - Disallow When Resized Or Transformed")
            public static boolean tweak_disallowElytraWhenTransformedOrResized = true;

            @Config.Comment("Prevents the `/locate` command to be fully replaced by Witchery, and instead modifies the" +
                    "Vanilla one for better compatibility with other mods that may interact with it")
            @Config.Name("Commands - Less Invasive Locate Command")
            @Config.RequiresMcRestart
            public static boolean tweak_lessInvasiveLocateCommand = true;

        }

        public static class BlockTweaks {

            @Config.Comment("Configuration for patches related to Kettle")
            @Config.Name("Kettle Tweaks")
            public static KettleTweaks kettleTweaks;

            @Config.Comment("Configuration for patches related to Dream Weavers")
            @Config.Name("Dream Weaver Tweaks")
            public static DreamweaverTweaks dreamweaverTweaks;

            @Config.Comment("Fix Alder Door rendering when disguised, as the rendering of the door does not reflect its state " +
                    "(for example it renders open while it is closed, etc.)")
            @Config.Name("Alder Door - Fix Disguised Alder Door Rendering")
            public static boolean alderDoor_fixDisguiseRendering = true;

            @Config.Comment("Fix Alder Door reacting to redstone. The Alder door should provide redstone power, but should be " +
                    "inert to it. Pressure plates, levers etc should never open/close the door, only right-clicking it")
            @Config.Name("Alder Door - Fix Redstone Behavior")
            public static boolean alderDoor_fixRedstoneBehavior = true;

            @Config.Comment("Fix Altar blocks requiring to get broken and re-placed to work properly again")
            @Config.Name("Altar - Fix Power Source Persistence")
            public static boolean altar_fixPowerSourcePersistency = true;

            @Config.Comment("If true, enables CraftTweaker integration for Altar." +
                    "NOTE: Also enables some improvements, such as caching the Power Source Map, improving TPS")
            @Config.Name("Altar - Tweak Enable Crafttweaker Compat")
            public static boolean altar_tweakEnableCrafttweakerCompat = true;

            @Config.Comment("If true, the cloth of the Altar can be dyed: shift + right click on the Altar with a dye in hand. " +
                    "All the blocks of the Altar are dyed together, one dye is used (not in creative). The Altar looks the same " +
                    "as in Witchery until it is dyed. If false, Altars can not be dyed (already dyed Altars keep their color)")
            @Config.Name("Altar - Tweak Dyeable Cloth")
            public static boolean altar_tweakDyeableCloth = true;

            @Config.Comment("Fixes fetish blocks not dropping when they are harvested due to TileEntity being null " +
                    "when the getDrops method is called")
            @Config.Name("Block Fetish - Fix No Drops on Harvest")
            public static boolean blockFetish_fixNoDropsOnHarvest = true;

            @Config.Comment("If true, makes Bear Traps and Wolf Traps break if there is no block with a solid upper face beneath. " +
                    "Also applies to Wolf Traps")
            @Config.Name("Bear Trap - Tweak Surface Requirement")
            public static boolean bearTrap_tweakNeedsSolidSurface = false;

            @Config.Comment("Fixes fetish blocks resetting their data on world reload or when many blocks are " +
                    "updated at once, including Players bound to them")
            @Config.Name("Block Fetish - Fix Data Loss on World Reload")
            public static boolean blockFetish_fixMissingDataOnWorldReload = true;

            @Config.Comment("If true, fixes a crash involving mods trying to get the Circle Glyph blockstate from the " +
                    "Chalk metadata (for example, FutureMC bees)")
            @Config.Name("Circle Glyph - Fix Out Of Bounds Crash")
            public static boolean circleGlyph_fixOutOfBoundsCrash = true;

            @Config.Comment("If true, prevents the Circle Glyph from being directly replaced by other blocks.")
            @Config.Name("Circle Glyph - Prevent Being Replaced")
            public static boolean circleGlyph_preventBeingReplaced = true;

            @Config.Comment("Fix an edge case where the coffin would not have a color associated with it, causing a crash.")
            @Config.Name("Coffin - Fix Edge Case Crash")
            public static boolean coffin_fixEdgeCrash = true;

            @Config.Comment("Tightens bounding boxes around the Statue of Broken Curse and Statue of Occluded Summons.")
            @Config.Name("Creative Statues - Tweak Tighten Bounding Boxes")
            public static boolean creativeStatues_tweakTightenBoundingBoxes = true;

            @Config.Comment("Sets the Altar Power required for a Crystal Ball prediciton. Witchery default is 500.")
            @Config.Name("Crystal Ball - Tweak Required Power")
            @Config.RangeInt(min = 1, max = 10000)
            public static int crystalBall_tweakRequiredPower = 500;

            @Config.Comment("Sets the cooldown in ticks between each Crystal Ball usage. Witchery default is 100 (5 seconds).")
            @Config.Name("Crystal Ball - Tweak Cooldown")
            @Config.RangeInt(min = 1, max = 10000)
            public static int crystalBall_tweakCooldown = 100;

            @Config.Comment("If true, the time of the last Crystal Ball usage is sent to the clients, so that the cooldown is correct on the " +
                    "client side too (for example, for The One Probe). Witchery never sends it, so clients always see a Crystal Ball that is ready")
            @Config.Name("Crystal Ball - Fix Cooldown Sync")
            public static boolean crystalBall_fixCooldownSync = true;

            @Config.Comment("Cursed Blocks are not fully implemented. If you enable this, they still won't work, but " +
                    "at least they should not crash the game as often")
            @Config.Name("Cursed Blocks - Fix Null Brew Action List Crash")
            public static boolean cursedBlock_fixNullActionListCrash = true;

            @Config.Comment("Fix crash when one of the coffin pieces is moved by a piston.")
            @Config.Name("Coffin - Fix Crash When Moved By Piston")
            public static boolean coffin_fixPistonMoveCrash = true;

            @Config.Comment("If true, makes the Distillery interact better with things like Pipes, conduits, etc.")
            @Config.Name("Distillery - Tweak Enable Item Handler Capability")
            public static boolean distillery_tweakEnableItemHandlerCap = true;

            @Config.Comment("Tweaks the maximum distance an Ender Bramble can teleport an entity")
            @Config.Name("Ender Bramble - Tweak Min Distance TP")
            @Config.RangeInt(min = 1, max = 5000)
            public static int enderBramble_tweakMinDistanceTP = 500;

            @Config.Comment("Tweaks the maximum distance an Ender Bramble can teleport an entity")
            @Config.Name("Ender Bramble - Tweak Max Distance TP")
            @Config.RangeInt(min = 2, max = 10000)
            public static int enderBramble_tweakMaxDistanceTP = 1000;

            @Config.Comment("Fix the Garlic Garland having incorrect Bounding Boxes.")
            @Config.Name("Garlic Garland - Fix Bounding Box")
            public static boolean garlicGarland_fixBoundingBox = true;

            @Config.Comment("Fix the Garlic Garland being placed with the wrong facing upon placement.")
            @Config.Name("Garlic Garland - Fix Facing on Placement")
            public static boolean garlicGarland_fixFacingOnPlacement = true;

            @Config.Comment("Fixes a problem with the bounding box of the Statue of Goddess. Being two blocks high, when a " +
                    "player stands on top of it on a server it will be kicked for flying. If this config is true, the bounding " +
                    "box height will be reduced to 1.6, the maximum allowed without being kicked")
            @Config.Name("Statue of Goddess - Fix Flying On Servers")
            public static boolean goddessStatue_fixFlyingOnServers = true;

            @Config.Comment("If true, makes the Grassper interact better with things like Pipes, conduits, etc.")
            @Config.Name("Grassper - Tweak Enable Item Handler Capability")
            public static boolean grassper_tweakEnableItemHandlerCap = true;

            @Config.Comment("If true, makes the Grassper Axis-aligned bounding box tighter.")
            @Config.Name("Grassper - Tweak Reduce AABB")
            @Config.RequiresMcRestart
            public static boolean grassper_tweakReduceAABB = false;

            @Config.Comment("If true, when the player holds any block and right-clicks the statue, it won't place the block")
            @Config.Name("Statue of Hobgoblin Patron - Fix Block Placing")
            public static boolean hobgoblinPatronStatue_fixBlockPlacing = true;

            @Config.Comment("Fixes a problem with rendering of the statue, where the skin of the bound player is visible " +
                    "without the overlay due to W:R using the original (no longer working) Witchery texture for the statue")
            @Config.Name("Statue of Hobgoblin Patron - Fix Rendering")
            public static boolean hobgoblinPatronStatue_fixRendering = true;

            @Config.Comment("If true, enables Crafttweaker integration for Kettle. Defaults to true, " +
                    "as if enabled and not used does not alter Witchery behaviour")
            @Config.Name("Kettle - Tweak Enable Crafttweaker Integration")
            public static boolean kettle_tweakCustomHeatSources = true;

            @Config.Comment("Fix brews getting thrown immediately upon right-clicking the Kettle with a single empty bottle.")
            @Config.Name("Kettle - Fix Brews Thrown Upon Creation")
            public static boolean kettle_fixThrowBrewsUponCreation = true;

            @Config.Comment("If true, makes the Leech Chest interact better with things like Pipes, conduits, etc.")
            @Config.Name("Leech Chest - Tweak Enable Item Handler Capability")
            public static boolean leechChest_tweakEnableItemHandlerCap = true;

            @Config.Comment("If true, it will prevent Mandrake entities from spawning when harvesting non-mature mandrake crops.")
            @Config.Name("Mandrake Crop - Fix Drop Even When Not Mature")
            public static boolean mandrakeCrop_fixMandrakeSpawningNotMature = true;

            @Config.Comment("If true, it will fix Mandrake spawning and harvesting when using Tinkers Construct Kama right-click to replant feature.")
            @Config.Name("Mandrake Crop - Fix On TiC Harvest")
            public static boolean mandrakeCrop_fixMandrakeSpawningTicKama = true;

            @Config.Comment("Tweaks the chance for Mandrakes to spawn during the day. Witchery default is 0.9 (90%). " +
                    "Requires 'Mandrake Crop - Fix Drop Even When Not Mature' to be enabled")
            @Config.Name("Mandrake Crop - Tweak Daytime Spawn Chance")
            @Config.RangeDouble(min = 0.0, max = 1.0)
            public static double mandrakeCrop_tweakDaytimeSpawnChance = 0.9;

            @Config.Comment("Tweaks the chance for Mandrakes to spawn at night. Witchery default is 0.1 (10%). " +
                    "Requires 'Mandrake Crop - Fix Drop Even When Not Mature' to be enabled")
            @Config.Name("Mandrake Crop - Tweak Nighttime Spawn Chance")
            @Config.RangeDouble(min = 0.0, max = 1.0)
            public static double mandrakeCrop_tweakNighttimeSpawnChance = 0.1;

            @Config.Comment("Tweaks the chance for fully-grown Mandrake crops to drop a Mandrake root. Default Witchery chance is 0.25 (25%)")
            @Config.Name("Mandrake Crop - Tweak Root Drop Chance")
            @Config.RangeDouble(min = 0.0, max = 1.0)
            public static double mandrakeCrop_tweakRootDropChance = 0.25;

            @Config.Comment("Tweaks the drop rate of the Snowbell Flower for a Snowbell Crop. By default 1.0 (100%, drops from every crop)")
            @Config.Name("Snowbell Crop - Tweak Flower Drop Rate")
            @Config.RangeDouble(min = 0.0, max = 1.0)
            public static double snowbellCrop_tweakSnowbellFlowerDropRate = 1.0;

            @Config.Comment("Fixes the Mirror in Mirror (MiM) feature.")
            @Config.Name("Mirror - Fix MiM")
            public static boolean mirror_fixMirrorInMirror = true;

            @Config.Comment("Fixes Mirrors in Mirror Dimension always teleporting to Overworld dimension.")
            @Config.Name("Mirror - Fix Always TP To Overworld")
            public static boolean mirror_fixAlwaysTpToOverworld = true;

            @Config.Comment("Fixes a crash when entering or exiting a Mirror (\"Cannot get property facing\"). A Mirror is " +
                    "two blocks tall, so an entity collides with both halves in the same tick. The first half teleports " +
                    "it to another dimension and the second half is then processed with data of the old dimension. " +
                    "Seen with Fluidlogged API. Disable only to compare behaviour")
            @Config.Name("Mirror - Fix Crash on Stale Collision")
            public static boolean mirror_fixStaleCollisionCrash = true;

            @Config.Comment("Tweaks to modify the required power to use the Mirror in Mirror (MiM) feature (traverse the rooms " +
                    "inside of the Mirror dimension. Witchery default is 3000")
            @Config.Name("Mirror - Tweak MiM Power Requirement")
            @Config.RangeDouble(min = 1.0, max = 10000.0)
            public static float mirror_inMirrorPowerConsumption = 3000;

            @Config.Comment("If true, prevents the splash sound from playing when a player uses the 'mirror go home' chant")
            @Config.Name("Mirror - Tweak Disable Splash Sound Mirror Go Home")
            @Config.RangeDouble(min = 1.0, max = 10000.0)
            public static boolean mirror_tweakDisableSplashSoundMirrorGoHome = false;

            @Config.Comment("If true, prevents the splash sound from playing when a player colliders with the mirror and gets teleported")
            @Config.Name("Mirror - Tweak Disable Splash Sound On Collision")
            @Config.RangeDouble(min = 1.0, max = 10000.0)
            public static boolean mirror_tweakDisableSplashSoundOnCollision = false;

            @Config.Comment("If true, fixes slipperiness of Perpetual Ice Slabs (and Double Slabs). NOTE: That might not " +
                    "work on lower-half ice slabs due to a bug in Vanilla Minecraft")
            @Config.Name("Perpetual Ice Slab - Fix No Slipperiness")
            public static boolean perpetualIceSlabs_fixSlipperiness = true;

            @Config.Comment("Fix Arthana, Pentacle and other items placed on top of the altar not dropping when " +
                    "the altar block below them is broken.")
            @Config.Name("Placed Items - Fix No Drops")
            public static boolean placedItems_fixNoDrops = true;

            @Config.Comment("If true, fixes a crash the player joins a world where an Altar with placed items on top are " +
                    "in its view in the first rendered frame.")
            @Config.Name("Placed Items - Fix Not Initialized Crash")
            public static boolean placedItems_fixNotInitializedCrash = true;

            @Config.Comment("If true, fixes the Altar GUI opening when placing the Arthana or the Mystic Branch on top of " +
                    "the Altar. On the client, Witchery lets the right click go on with the other (empty) hand, which " +
                    "opens the Altar GUI right after the item has been placed.")
            @Config.Name("Placed Items - Fix Opens Altar GUI")
            public static boolean placedItems_fixOpensAltarGui = true;

            @Config.Comment("If true, enables CraftTweaker integration for Placed Items, the items that can be placed on " +
                    "top of the Altar, and for the Altar boosts they give. By default only Arthana, Mystic Branch and Kobolite " +
                    "Pentacle can be placed (and boost the Altar), as in Witchery, until a script changes the list. If false, " +
                    "Witchery's hardcoded logic is used and scripts have no effect. The boosts also need the Altar " +
                    "CraftTweaker integration to be enabled. NOTE: scripts must be loaded on both client and server")
            @Config.Name("Placed Items - Tweak Enable Crafttweaker Compat")
            public static boolean placedItems_tweakEnableCrafttweakerCompat = true;

            @Config.Comment("If true, fix popper rendering, displaying them the right way up")
            @Config.Name("Poppet Shelf - Fix Upside-down Poppets")
            public static boolean poppetShelf_fixUpsideDownPoppetRendering = true;

            @Config.Comment("If true, disables the chunkloading behaviour of Poppet Shelves, requiring external " +
                    "chunkloading to be active when a Player is not nearby")
            @Config.Name("Poppet Shelf - Tweak Disable Chunkloading")
            public static boolean poppetShelf_tweakDisableChunkloading = false;

            @Config.Comment("If true, makes the Silver Vat interact better with things like Pipes, conduits, etc.")
            @Config.Name("Silver Vat - Tweak Enable Item Handler Capability")
            public static boolean silverVat_tweakEnableItemHandlerCap = true;

            @Config.Comment("Workaround for Stockade blocks. When player head gets too close, the entire" +
                    "screen is rendered as a stockade side texture. This patch enlarges the stockade bounding" +
                    "box to make player head not get as close.")
            @Config.Name("Stockade - Fix Bounding Box")
            public static boolean stockade_fixBoundingBox = true;

            @Config.Comment("If true, fixes conditions for the portal to stay. If any blocks of the portal frame or portal itself " +
                    "is broken, the portal should be broken. Without this fix, some portal blocks stay lit regardless.")
            @Config.Name("Spirit Portal - Fix Break Condition")
            public static boolean spiritPortal_fixBreakCondition = true;

            @Config.Comment("If true, fixes the Spirit Portal block so that blocks that require support (buttons, levers, etc) " +
                    "cannot be placed on the surface of the portal.")
            @Config.Name("Spirit Portal - Fix Block Face Shape")
            public static boolean spiritPortal_fixBlockFaceShape = true;

            @Config.Comment("If true, fixes JEI Plugin compat for the Spinning Wheel.")
            @Config.Name("Spinning Wheel - Fix JEI Plugin")
            public static boolean spinningWheel_fixJeiPlugin = true;

            @Config.Comment("If true, makes the Spinning Wheel interact better with things like Pipes, conduits, etc.")
            @Config.Name("Spinning Wheel - Tweak Enable Item Handler Capability")
            public static boolean spinningWheel_tweakEnableItemHandlerCap = true;

            @Config.Comment("If true, fix player bottling skill increase, which won't happen otherwise.")
            @Config.Name("Witch's Cauldron - Fix Bottling Skill Increase")
            public static boolean witchsCauldron_fixBottlingSkillIncrease = true;

            @Config.Comment("If true, fix right-clicking on the cauldron with a bucket voiding its contents.")
            @Config.Name("Witch's Cauldron - Fix Bucket Voiding Brew")
            public static boolean witchsCauldron_fixBucketVoidingBrew = true;

            @Config.Comment("If true, fixes Cauldron crafting for custom recipes (Crafttweaker, mods' data folders): " +
                    "ingredients that are also brewing ingredients are no longer refused by the brewing rules, " +
                    "ingredients that are not brewing ingredients are no longer swallowed without counting, and " +
                    "recipes that need the same ingredient more than once work instead of miscounting or crashing. " +
                    "Witchery's own recipes keep their behaviour, except for the crash")
            @Config.Name("Witch's Cauldron - Fix Custom Recipe Ingredients")
            public static boolean witchsCauldron_fixCustomRecipeIngredients = true;

            @Config.Comment("If true, fixes a dupe where the same item can be tossed into multiple adjacent cauldrons.")
            @Config.Name("Witch's Cauldron - Fix Multiple Cauldron Dupe")
            public static boolean witchsCauldron_fixMultipleCauldronDupe = true;

            @Config.Comment("If true, fixes an infinite water exploit that works by right-clicking with an empty " +
                    "bucket an empty cauldron, filling the bucket with water.")
            @Config.Name("Witch's Cauldron - Fix Unlimited Water")
            public static boolean witchsCauldron_fixUnlimitedWaterWhenEmpty = true;

            @Config.Comment("If true, enables Crafttweaker integration for Witch's Cauldron. Defaults to true, " +
                    "as if enabled and not used does not alter Witchery behaviour")
            @Config.Name("Witch's Cauldron - Tweak Enable Crafttweaker Integration")
            public static boolean witchsCauldron_tweakCustomHeatSources = true;

            @Config.Comment("If true, disables Forge capability system that other mods might add to fluid containers " +
                    "such as Glass Bottles, as they can create some incompatibilities. This disables such capability " +
                    "only for Witch's Cauldron, causing it to ignore the capability, rather than disabling it")
            @Config.Name("Witch's Cauldron - Tweak Disable Fluid Handler Capability")
            public static boolean witchsCauldron_tweakIgnoreFluidHandlers = false;

            @Config.Comment("If true, sets the glass bottle fluid size to 250 instead of the default 333/334 (depending " +
                    "if the action is filling or draining the cauldron). This makes numbers cleaner, as now 4 bottles " +
                    "make up a bucket. Recommended to set to true")
            @Config.Name("Witch's Cauldron - Tweak Smaller Bottle")
            public static boolean witchsCauldron_tweakSmallerBottle = false;

            @Config.Comment("If true, backports from 0.6 a fix to spawn burning particles at the correct height")
            @Config.Name("Witches Oven - Fix Burning Particles")
            public static boolean witchesOven_fixBurningParticlesHeight = true;

            @Config.Comment("If true, fixes the voiding of Lava Buckets when used as fuel")
            @Config.Name("Witches Oven - Fix Lava Buckets Voiding")
            public static boolean witchesOven_fixVoidingLavaBuckets = true;

            @Config.Comment("If true, makes the Oven interact better with things like Pipes, conduits, etc.")
            @Config.Name("Witches Oven - Tweak Enable Item Handler Capability")
            public static boolean witchesOven_tweakEnableItemHandlerCap = true;

            @Config.Comment("If true, makes pipes able to extract both outputs from the sides and non-fuel items from the bottom" +
                    "NOTE: Requires 'Witches Oven - Tweak Enable Item Handler Capability' tweak to be enabled")
            @Config.Name("Witches Oven - Fix Inventory Sidedness")
            public static boolean witchesOven_fixInventorySidedness = true;

            @Config.Comment("If true, the Oven remembers the result of the last Furnace recipe lookup instead of scanning the whole " +
                    "smelting recipe list on every tick. Improves performance in big modpacks with a lot of smelting recipes. " +
                    "It does not change the behaviour of the Oven")
            @Config.Name("Witches Oven - Tweak Cache Smelting Result")
            public static boolean witchesOven_tweakCacheSmeltingResult = true;

            @Config.Comment("If true, fixes fences connecting to the statue, and buttons and levers cannot be placed " +
                    "anymore on the statue")
            @Config.Name("Wolf Altar - Fix Face Shape")
            public static boolean wolfAltar_fixFaceShape = true;

            @Config.Comment("Fixes a problem with the bounding box of the Wolf Altar. Being two blocks high, when a " +
                    "player stands on top of it on a server it will be kicked for flying. If this config is true, the bounding " +
                    "box height will be reduced to 1.6, the maximum allowed without being kicked.")
            @Config.Name("Wolf Altar - Fix Flying On Servers")
            @Config.RequiresMcRestart
            public static boolean wolfAltar_fixFlyingOnServers = true;

            @Config.Comment("If true, when the Wolf Trap is activated, warns the player about approaching werewolves")
            @Config.Name("Wolf Trap - Tweak Warn Players")
            public static boolean wolfTrap_warnPlayers = false;

            @Config.Comment("If true, the Wolf Trap will drop itself when broken. It is a tweak, as Witchery intentionally " +
                    "makes the wolf trap impossible to relocate once placed")
            @Config.Name("Wolf Trap - Tweak Drop On Break")
            public static boolean wolfTrap_tweakDropOnBreak = false;

            public static class DreamweaverTweaks {

                @Config.Comment("If true, on placement, Dream weavers will face depending on the clicked block's orientation, " +
                        "rather than the player's. Also fixes other minor placement issues.")
                @Config.Name("Fix Placement")
                public static boolean fixPlacement = true;
            }

            public static class KettleTweaks {

                @Config.Comment("Bonus chance of having increased yield from kettle while wearing Witches Hat " +
                        "or (if enabled) an Construct Armory helmet with 'Witch Touch' Trait")
                @Config.Name("Witches Hat - Tweak Kettle Bonus Chance")
                public static double witchHat_tweakKettleBonus = 0.35;

                @Config.Comment("Bonus chance of having increased yield from kettle while wearing Baba Yaga's Hat " +
                        "or (if enabled) an Construct Armory helmet with 'Baba Yaga's Touch' Trait")
                @Config.Name("Witches Hat - Tweak Bonus Chance")
                public static double babaYagaHat_tweakKettleBonus = 0.25;

                @Config.Comment("Bonus chance of having increased yield from kettle while wearing Baba Yaga's Hat " +
                        "or (if enabled) an Construct Armory helmet with 'Baba Yaga's Touch' Trait")
                @Config.Name("Witches Hat - Tweak Second Bonus Chance")
                public static double babaYagaHat_tweakKettleBonus2 = 0.25;

                @Config.Comment("Bonus chance of having increased yield from kettle while wearing Witches Robes " +
                        "or (if enabled) an Construct Armory chestplate with 'Witch Touch' Trait")
                @Config.Name("Witches Robes - Tweak Kettle Bonus Chance")
                public static double witchRobes_tweakKettleBonus = 0.0;

                @Config.Comment("Bonus chance of having increased yield from kettle while wearing Necromancer's Robes " +
                        "or (if enabled) an Construct Armory helmet with 'Necrotic Touch' Trait")
                @Config.Name("Necromancer Robes - Tweak Kettle Bonus Chance")
                public static double necromancerRobes_tweakKettleBonus = 0.25;

                @Config.Comment("Bonus chance of having increased yield from kettle while having a Toad familiar")
                @Config.Name("Toad Familiar - Tweak Kettle Bonus Chance")
                public static double toadFamiliar_tweakKettleBonus = 0.05;

                @Config.Comment("Bonus chance of having increased yield from kettle while having a Toad familiar AND Baba's Hat")
                @Config.Name("Toad Familiar Baba Hat Enhancement - Tweak Kettle Bonus Chance")
                public static double toadFamiliarAndBabaHat_tweakKettleBonus = 0.05;
            }

        }

        public static class ItemTweaks {

            @Config.Comment("If true, allows CraftTweaker integration with Bark Belt")
            @Config.Name("Bark Belt - Tweak Enable Crafttweaker Integration")
            public static boolean barkBelt_tweakCraftTweakerIntegration = true;

            @Config.Comment("If true, Cane Sword will retain its damage when sheathing/unsheathing")
            @Config.Name("Cane Sword - Fix Preserve Damage on Unsheathing")
            public static boolean caneSword_fixDamageOnSheathe = true;

            @Config.Comment("If true, players will be able to use the Creative Medallion even if not in creative mode")
            @Config.Name("Creative Medallion - Tweak Disable Creative Requirement")
            public static boolean creativeMedallion_tweakDisableCreativeRequirement = false;

            @Config.Comment("If true, the Creative Medallion has a Coven tab to set the number of witches in the player's coven (also " +
                    "through the server, so it must be enabled there too). The size is set directly, ignoring the requirements " +
                    "of the quests and without a Familiar. Meant for testing. The size goes from 0 to the maximum coven size, see " +
                    "'Coven Witch - Tweak Max Coven Size'")
            @Config.Name("Creative Medallion - Tweak Coven Size Tab")
            @Config.RequiresMcRestart
            public static boolean creativeMedallion_tweakCovenSizeTab = true;

            @Config.Comment("If true, Spectral Stones won't dupe the entity they contain")
            @Config.Name("Spectral Stone - Fix Entity Dupe Exploit")
            public static boolean spectralStone_fixEntityReleaseExploit = true;

            @Config.Comment("If true, the Icy Needle can also be used in the air instead of having to be used on a block")
            @Config.Name("Icy Needle - Fix Right-Click in Air")
            public static boolean icyNeedle_fixRightClickInAir = true;

            @Config.Comment("If true, set max stack size of all chalk items to 1, regardless of damage. " +
                    "Workaround for some chalk-stacking related bugs")
            @Config.Name("Chalk - Tweak Unstackable Chalk")
            public static boolean itemChalk_tweakUnstackableChalk = false;

            @Config.Comment("If true, the Brew of Erosion item crafted in the kettle will behave exactly like the " +
                    "Brew of Erosion crafted into the Witch's Cauldron")
            @Config.Name("Brew of Erosion Item - Tweak Emulate Erosion Brew")
            public static boolean itemErosionBrew_tweakEmulateBrewEffects = false;

            @Config.Comment("If true, the Brew of Frost will correctly generate Ice Shields when they hit the upper face of solid ground, " +
                    "instead of generating 3 floating blocks of ice.")
            @Config.Name("Brew of Frost Item - Fix Ice Column Generation")
            public static boolean itemFrostBrew_fixIceColumn = true;

            @Config.Comment("If true, enables CraftTweaker integration for all types of Mutandis conversions")
            @Config.Name("Mutandis - Tweak Enable CraftTweaker Integration")
            public static boolean mutandis_tweakEnableCraftTweaker = true;

            @Config.Comment("If true, this poppet won't be able to affect players")
            @Config.Name("Poppet Item - Disable PVP")
            public static boolean poppetItem_tweakDisablePvP = false;

            @Config.Comment("If true, this poppet won't be able to affect non-player entities")
            @Config.Name("Poppet Item - Disable PVE")
            public static boolean poppetItem_tweakDisablePvE = false;

            @Config.Comment("If true, a tooltip will be added to all Poppets informing the players about what entities " +
                    "are affected by the poppet")
            @Config.Name("Poppet Item - Disable PVE")
            public static boolean poppetItem_tweakAddTargetRestrictionTooltip = false;

            @Config.Comment("If true, fixes a crash that happens when a Poppet Protection Poppet protects its owner")
            @Config.Name("Poppet Protection Poppet - Fix Crash on Protect")
            public static boolean poppetProtectionPoppet_fixCrashOnProtect = true;

            @Config.Comment("Represents the amount of damage that the poppet takes when it protects its owner from a " +
                    "curse. Default 350 (Vanilla Witchery value). Needs voodooProtectionPoppet_fixCrashOnCurseProtect=true to work")
            @Config.Name("Poppet Protection Poppet - Tweak Damage Taken on Protect")
            public static int poppetProtectionPoppet_tweakDamageTakenOnProtect = 350;

            @Config.Comment("If true, when the Seer Stone is shift-right-clicked Throwing Skills won't be printed, " +
                    "as it is a mechanic not yet implemented in Witchery: Resurrected")
            @Config.Name("Seer Stone - Tweak Unprint Throwing Skills")
            public static boolean seerStone_tweakUnprintThrowingSkill = false;

            @Config.Comment("Tweaks the max item use duration (how many ticks can the item be used for) for Taglock Kits. Used only in conjunction " +
                    "with Crystal Balls divining feature. Larger values will allow divining a creature for longer")
            @Config.Name("TaglockKit - Tweak Max Item Use Duration")
            @Config.RangeInt(min = 1, max = 12000)
            public static int taglockKit_tweakMaxItemUseDuration = 1200;

            @Config.Comment("If true, fixes a crash that happens when a Voodoo Protection Poppet protects its owner")
            @Config.Name("Voodoo Protection Poppet - Fix Crash on Protect")
            public static boolean voodooProtectionPoppet_fixCrashOnCurseProtect = true;

            @Config.Comment("Represents the amount of damage that the poppet takes when it protects its owner from a " +
                    "curse. Default 350 (Vanilla Witchery value). Needs voodooProtectionPoppet_fixCrashOnCurseProtect=true to work")
            @Config.Name("Voodoo Protection Poppet - Tweak Damage Taken on Protect")
            public static int voodooProtectionPoppet_tweakDamageTaken = 350;

        }

        public static class RitesTweaks {

            @Config.Comment("Multiplies the damage taken by a Voodoo Protection Poppet when the owner is protected by " +
                    "this ritual. Default: 6")
            @Config.Name("Rite of Blight - Tweak Strength")
            @Config.RangeInt(min = 1, max = 16)
            public static int blight_tweakStrength = 6;

            @Config.Comment("Multiplies the damage taken by a Voodoo Protection Poppet when the owner is protected by " +
                    "this ritual. Default: 6")
            @Config.Name("Rite of Blindness - Tweak Strength")
            @Config.RangeInt(min = 1, max = 16)
            public static int blindness_tweakStrength = 6;

            @Config.Comment("If true, fixes an edge case when it was not possible to determine the rite's foci's block location")
            @Config.Name("Rite of Broken Earth - Fix NPE on Null Foci Location")
            public static boolean brokenEarth_fixNPEOnNullFociLocation = true;

            @Config.Comment("If true, fixes rite conditions that are negated (\"negate\": true) always passing, because the " +
                    "negation was never applied. With this fix, Rite of Total Eclipse and its portable version can only be " +
                    "performed during the day, as their data intends. Setting this to false restores the previous behaviour")
            @Config.Name("Rite Conditions - Fix Negated Conditions")
            public static boolean riteConditions_fixNegatedConditions = true;

            @Config.Comment("If true, fixes the 'witchery:copy_data' item return of rites not copying the NBT of the " +
                    "sacrificed item (the NBT was passed as capability data). The returned item now keeps the NBT of the " +
                    "sacrificed item. This also affects the rites of W:R that use it (for example, the portable rites that " +
                    "return an Attuned Stone for a Charged Attuned Stone)")
            @Config.Name("Rite Item Returns - Fix Copy Data NBT")
            public static boolean copyDataReturn_fixCopyNbt = true;

            @Config.Comment("If true, fixes the crash that happens when a rite is started with a Seer Stone by a player that " +
                    "has no coven members (IndexOutOfBoundsException in processCovenSummon). Without coven members the rite " +
                    "simply starts without the coven summoning stage")
            @Config.Name("Circle - Fix Seer Stone Crash Without Coven")
            public static boolean circle_fixCovenSummonWithoutCoven = true;

            @Config.Comment("If true, a circle can summon more than 6 Coven Witches before a rite (only possible when the " +
                    "maximum coven size is raised): Witchery only has a position and facing for six witches, and with a " +
                    "bigger coven the summoning stage crashes the game (ArrayIndexOutOfBoundsException). The additional " +
                    "witches stand on concentric rings around the circle, looking at its center")
            @Config.Name("Circle - Fix Summon More Than Six Coven Witches")
            public static boolean circle_fixCovenSummonPositions = true;

            @Config.Comment("Blocks of range that each witch of the coven adds to the maximum range at which a rite can be " +
                    "performed from the circle: the range is (coven size + 1) times this value. Default: 50, as in " +
                    "Witchery. Lower values mean that more witches are needed to reach the same range. Does not affect " +
                    "the range of rituals performed with brews")
            @Config.Name("Circle - Tweak Rite Range Per Witch")
            @Config.RangeInt(min = 1, max = 100000)
            public static int circle_tweakRiteRangePerWitch = 50;

            @Config.Comment("If true, fixes circles being recognized as complete when most of the chalk is missing: a single " +
                    "chalk in the right place was enough for the rite to start. With this fix every piece of the circle " +
                    "must be drawn, or the rite does not start. Setting this to false restores the previous behaviour")
            @Config.Name("Circle - Fix Incomplete Circles Recognized")
            public static boolean circle_fixIncompleteCirclesRecognized = true;

            @Config.Comment("If true, Rite of Broken Earth will only break things that can be broken with a Brew of " +
                    "Erosion, including (if enabled) CraftTweaker-defined blockstates")
            @Config.Name("Rite of Broken Earth - Tweak Align Breakables With Erosion")
            public static boolean brokenEarth_tweakAlignBreakablesWithErosion = false;

            @Config.Comment("If true, backports from 0.6 a bugfix for the Rite of Binding (Copy Waystone type) where a player " +
                    "tries to duplicate a bound waystone but the result of the rite is a bound waystone with no location data")
            @Config.Name("Rite of Binding (Copy Waystone) - Fix Result")
            public static boolean copyWaystone_fixResult = true;

            @Config.Comment("Multiplies the damage taken by a Voodoo Protection Poppet when the owner is protected by " +
                    "this ritual. Default: 1. Witchery applies a strength of 1, if the levelBuff is zero, 3 otherwise. " +
                    "This factor multiplies the value given by Witchery")
            @Config.Name("Rite Curse Creature - Tweak Strength")
            @Config.RangeInt(min = 1, max = 16)
            public static int curseCreature_tweakStrength = 1;

            @Config.Comment("If true, fixes the full coven bonus of the Rite Curse Creature being granted only when the coven " +
                    "has exactly 6 witches: with a bigger coven (maximum coven size raised) the rite got the smaller " +
                    "bonus of a coven of 3 or more, so more witches meant a weaker curse. With this fix a coven of 6 or " +
                    "more gets the full coven bonus. No effect with the default maximum coven size")
            @Config.Name("Rite Curse Creature - Fix Bonus With Large Coven")
            public static boolean curseCreature_fixLargeCovenBonus = true;

            @Config.Comment("Multiplies the damage taken by a Voodoo Protection Poppet when the owner is protected by " +
                    "this ritual. Default: 3")
            @Config.Name("Rite Curse of The Wolf - Tweak Strength")
            @Config.RangeInt(min = 1, max = 16)
            public static int curseOfTheWolf_tweakStrength = 3;

            @Config.Comment("If true, the Rite of Moving Earth disables moving TileEntities, preventing crashes, bugs and dupes")
            @Config.Name("Rite of Moving Earth - Fix Crash/Dupes while Moving TileEntities")
            public static boolean movingEarth_tweakDisableMovingTEs = true;

            @Config.Comment("If true, the Rite of Moving Earth won't shift blocks upwards if there are obstructions. This will prevent voiding blocks")
            @Config.Name("Rite of Moving Earth - Fix Destroying Blocks")
            public static boolean movingEarth_tweakDisableVoidingBlocks = true;

            @Config.Comment("Set the Ritual of Moving Earth refund policy. Below, the valid values:\n" +
                    "0: never refound the player (default Witchery Behavior)\n" +
                    "1: if the ritual doesn't move the upwards by its full extent, refund the player\n" +
                    "2: refund only if the rite has not moved any block")
            @Config.Name("Rite of Moving Earth - Tweak Rite Refund Policy")
            public static int movingEarth_tweakRefundPolicy = 0;

            @Config.Comment("If true, smoke particles and sounds will be played for blocks that won't be moved")
            @Config.Name("Rite of Moving Earth - Tweak Show Particles On Failure")
            public static boolean movingEarth_tweakFailIndicators = false;

            @Config.Comment("If true, when player opens a container the Witchery-added NBT for rite of Prior " +
                    "Incarnation is removed, as it wouldn't be of any use regardless")
            @Config.Name("Rite of Prior Incarnation - Fix NBT Persisting After Pickup")
            @Config.RequiresMcRestart
            public static boolean ritePriorIncarnation_fixNbtNotRemoved = true;

            @Config.Comment("If true, the Rite of Prior Incarnation won't be registered at all. Useful if you have other " +
                    "mods that provide the same functionality (Open Blocks, Tomb Many Graves, etc)")
            @Config.Name("Rite of Prior Incarnation - Tweak Disable Rite")
            @Config.RequiresMcRestart
            public static boolean priorIncarnation_tweakDisableRite = false;
        }

        public static class PotionTweaks {

            @Config.Comment("If true, fixes entities not moving after they have been spawned")
            @Config.Name("Insanity Potion - Fix Ghost Entities")
            public static boolean insanity_fixGhostEntities = true;

            @Config.Comment("Tweaks the minimum amplifier level required for the Ill Fitting potion to be able to remove " +
                    "armor cursed with Curse of Binding. Witchery default is 0 (always able to unequip). Set to -1 to prevent " +
                    "this potion effect from removing cursed armor.")
            @Config.Name("Ill Fitting - Tweak Min Strength Curse Of Binding Unequip")
            public static int illFitting_tweakCurseBindingUnequip = 0;

            @Config.Comment("Fixes Potion of Fortune not working because of wrong TileEntity check")
            @Config.Name("Fortune Potion - Fix No Effect")
            public static boolean fortunePotion_fixNoEffect = true;

            @Config.Comment("If true, player in Spectator Mode won't be killed by the Mortal Coil potion, like players in Creative mode")
            @Config.Name("Mortal Coil - Tweak Spare Spectators")
            public static boolean mortalCoil_tweakSpareSpectators = false;

            @Config.Comment("Fixes Potion of Resizing not working on players")
            @Config.Name("Resizing Potion - Fix No Effect On Players")
            public static boolean resizing_fixEffectOnPlayers = true;

            @Config.Comment("If true, enables custom sizes for the Resizing Potion. Values are defined in this config. " +
                    "NOTE 1: Enabling this will already chance Witchery default sizes, as they are determined by a formula." +
                    "NOTE 2: If this value is set to below ~0.42f, the players can x-ray through blocks they are directly " +
                    "touching and looking towards. Setting values to below this threshold is not recommended." +
                    "NOTE 3: If this value is set to ~10.0f or higher, the camera will clip into the player's head")
            @Config.Name("Resizing Potion - Tweak Custom Sizes")
            public static boolean resizing_tweakCustomSizes = false;

            @Config.Comment("Sets the custom scale for the Smallest size of the resizing potion")
            @Config.Name("Resizing Potion - Tweak Size Smallest")
            public static float resizing_tweakCustomSizeSmallest = 0.5f;

            @Config.Comment("Sets the custom scale for the Smaller size of the resizing potion")
            @Config.Name("Resizing Potion - Tweak Size Smaller")
            public static float resizing_tweakCustomSizeSmaller = 0.75f;

            @Config.Comment("Sets the custom scale for the Bigger size of the resizing potion")
            @Config.Name("Resizing Potion - Tweak Size Bigger")
            public static float resizing_tweakCustomSizeBigger = 1.5f;

            @Config.Comment("Sets the custom scale for the Biggest size of the resizing potion")
            @Config.Name("Resizing Potion - Tweak Size Biggest")
            public static float resizing_tweakCustomSizeBiggest = 2.0f;
        }

        public static class EntityTweaks {

            @Config.Comment("If true, enables all the Baba Yaga tweaks")
            @Config.Name("Baba Yaga - Tweak Enable Custom Behavior")
            public static boolean babaYaga_enableTweaks = false;

            @Config.RangeDouble(min = 1.0, max = 256.0)
            @Config.Comment("Sets the max distance within Baba Yaga will give items to their owner")
            @Config.Name("Baba Yaga - Tweak Give Loot Max Distance")
            public static double babaYaga_tweakLivingDropMaxDistance = 64.0;

            @Config.RangeInt(min = 1, max = 10000)
            @Config.Comment("Baba Yaga will give loot to its owner every N ticks. Set here the interval")
            @Config.Name("Baba Yaga - Tweak Give Loot Interval")
            public static int babaYaga_tweakGiveLootTickInterval = 100;

            @Config.RangeInt(min = 1, max = 10000)
            @Config.Comment("Baba Yaga will give loot up until this amount of ticks, then they'll vanish")
            @Config.Name("Baba Yaga - Tweak Give Loot Lifespan")
            public static int babaYaga_tweakMaxGiveTicks = 600;

            @Config.Comment("If true, prevents Banshees from attacking other Banshees, making the execution of some " +
                    "rituals easier as they won't kill each other")
            @Config.Name("Banshee - Tweak Ingore Other Banshees")
            public static boolean banshee_tweakDoNotAttackOtherBanshees = false;

            @Config.Comment("If true, fixes the problem where Coven Witches require certain amount of items as a quest, but if" +
                    "the player holds more items than needed, the quest goes into negative item amount requirement")
            @Config.Name("Coven Witch - Fix Negative Request Amount")
            public static boolean covenWitch_fixNegativeRequestAmount = true;

            @Config.Comment("Maximum number of Coven Witches that a player can have in the coven. Default: 6, as in Witchery. " +
                    "Witches beyond the sixth are placed on outer rings when a circle summons the coven. WARN: the rites that " +
                    "require a full coven (Curse of the Wolf, Remove Vampirism) keep requiring 6 additional witches, so a " +
                    "value below 6 makes them impossible to perform. Checking that the value is correct for the modpack is " +
                    "up to the pack maker. Also, the range of a rite grows with the coven size, see 'Circle - Tweak Rite " +
                    "Range Per Witch'. Existing witches are never removed if the value is lowered")
            @Config.Name("Coven Witch - Tweak Max Coven Size")
            @Config.RangeInt(min = 1, max = 127)
            public static int covenWitch_tweakMaxCovenSize = 6;

            @Config.Comment("If true, W:C handles the quests of the Coven Witches: a witch chooses the quest among the ones that " +
                    "are offered at the size of the player's coven (level), with a weighted random choice, and only if the player " +
                    "meets the requirements of the quest. It also enables the quest events and the custom quests of the API. " +
                    "Without any script or addon, the quests are chosen as in Witchery (every quest, same chance, only if the " +
                    "player has an active familiar). If false, W:R handles the quests, and custom quests are not added")
            @Config.Name("Coven Witch - Tweak Dynamic Quests")
            public static boolean covenWitch_tweakQuestSystem = true;

            @Config.Comment("If true, when a witch joins the coven of a player, the other witches that offered a quest to that player " +
                    "(accepted or not) forget it, and the items they still needed: their next quest is chosen with the new size of " +
                    "the coven, as if the player had never talked to them. A player completes one quest at a time. Only the " +
                    "witches that are loaded are reset. Needs 'Coven Witch - Tweak Dynamic Quests'")
            @Config.Name("Coven Witch - Tweak Reset Quests When A Witch Joins")
            public static boolean covenWitch_tweakResetQuestsOnJoin = true;

            @Config.Comment("When the game mode is set to Peaceful, some quests cannot be completed. To avoid this, set this number to " +
                    "a value greater than zero, as it represents the number of times the quest can be re-rolled. More attempts means less performance, " +
                    "less attempts means that from time to time a Fight quest can happen in peaceful")
            @Config.Name("Coven Witch - Tweak Fight Quests Peaceful Rerolls")
            @Config.RangeInt(min = 0, max = 10)
            public static int covenWitch_tweakFightQuestsPeacefulRerolls = 0;

            @Config.Comment("Sets the total lifespan (in ticks) of a Duplicate entity (spawned by Duplication Grenades). " +
                    "Default Witchery is 200 ticks (10 seconds)")
            @Config.RangeInt(min = 1, max = 10000000)
            @Config.Name("Duplicate - Tweak Lifespan")
            public static int duplicate_tweakTickLifespan = 200;

            @Config.Comment("If true, fixes a freeze when the Broom breaks due to not dismounting passengers")
            @Config.Name("Enchanted Broom - Fix Freeze On Break")
            public static boolean enchantedBroom_fixFreezeOnBreak = true;

            @Config.Comment("If true, makes it so that when a Fairest is spawned, it always has a valid texture")
            @Config.Name("Fairest - Fix Broken Textures")
            public static boolean fairest_fixBrokenTextures = true;

            @Config.Comment("Sets the max number of trades the Goblin can have per level. On initial spawn, and when " +
                    "the player consumes all the Goblin trades, the Goblin will have this number of new merchant recipes")
            @Config.Name("Goblin - Max Trades Per Level")
            public static int goblin_maxTradesPerLevel = 1;

            @Config.Comment("If true, Goblin trades can be customized with CraftTweaker. False by default, because " +
                    "when enabled it completely wipes the Witchery goblin trade tables, and if new trades are not added " +
                    "with CrT, then Goblins won't show any trades")
            @Config.Name("Goblin - Tweak Custom Trades")
            public static boolean goblin_tweakCustomTrades = false;

            @Config.Comment("If true, Goblins no longer have to be in a Village in order to have trades. " +
                    "They spawn, they trade")
            @Config.Name("Goblin - Remove Village Requirement")
            public static boolean goblin_tweakRemoveTradingVillageRequirements = false;

            @Config.Comment("Tweak to modify the chance that the Hobgoblin has to find Koboldite Dust when mining " +
                    "with a mundane Pickaxe. Default 0.01 (1%)")
            @Config.Name("Goblin - Tweak Koboldite Initial Chance Any Pick")
            @Config.RangeDouble(min = 0.0, max = 1.0)
            public static double goblin_tweakKobolditeInitialChanceNoPick = 0.01;

            @Config.Comment("Tweak to modify the chance that the Hobgoblin has to find Koboldite Dust when mining " +
                    "with a Koboldite Pickaxe. Default 0.02 (2%)")
            @Config.Name("Goblin - Tweak Koboldite Initial Chance Koboldite Pick")
            @Config.RangeDouble(min = 0.0, max = 1.0)
            public static double goblin_tweakKobolditeInitialChancePick = 0.02;

            @Config.Comment("Tweak to modify the chance that the Hobgoblin has to find Koboldite Dust when mining " +
                    "with a Koboldite Pickaxe and the Goblin smelted ores. Default 0.05 (5%)")
            @Config.Name("Goblin - Tweak Koboldite Additional Chance Any Pick")
            @Config.RangeDouble(min = 0.0, max = 1.0)
            public static double goblin_tweakKobolditeAdditionalChanceNoPick = 0.05;

            @Config.Comment("Tweak to modify the chance that the Hobgoblin has to find Koboldite Dust when mining " +
                    "with a Koboldite Pickaxe and the Goblin smelted ores. Default 0.08 (8%)")
            @Config.Name("Goblin - Tweak Koboldite Additional Chance Koboldite Pick")
            @Config.RangeDouble(min = 0.0, max = 1.0)
            public static double goblin_tweakKobolditeAdditionalChancePick = 0.08;

            @Config.Comment("Tweak to modify the chance that the Hobgoblin has to smelt ores (and double them). Default 0.5 (50%)")
            @Config.Name("Goblin - Tweak Smelt Initial Chance")
            @Config.RangeDouble(min = 0.0, max = 1.0)
            public static double goblin_tweakSmeltingInitialChance = 0.5;

            @Config.Comment("Tweak to modify the additional chance that the Hobgoblin has to create an additional " +
                    "drop for a smelted ore. Default 0.25 (25%)")
            @Config.Name("Goblin - Tweak Smelt Additional Chance")
            @Config.RangeDouble(min = 0.0, max = 1.0)
            public static double goblin_tweakSmeltingAdditionalChance = 0.25;

            @Config.Comment("Fix players losing Cat familiars on World reload")
            @Config.Name("Cat Familiar - Fix Owner on World Reload")
            @Config.RequiresMcRestart
            public static boolean familiarCat_fixOwnerDisconnect = true;

            @Config.Comment("Fix players losing Owl familiars on World reload")
            @Config.Name("Owl Familiar - Fix Owner on World Reload")
            @Config.RequiresMcRestart
            public static boolean familiarOwl_fixOwnerDisconnect = true;

            @Config.Comment("Fix players losing Toad familiars on World reload")
            @Config.Name("Toad Familiar - Fix Owner on World Reload")
            @Config.RequiresMcRestart
            public static boolean familiarToad_fixOwnerDisconnect = true;

            @Config.Comment("If true, Infernal Imp won't consume shiny items when it is on cooldown. Otherwise, items " +
                    "given to it will be wasted, as they have no effect")
            @Config.Name("Flame Imp - Tweak Item Consumption On Cooldown")
            public static boolean flameImp_tweakItemConsumptionOnCooldown = true;

            @Config.Comment("If true, Infernal Imp shinies list can be customized with CraftTweaker. Default true, as it " +
                    "does not alter behaviour if not customized. Shinies are also ItemStacks instead of Items, thus " +
                    "they will respect metadata and NBT")
            @Config.Name("Flame Imp - Tweak Custom Shinies")
            public static boolean flameImp_tweakCustomShinies = true;

            @Config.Comment("If true, Infernal Imp gift list can be customized with CraftTweaker. Default true, as it " +
                    "does not alter behaviour if not customized")
            @Config.Name("Flame Imp - Tweak Custom Gifts")
            public static boolean flameImp_tweakCustomGifts = true;

            @Config.Comment("If true, when custom gifts are added by Crafttweaker, if a gift is not set in script it " +
                    "generates a random one from the loot table. If even the loot table generates no gift, behaviour is " +
                    "defined by flameinfernalImp_tweakCustomGiftFallback")
            @Config.Name("Flame Imp - Tweak Custom Extra Items")
            public static boolean flameImp_tweakCustomExtraItems = true;

            @Config.Comment("If true, when custom gifts are added by Crafttweaker, if a gift is not set in script nor " +
                    "in loot table, then fall back to the item that Witchery would have given. If false, the success " +
                    "message will be written in chat, but no items will be given")
            @Config.Name("Flame Imp - Tweak Custom Gifts Fallback")
            public static boolean flameinfernalImp_tweakCustomGiftFallback = true;

            @Config.RangeInt(min = 1, max = 24000)
            @Config.Comment("Sets the minimum amount of time (in ticks) before Infernal Imps will give another gift")
            @Config.Name("Flame Imp - Tweak Gift Delay")
            public static int flameImp_tweakGiftDelayTicks = 3600;

            @Config.Comment("If true, Lord of Torment won't teleport players to the Torment Dimension")
            @Config.Name("Lord of Torment - Tweak Disable Teleportation to Torment")
            public static boolean lordOfTorment_tweakDisableTeleportation = false;

            @Config.Comment("Fix a crash that happens when Ignianima spell is disabled and the player " +
                    "tries to deflect a EntitySpellEffect fired from the Lord of Torment that contains " +
                    "the disabled spell effect.")
            @Config.Name("Lord of Torment - Fix Projectile Deflect")
            public static boolean lordOfTorment_fixProjectileDeflect = true;

            @Config.Comment("If true, when interacting with Lilith with an Enchantable item they will act as if with an " +
                    "empty hand. Hint: it's possible to use a resource pack to change the message that lilith says to " +
                    "the player that right-clicks with an enchantable item, to avoid confusing players.")
            @Config.Name("Lilith - Tweak Disable Enchanting")
            public static boolean lilith_tweakDisableEnchanting = false;

            @Config.Comment("If true, Mandrakes (and the hurt sound of Mindrakes) use the sound of the original Witchery, which is " +
                    "the sound of a Ghast being hurt. W:R uses a different Ghast sound event, that no vanilla mob uses. " +
                    "Fixes the scream of the Mandrake")
            @Config.Name("Mandrake - Fix Scream Sound")
            public static boolean mandrake_fixScreamSound = true;

            @Config.Comment("If true, allows Owls to sit. (No visual change, but the owl won't follow the owner)")
            @Config.Name("Owl - Fix Sitting Behaviour")
            public static boolean owl_fixSitting = true;

            @Config.Comment("If true, Owls won't take items, except breeding items")
            @Config.Name("Owl - Tweak Disable Taking Items")
            public static boolean owl_tweakDisableTakeItems = true;

            @Config.Comment("If true, Owls' model will change slightly when sitting")
            @Config.Name("Owl - Tweak Sit Model Change")
            public static boolean owl_tweakSitModelChange = false;

            @Config.Comment("If true, Owl children will be smaller than adult counterparts")
            @Config.Name("Owl - Tweak Render Small Children")
            public static boolean owl_tweakRenderChildSmaller = false;

            @Config.Comment("Fixes the Spectral Familiar model after un-sitting the familiar")
            @Config.Name("Spectral Familiar - Fix Incorrect Model")
            public static boolean spectralFamiliar_fixIncorrectModel = true;

            @Config.Comment("Fixes the Spectral Familiar model after un-sitting the familiar")
            @Config.Name("Spectral Familiar - Fix Sniffing While Sitting")
            public static boolean spectralFamiliar_fixSniffingWhileSitting = true;

            @Config.Comment("Sets the custom scale for the Biggest size of the resizing potion")
            @Config.Name("Spectral Familiar - Tweak Enable Crafttweaker Compat")
            public static boolean spectralFamiliar_tweakEnableCrafttweakerCompat = true;

            @Config.Comment("Sets the max amount of times a Spectral Familiar can search before ")
            @Config.Name("Spectral Familiar - Tweak Max Searches")
            public static int spectralFamiliar_tweakMaxSearches = 5;

            @Config.Comment("Sets the probability of despawning the familiar when giving it an item " +
                    "to sniff. The item will still be consumed. Probabilities must be in range 0.0 (0%) " +
                    "to 1.0 (100%). If the length of this list is less than 'Spectral Familiar - Tweak Max " +
                    "Searches', the last probability will be used until max searches is reached.")
            @Config.Name("Spectral Familiar - Tweak Despawn Chances")
            public static double[] spectralFamiliar_tweakDespawnChances = new double[] { 0.0, 0.6, 0.75, 0.85, 0.95 };

            @Config.Comment("If true, Spectre Attributes will be modified according to this config file")
            @Config.Name("Spectre - Tweak Modify Attributes")
            public static boolean spectre_tweakAttributes = false;

            @Config.Comment("If true, Owl children will be smaller than adult counterparts")
            @Config.Name("Spectre - Tweak Attribute Follow range")
            public static float spectre_tweakFollowRange = 40.0f;

            @Config.Comment("If true, Owl children will be smaller than adult counterparts")
            @Config.Name("Spectre - Tweak Attribute Movement Speed")
            public static float spectre_tweakMovementSpeed = 0.4f;

            @Config.Comment("If true, Owl children will be smaller than adult counterparts")
            @Config.Name("Spectre - Tweak Attribute Attack Damage")
            public static float spectre_tweakAttackDamage = 4.0f;

            @Config.Comment("If true, Spectre will have a minimum lifetime, and won't despawn immediately")
            @Config.Name("Spectre - Tweak Delay Before Despawn")
            public static boolean spectre_tweakDelayBeforeDespawn = false;

            @Config.Comment("When the Spectre has no attack target (or the target died) the Spectre waits this amount " +
                    "of ticks before despawning")
            @Config.Name("Spectre - Tweak Tick Delay Before Despawn")
            public static int spectre_tweakDelayTicksBeforeDespawn = 60;

            @Config.Comment("Tweak the maximum lifespan (in ticks) of the Spectre")
            @Config.Name("Spectre - Tweak Max Lifetime")
            public static int spectre_tweakMaxLifetime = 600;

            @Config.Comment("If true, Treefyd will require to be given a Creeper Heart before they can be given a Demon " +
                    "Heart, which further improves their strength and health")
            @Config.Name("Treefyd - Tweak Overhaul Upgrades")
            public static boolean treefyd_tweakOverhaulUpgrades = false;

            @Config.Comment("Tweaks the speed of Treefyd when it's not boosted. Defaults to 0.25")
            @Config.Name("Treefyd - Tweak Speed Unboosted")
            @Config.RangeDouble()
            @Config.RequiresMcRestart
            public static double treefyd_tweakSpeedUnboosted = 0.25;

            @Config.Comment("Tweaks the health of Treefyd when it's not boosted. Defaults to 50.0")
            @Config.Name("Treefyd - Tweak Health Unboosted")
            @Config.RangeDouble()
            @Config.RequiresMcRestart
            public static double treefyd_tweakHealthUnboosted = 50.0;

            @Config.Comment("Tweaks the damage of Treefyd when it's not boosted. Defaults to 3.0")
            @Config.Name("Treefyd - Tweak Damage Unboosted")
            @Config.RangeDouble(min = 0.1, max = 100.0)
            @Config.RequiresMcRestart
            public static double treefyd_tweakDamageUnboosted = 3.0;

            @Config.Comment("Tweaks the health of Treefyd when given a Creeper Heart. Defaults to 100")
            @Config.Name("Treefyd - Tweak Health Creeper Heart")
            @Config.RangeDouble(min = 1, max = 1000)
            public static double treefyd_tweakHealthWithCreeperHeart = 100.0;

            @Config.Comment("Tweaks the damage of Treefyd when given a Creeper Heart. Defaults to 4.0")
            @Config.Name("Treefyd - Tweak Damage Creeper Heart")
            @Config.RangeDouble(min = 0.1, max = 100.0)
            public static double treefyd_tweakDamageWithCreeperHeart = 4.0;

            @Config.Comment("Tweaks the health of Treefyd when given a Demon Heart. Defaults to 150")
            @Config.Name("Treefyd - Tweak Health Demon Heart")
            @Config.RangeDouble(min = 1, max = 1000)
            public static double treefyd_tweakHealthWithDemonHeart = 150.0;

            @Config.Comment("Tweaks the damage of Treefyd when given a Demon Heart. Defaults to 5.0")
            @Config.Name("Treefyd - Tweak Damage Demon Heart")
            @Config.RangeDouble(min = 0.1, max = 100.0)
            public static double treefyd_tweakDamageWithDemonHeart = 5.0;

            @Config.Comment("If true, removes Witchery: Resurrected Back-ported AI for Villagers")
            @Config.Name("Villager - Tweak Remove Backported AI")
            @Config.RequiresMcRestart
            public static boolean villager_disableBackportedAI = false;

            @Config.Comment("If true, fixes the mount offset. OG Witchery and W:R use entity height * 0.6, but the Monkey " +
                    "may visually collide with the Entity. If tweak removes the '* 0.6', so that the Monkey is exactly " +
                    "above the carried entity")
            @Config.Name("Winged Monkey - Tweak Improve Mount Offset")
            public static boolean wingedMonkey_tweakEntityCarryMountOffset = false;

            @Config.Comment("If true, fixes the Vampire mobs never attacking villagers (and never feeding on them): they " +
                    "pick them as targets but have no melee attack AI, so they just wander around. This restores the melee " +
                    "attack of the original Witchery and removes a stray target AI that was in its place")
            @Config.Name("Vampire Mob - Fix AI")
            public static boolean vampireMob_fixAI = true;

            @Config.Comment("If true, Vampire mobs spawn the red particles of drinking blood (the same ones that spawn when a " +
                    "player drinks the blood of a villager) every time they hit a villager. Witchery only spawns them when " +
                    "the blood drain succeeds, which happens on one hit out of ten")
            @Config.Name("Vampire Mob - Tweak Blood Drink Particles")
            public static boolean vampireMob_tweakBloodDrinkParticles = true;

            @Config.Comment("Fixes a multitude of bugs related to the AI of Winged Monkey: Sitting behavior, Crash when " +
                    "interacted with some items, not carrying entities and players, not defending owners")
            @Config.Name("Winged Monkey - Fix AI")
            public static boolean wingedMonkey_fixAI = true;
        }

        public static class BookTweaks {

            @Config.Comment("If true, tries to fix the placement of the plant rendering in the Herbology Book")
            @Config.Name("Herbology Book - Fix Plant Rendering")
            public static boolean herbologyBook_fixPlantRendering = true;
        }

        public static class LootTweaks {

            @Config.Comment("Attack Bat will drop loot according to its Loot Table (witchery:entities/attack_bat)")
            @Config.Name("Attack Bat - Tweak Give Own Loot Table")
            public static boolean attackBat_tweakOwnLootTable = true;

            @Config.Comment("Baba Yaga will drop loot according to its Loot Table (witchery:entities/baba_yaga_death)")
            @Config.Name("Baba Yaga - Tweak Drop Loot by Table")
            public static boolean babaYaga_tweakLootTable = true;

            @Config.Comment("Baba Yaga will give loot to its owner based on a Loot Table (witchery:entities/baba_yaga_owner)")
            @Config.Name("Baba Yaga - Tweak Give By Loot Table")
            public static boolean babaYaga_tweakGiveDropLootTable = true;

            @Config.Comment("Banshee will give loot to its owner based on a Loot Table (witchery:entities/banshee)")
            @Config.Name("Banshee - Tweak Give Own Loot Table")
            public static boolean banshee_tweakLootTable = true;

            @Config.Comment("If true, Coven Witch will drop loot according to its own Loot Table, instead of " +
                    "Vanilla Witch loot table (witchery:entities/coven_witch). WARN: if true, loot added by other " +
                    "mods to vanilla Witch loot table, will not reflect on Coven Witches")
            @Config.Name("Coven Witch - Tweak Give Own Loot Table")
            public static boolean covenWitch_tweakOwnLootTable = true;

            @Config.Comment("If true, Demon will drop loot according to its Loot Table (witchery:entities/demon)")
            @Config.Name("Demon - Tweak Drop Loot by Table")
            public static boolean demon_tweakLootTable = true;

            @Config.Comment("If true, Duplicate will drop loot according to its Loot Table (witchery:entities/demon)")
            @Config.Name("Duplicate - Tweak Give Own Loot Table")
            public static boolean duplicate_tweakOwnLootTable = true;

            @Config.Comment("If true, Ent will drop loot according to its Loot Table (witchery:entities/ent)")
            @Config.Name("Ent - Tweak Drop Loot by Table")
            public static boolean ent_tweakLootTable = true;

            @Config.Comment("If true, Elle will drop loot according to its Loot Table (witchery:entities/elle)")
            @Config.Name("Elle - Tweak Drop Loot by Table")
            public static boolean elle_tweakLootTable = true;

            @Config.Comment("If true, Fairest will drop loot according to its Loot Table (witchery:entities/fairest)")
            @Config.Name("Fairest - Tweak Drop Loot by Table")
            public static boolean fairest_tweakLootTable = true;

            @Config.Comment("If true, Cat Familiar will drop loot according to its own Loot Table, instead of " +
                    "Vanilla Ocelot loot table (witchery:entities/coven_witch). WARN: if true, loot added by other " +
                    "mods to vanilla Ocelot loot table, will not reflect on Cat familiars")
            @Config.Name("Cat Familiar - Tweak Give Own Loot Table")
            public static boolean familiarCat_tweakOwnLootTable = true;

            @Config.Comment("If true, Imp will drop loot according to its Loot Table (witchery:entities/imp_death)")
            @Config.Name("Infernal Imp - Tweak Drop Loot By Table")
            public static boolean infernalImp_tweakLootTable = true;

            @Config.Comment("If true, Hobgoblins will drop loot according to its Loot Table (witchery:entities/hobgoblin)")
            @Config.Name("Hobgoblin - Tweak Own Loot By Table")
            public static boolean hobgoblin_tweakLootTable = true;

            @Config.Comment("If true, Death will drop loot according to its Loot Table (witchery:entities/death)")
            @Config.Name("Death - Tweak Drop Loot by Table")
            public static boolean death_tweakLootTable = true;

            @Config.Comment("If true, Goblin Gulg will drop loot according to its Loot Table (witchery:entities/goblin_gulg)")
            @Config.Name("Gulg - Tweak Drop Loot by Table")
            public static boolean goblinGulg_tweakLootTable = true;

            @Config.Comment("If true, Goblin Mog will drop loot according to its Loot Table (witchery:entities/goblin_mog)")
            @Config.Name("Mog - Tweak Drop Loot by Table")
            public static boolean goblinMog_tweakLootTable = true;

            @Config.Comment("If true, Shade of Leonard will drop loot according to its Loot Table (witchery:entities/leonard)")
            @Config.Name("Shade of Leonard - Tweak Drop Loot by Table")
            public static boolean leonard_tweakLootTable = true;

            @Config.Comment("If true, Lord of Torment will drop loot according to its Loot Table (witchery:entities/lord_of_torment)")
            @Config.Name("Lord of Torment - Tweak Drop Loot by Table")
            public static boolean lordOfTorment_tweakLootTable = true;

            @Config.Comment("If true, Lost Souls will drop loot according to its Loot Table (witchery:entities/lost_soul)")
            @Config.Name("Lost Soul - Tweak Drop Loot by Table")
            public static boolean lostSoul_tweakLootTable = true;

            @Config.Comment("If true, Mindrakes will drop loot according to its Loot Table (witchery:entities/mindrake)")
            @Config.Name("Mindrake - Tweak Drop Loot by Table")
            public static boolean mindrake_tweakLootTable = true;

            @Config.Comment("If true, Nightmare will drop loot according to its Loot Table (witchery:entities/nightmare)")
            @Config.Name("Nightmare - Tweak Drop Loot by Table")
            public static boolean nightmare_tweakLootTable = true;

            @Config.Comment("If true, Poltergeist will drop loot according to its Loot Table (witchery:entities/poltergeist)")
            @Config.Name("Poltergeist - Tweak Drop Loot by Table")
            public static boolean poltergeist_tweakLootTable = true;

            @Config.Comment("If true, Reflection will drop loot according to its Loot Table (witchery:entities/reflection)")
            @Config.Name("Reflection - Tweak Drop Loot by Table")
            public static boolean reflection_tweakLootTable = true;

            @Config.Comment("If true, Spectral Familiar will drop loot according to its Loot Table (witchery:entities/spectral_familiar)")
            @Config.Name("Spectral Familiar - Tweak Drop Loot by Table")
            public static boolean spectralFamiliar_tweakLootTable = true;

            @Config.Comment("If true, Spectre will drop loot according to its Loot Table (witchery:entities/spectre)")
            @Config.Name("Spectre - Tweak Drop Loot by Table")
            public static boolean spectre_tweakLootTable = true;

            @Config.Comment("If true, Spirit will drop loot according to its Loot Table (witchery:entities/spirit_default, spirit_village or spirit_guide depending on the Spirit type)")
            @Config.Name("Spirit - Tweak Drop Loot by Table")
            public static boolean spirit_tweakLootTable = true;

            @Config.Comment("If true, Treefyd will drop loot according to its Loot Table (witchery:entities/treefyd)")
            @Config.Name("Treefyd - Tweak Drop Loot by Table")
            public static boolean treefyd_tweakOwnLootTable = true;

            @Config.Comment("If true, Vampires will drop loot according to its Loot Table (witchery:entities/vampire)")
            @Config.Name("Vampire - Tweak Drop Loot by Table")
            public static boolean vampire_tweakLootTable = true;

            @Config.Comment("If true, Village Guards will drop loot according to its Loot Table (witchery:entities/village_guard)")
            @Config.Name("Village Guard - Tweak Drop Loot by Table")
            public static boolean villageGuard_tweakLootTable = true;

            @Config.Comment("If true, Werewolves will drop loot according to its Loot Table (witchery:entities/werewolf)")
            @Config.Name("Werewolf - Tweak Drop Loot by Table")
            public static boolean werewolf_tweakLootTable = true;

            @Config.Comment("If true, Winged Monkeys will drop loot according to its Loot Table (witchery:entities/winged_monkey)")
            @Config.Name("Winged Monkey - Tweak Drop Loot by Table")
            public static boolean wingedMonkey_tweakLootTable = true;

            @Config.Comment("If true, Witch Hunters will drop loot according to its Loot Table (witchery:entities/witch_hunter)")
            @Config.Name("Witch Hunter - Tweak Drop Loot by Table")
            public static boolean witchHunter_tweakLootTable = true;
        }

        public static class DimensionTweaks {

            @Config.Comment("Fixes endless Nightmares spawning around players in Spirit World")
            @Config.Name("Spirit World - Fix Endless Nightmare Spawning")
            public static boolean spiritWorld_fixNightmareSpawning = true;

            @Config.Comment("Tweaks the maximum amount of Nightmares that can spawn around a player in the Spirit World. " +
                    "The cap is computed per-player, so more players will actually make the cap increase proportionally." +
                    "NOTE: requires spiritWorld_fixNightmareSpawning set to true, otherwise this does nothing")
            @Config.Name("Spirit World - Tweak Nightmare Spawn Cap")
            @Config.RangeInt(min = 0, max = 20)
            public static int spiritWorld_tweakNightmareSpawnCap = 1;

            @Config.Comment("By default, Witchery won't spawn Nightmares if the player has killed one recently. This " +
                    "tweak allows customizing such delay, expressed in ticks. Default value is 600 ticks")
            @Config.Name("Spirit World - Tweak Nightmare Spawn Cooldown")
            @Config.RangeInt(min = 0, max = 6000)
            public static int spiritWorld_tweakNightmareSpawnCooldown = 600;

            @Config.Comment("If true, the items in the extra inventory slots that other mods add to the player (Baubles, Bring Me The Rings " +
                    "through it, and Cosmetic Armor Reworked) are treated like the rest of the inventory when crossing the Spirit World barrier: the ones that are not allowed " +
                    "to cross (see the CraftTweaker lists mods.smokeythebandicoot.witcherycompanion.SpiritWorld) are stored and given back when " +
                    "the player comes back. If false, items in those slots always cross, as in Witchery")
            @Config.Name("Spirit World - Tweak Extra Slots Follow Transfer Lists")
            public static boolean spiritWorld_tweakExtraSlotsFollowTransferLists = false;

            @Config.Comment("If true, every Spirit World crossing writes in the log whether the extra slots tweak is enabled, which extra slot " +
                    "providers (Baubles, Cosmetic Armor...) are registered and which items are stored and given back. Very verbose: use it " +
                    "only to investigate a problem")
            @Config.Name("Spirit World - Debug Transfer")
            public static boolean spiritWorld_debugTransfer = false;

            @Config.Comment("Sets the dimension ID for the Spirit World dimension")
            @Config.Name("Spirit World - Tweak Dimension ID")
            @Config.RequiresMcRestart
            public static int spiritWorld_tweakID = 11;

            @Config.Comment("Sets the dimension ID for the Torment dimension")
            @Config.Name("Torment - Tweak Dimension ID")
            @Config.RequiresMcRestart
            public static int torment_tweakID = 12;

            @Config.Comment("If true, nothing can send players to the Torment dimension: not the Lord of Torment, " +
                    "nor the Torment Portal, nor the Tormentum spell symbol. Players that are already in the Torment " +
                    "dimension can still leave it. 'Lord of Torment - Tweak Disable Teleportation to Torment' only " +
                    "covers the Lord of Torment\n. NOTE: if this option is enabled, the 'Lord of Torment - " +
                    "Tweak Disable Teleportation to Torment' option is ignored, and player won't be teleported to Torment")
            @Config.Name("Torment - Tweak Disable Teleportation to Torment (All Sources)")
            public static boolean torment_tweakDisableTeleportation = false;

            @Config.Comment("Sets the dimension ID for the Mirror dimension")
            @Config.Name("Mirror - Tweak Dimension ID")
            @Config.RequiresMcRestart
            public static int mirror_tweakID = 13;

            @Config.Comment("Specify a list of Dimension IDs where circle magic (rituals started from Circle Glyphs) is " +
                    "disabled, like Witchery already does for the Spirit World. Players get the same 'circle magic is being " +
                    "nullified' message. Rituals that are already active can still be deactivated. An empty list " +
                    "disables this feature\n. NOTE: Dimensions added by Mystcraft Ages get a different ID every time, so " +
                    "they can't be listed: use the 'Circle Magic - Tweak Dimension List Is Whitelist' option for them")
            @Config.Name("Circle Magic - Tweak Dimension List")
            public static int[] circleMagic_tweakDimensionList = new int[] { };

            @Config.Comment("If true, 'Circle Magic - Tweak Dimension List' becomes a whitelist: circle magic only works " +
                    "in the listed Dimensions, and is disabled in all the others (Mystcraft Ages included). For example, " +
                    "set the list to 0 (Overworld) to only allow circle magic in the Overworld. NOTE: if the list is " +
                    "empty this option does nothing, so circle magic is never disabled everywhere by mistake")
            @Config.Name("Circle Magic - Tweak Dimension List Is Whitelist")
            public static boolean circleMagic_tweakDimensionListIsWhitelist = false;


        }

        public static class TransformationTweaks {

            @Config.Comment("If true, fixes default step height for when the player has no active transformations. Default " +
                    "step height is 0.6 for all entities, including players, but Witchery sets it to 0.5. Enable this to set " +
                    "it back to 0.6.")
            @Config.Name("No Form - Fix Default Step Height")
            public static boolean noForm_fixDefaultStepHeight = true;

            @Config.Comment("If true, Vampires lose all their hunger bar when they eat food, like in the original Witchery. " +
                    "In W:R this check is broken: it runs before the food is eaten and never sees the hunger increase")
            @Config.Name("Vampire - Fix Eating Normal Food")
            public static boolean vampire_fixFoodDrain = true;

            @Config.Comment("If true, the creatures that a Vampire can drink blood from are decided by the Vampire Blood API, \n" +
                    "instead of W:R hardcoded check (any animal). Creatures can be added or removed with the option \n" +
                    "'Vampire - Tweak Blood Sources' or with CraftTweaker. With default settings, the behaviour is the same as W:R. \n" +
                    "NOTE: Villagers, Village Guards and Players are not affected, their blood is handled by W:R")
            @Config.Name("Vampire - Tweak Custom Blood Sources")
            public static boolean vampire_tweakCustomBloodSources = true;

            @Config.Comment("If true (W:R behaviour), every animal is a blood source for a Vampire, together with the creatures \n" +
                    "listed in 'Vampire - Tweak Blood Sources' or added with CraftTweaker. If false, only the creatures that are \n" +
                    "explicitly added (by name, by mod or with CraftTweaker) can be drunk from. Requires 'Vampire - Tweak Custom Blood Sources'")
            @Config.Name("Vampire - Tweak All Animals Are Blood Sources")
            public static boolean vampire_tweakAnimalsAreBloodSources = true;

            @Config.Comment("List of creatures that a Vampire can drink blood from, on top of W:R animals (unless disabled with 'Vampire - Tweak All Animals Are Blood Sources'). One per line, as: \n" +
                    "modid:entity;amount;maxFillPercent;damage \n" +
                    "- 'modid:entity' is the registry name of the creature (use 'modid:*' for all the creatures of a mod). \n" +
                    "- 'amount' (default 2) is the blood restored by each drink. 0 or less means the creature can NOT be drunk from, \n" +
                    "even if it is an animal (for example 'minecraft:wolf;0'). \n" +
                    "- 'maxFillPercent' (default 25) is the percentage (1-100) of max blood that drinking this creature can fill up to. \n" +
                    "- 'damage' (default 1.0) is the magic damage dealt to the creature by each drink. \n" +
                    "Only the first field is required. Examples: 'minecraft:zombie', 'twilightforest:*;4;50', 'minecraft:cow;6;25;0'. \n" +
                    "Entries from CraftTweaker scripts have priority over these. Requires 'Vampire - Tweak Custom Blood Sources'")
            @Config.Name("Vampire - Tweak Blood Sources")
            public static String[] vampire_tweakBloodSources = new String[] { };

            @Config.Comment("Specify a list of Dimension IDs that have to be considered always-night")
            @Config.Name("Vampire - Tweak Always Night Dimension")
            public static int[] vampire_alwaysNightDimensions = new int[] { };

            @Config.Comment("If true, Vampire Abilities are no longer selected by Mouse Wheel, but by Hotkey.\n" +
                    "This allows better compat with mods and allows for integrations such as Mine-Menu")
            @Config.Name("Vampire - Overhaul Ability Selection")
            @Config.RequiresMcRestart
            public static boolean vampire_tweakOverhaulAbilitiesKeybind = false;

            @Config.Comment("If true, a level 6 or higher werewolf without a Moon Charm will transform into WOLFMAN form instead " +
                    "of WOLF form. Lesser levels will transform into WOLF form regardless")
            @Config.Name("Werewolf - Tweak Transform to Wolfman")
            public static boolean werewolf_tweakTransformToWolfman = false;

            @Config.Comment("If greater than zero, Werewolves that happen to be in armor cursed by Curse of Binding will receive " +
                    "this much amount of (magic) damage every 2 seconds, and they won't be able to drop armor. Use in combination with " +
                    "'Ill Fitting - Tweak Min Strength Curse Of Binding Unequip' to offer an escape other than death." +
                    "WARNING: having this and gamerule keepInventory enabled might lead to death loops.")
            @Config.Name("Werewolf - Tweak Damage In Cursed Armor")
            public static float werewolf_tweakDamageInBindingCurseArmor = 0.0f;

            @Config.Comment("Specify a list of Dimension IDs that have to be considered always full-moon. " +
                    "Useful for Space mods that add Moon, or Dimension mods like Twilight Forest and The Midnight")
            @Config.Name("Werewolf - Tweak Always Transform Dimension")
            public static int[] werewolf_alwaysFullMoonDimensions = new int[] { };

            @Config.Comment("Specify a list of Dimension IDs where werewolves can never transform." +
                    "Useful for Space mods that add planets far away from the Overworld / Moon")
            @Config.Name("Werewolf - Tweak Never Transform Dimension")
            public static int[] werewolf_neverFullMoonDimensions = new int[] { };

        }

        public static class WorldGenTweaks {

            @Config.Comment("If true, fixes a crash that happens while trying to generate an Item Frame entity " +
                    "with a book inside in the Witchery village piece")
            @Config.Name("Item Frame - Fix Crash While Generating Book In Village")
            public static boolean frameWithBook_fixCrashOnVillageGen = true;

            @Config.Comment("If true, fixes an Out of Memory crash when Cubic Chunks is installed")
            @Config.Name("Chunk Points of Interest - Fix Crash with Cubic Chunks")
            public static boolean chunkPOI_fixCubicChunksIncompat = true;

        }
    }

    public static class IntegrationConfigurations {

        @Config.Comment("Configuration related to Baubles integration")
        @Config.Name("Baubles Integration - Configuration")
        public static BaublesIntegration baublesIntegrationConfig;

        @Config.Comment("Configuration related to CraftTweaker integration")
        @Config.Name("CraftTweaker Integration - Configuration")
        public static CraftTweakerIntegration crafttweakerIntegrationConfig;

        @Config.Comment("Configuration related to Just Enough Resources integration")
        @Config.Name("JER Integration - Configuration")
        public static JerIntegration jerIntegrationConfig;

        @Config.Comment("Configuration related to Just Enough Items integration")
        @Config.Name("JEI Integration - Configuration")
        public static JeiIntegration jeiIntegrationConfig;

        @Config.Comment("Configuration related to Morph integration")
        @Config.Name("Morph Integration - Configuration")
        public static MorphIntegration morphIntegrationConfig;

        @Config.Comment("Configuration related to Quark integration")
        @Config.Name("Quark Integration - Configuration")
        public static QuarkIntegration quarkIntegrationConfig;

        @Config.Comment("Configuration related to Patchouli integration")
        @Config.Name("Patchouli Integration - Configuration")
        public static PatchouliIntegration patchouliIntegrationConfig;

        @Config.Comment("Configuration related to The One Probe integration")
        @Config.Name("TOP Integration - Configuration")
        public static TopIntegration TOPIntegrationConfig;

        @Config.Comment("Configuration related to Thaumcraft integration")
        @Config.Name("Thaumcraft Integration - Configuration")
        public static ThaumcraftIntegration ThaumcraftIntegrationConfig;


        public static class BaublesIntegration {

            @Config.Comment("Fixes a crash when Baubles is installed and Botania is not, the player is a Vampire and dies")
            @Config.Name("Botania Integration - Fix Crash On Vampire Death")
            @Config.RequiresMcRestart
            public static boolean fixCrashOnVampireDeath = true;

            @Config.Comment("If true, the button that opens the Baubles inventory is always shown in the player inventory, also in the Spirit World, " +
                    "where Witchery removes it together with the other buttons of the screen (like the recipe book one)")
            @Config.Name("Baubles Integration - Tweak Show Baubles Button In Spirit World")
            public static boolean tweakShowBaublesButtonInSpiritWorld = false;

        }

        public static class CraftTweakerIntegration {

            @Config.Comment("If true enables CraftTweaker integration for PolynesiaCharm (Animal trades). Alters default trades")
            @Config.Name("CraftTweaker Integration - Enable Polynesia Charm")
            @Config.RequiresMcRestart
            public static boolean enablePolynesiaCharm = true;

            @Config.Comment("If true enables CraftTweaker integration for Custom Rites: rites defined in scripts with " +
                    "mods.smokeythebandicoot.witcherycompanion.CustomRite, with their effect written in ZenScript")
            @Config.Name("CraftTweaker Integration - Enable Custom Rites")
            @Config.RequiresMcRestart
            public static boolean enableCustomRites = true;

            @Config.Comment("If true enables CraftTweaker integration for the quests of the Coven Witches: custom quests with " +
                    "their logic written in ZenScript, and the levels, weights and requirements of every quest, with " +
                    "mods.smokeythebandicoot.witcherycompanion.CovenQuests. Needs 'Coven Witch - Tweak Dynamic Quests'")
            @Config.Name("CraftTweaker Integration - Enable Coven Quests")
            @Config.RequiresMcRestart
            public static boolean enableCovenQuests = true;

            @Config.Comment("If true, Custom Rites write diagnostic lines in the log: which ingredient every sacrifice " +
                    "uses when a custom rite starts, and the result of every item test. Very verbose: use it only to " +
                    "investigate a problem")
            @Config.Name("CraftTweaker Integration - Debug Custom Rites")
            public static boolean debugCustomRites = false;

        }

        public static class JerIntegration {

            @Config.Comment("Master switch for all JER integrations")
            @Config.Name("JER Integration - Enabled")
            public static boolean enableJerIntegration = true;
        }

        public static class JeiIntegration {

            @Config.Comment("Fixes JEI force reloading on world load or dimension change, causing the game to hang " +
                    "and breaking other mods interacting with JEI (e.g. Calculator & Groovyscript)")
            @Config.Name("JEI Integration - Fix JEI Force Reloading")
            @Config.RequiresMcRestart
            public static boolean fixJeiForceReloading = true;

            @Config.Comment("If true, enables Altar JEI Integration")
            @Config.Name("JEI Integration - Altar")
            public static boolean enableJeiAltar = true;

            @Config.Comment("If true, enables Bark Belt JEI Integration")
            @Config.Name("JEI Integration - Enable Bark Belt")
            public static boolean enableJeiBarkBelt = true;

            @Config.Comment("If true, enables Goblin Trade JEI Integration")
            @Config.Name("JEI Integration - Enable Goblin Trades")
            @Config.RequiresMcRestart
            public static boolean enableJeiGoblinTrades = true;

            @Config.Comment("If true, enables Imp Gifts JEI Integration")
            @Config.Name("JEI Integration - Enable Imp Gifts")
            @Config.RequiresMcRestart
            public static boolean enableJeiImpGifts = true;

            @Config.Comment("If true, enables Imp Shinies JEI Integration")
            @Config.Name("JEI Integration - Enable Imp Shinies")
            public static boolean enableJeiImpShinies = true;

            @Config.Comment("If true, enables Mirror JEI Integration")
            @Config.Name("JEI Integration - Enable Mirror Integration")
            public static boolean enableJeiMirror = true;

            @Config.Comment("If true, enables Mutandis (on Blocks) JEI Integration")
            @Config.Name("JEI Integration - Enable Mutandis-on-Block Integration")
            public static boolean enableJeiMutandisBlock = true;

            @Config.Comment("If true, enables Mutandis (on Plants) JEI Integration")
            @Config.Name("JEI Integration - Enable Mutandis-on-Plant Integration")
            public static boolean enableJeiMutandisPlant = true;

            @Config.Comment("If true, enables Sun Collector JEI Integration")
            @Config.Name("JEI Integration - Enable Sun Collector")
            public static boolean enableJeiSunCollector = true;

        }

        public static class QuarkIntegration {

            @Config.Comment("If true, fixes Mandrakes not spawning when Quark right-click harvest feature is enabled")
            @Config.Name("Quark Integration - Fix Mandrakes Right-click Harvest")
            public static boolean fixMandrakesRightClickHarvest = true;

            @Config.Comment("If true, fixes Quark opening the other half of Rowan Double Doors when the Player does not have the key. " +
                    "A Player that has the key of only one of the two doors will still open both")
            @Config.Name("Quark Integration - Fix Rowan Doors Double Door Opening")
            public static boolean fixRowanDoorsDoubleDoorOpening = true;
        }

        public static class MorphIntegration {

            @Config.Comment("If true, fixes an entity size desync between client and server when a morphed player " +
                    "changes dimension")
            @Config.Name("Morph Integration - Fix Entity Size On Dimension Change")
            public static boolean fixSizeDesyncOnDimChange = true;
        }

        public static class TopIntegration {

            @Config.Comment("Master switch for all TOP integrations")
            @Config.Name("TOP Integration - Enabled")
            public static boolean enableTopIntegration = true;

            @Config.Comment("Integration")
            @Config.Name("TOP Integration - Altar")
            public static EProbeElementIntegrationConfig altar = EProbeElementIntegrationConfig.DEFAULT;

            @Config.Comment("If true, enables TOP integration for Witch's Cauldron")
            @Config.Name("TOP Integration - Witch's Cauldron")
            public static EProbeElementIntegrationConfig cauldron = EProbeElementIntegrationConfig.DEFAULT;

            @Config.Comment("If true, enables TOP integration for Crystal Ball")
            @Config.Name("TOP Integration - Crystal Ball")
            public static EProbeElementIntegrationConfig crystalBall = EProbeElementIntegrationConfig.DEFAULT;

            @Config.Comment("If true, enables TOP integration for Grassper")
            @Config.Name("TOP Integration - Grassper")
            public static EProbeElementIntegrationConfig grassper = EProbeElementIntegrationConfig.DEFAULT;

            @Config.Comment("If true, enables TOP integration for Kettle")
            @Config.Name("TOP Integration - Kettle")
            public static EProbeElementIntegrationConfig kettle = EProbeElementIntegrationConfig.DEFAULT;

            @Config.Comment("If true, enables TOP integration for Statue of Hobgoblin Patron")
            @Config.Name("TOP Integration - Statue of Hobgoblin Patron")
            public static EProbeElementIntegrationConfig statueOfHobgoblinPatron = EProbeElementIntegrationConfig.DEFAULT;

            @Config.Comment("If true, enables TOP integration for Sun Collector")
            @Config.Name("TOP Integration - Sun Collector")
            public static EProbeElementIntegrationConfig sunCollector = EProbeElementIntegrationConfig.DEFAULT;

            @Config.Comment("If true, enables TOP integration for Hobgoblin")
            @Config.Name("TOP Integration - Hobgoblin")
            public static EProbeElementIntegrationConfig goblin = EProbeElementIntegrationConfig.DEFAULT;

            @Config.Comment("If true, enables TOP integration for Flame Imp")
            @Config.Name("TOP Integration - Flame Imp")
            public static EProbeElementIntegrationConfig imp = EProbeElementIntegrationConfig.DEFAULT;

            @Config.Comment("If true, enables TOP integration for Treefyd")
            @Config.Name("TOP Integration - Treefyd")
            public static EProbeElementIntegrationConfig treefyd = EProbeElementIntegrationConfig.DEFAULT;

            @Config.Comment("If true, enables TOP integration for Silver Vat")
            @Config.Name("TOP Integration - Silver Vat")
            public static EProbeElementIntegrationConfig silverVat = EProbeElementIntegrationConfig.DEFAULT;

            @Config.Comment("If true, enables TOP integration for Spectral Familiar")
            @Config.Name("TOP Integration - Spectral Familiar")
            public static EProbeElementIntegrationConfig spectralFamiliar = EProbeElementIntegrationConfig.DEFAULT;

            @Config.Comment("If true, enables TOP integration for Spectre")
            @Config.Name("TOP Integration - Spectre")
            public static EProbeElementIntegrationConfig spectre = EProbeElementIntegrationConfig.DEFAULT;

            public enum EProbeElementIntegrationConfig {
                // Only enable basic information
                BASIC_ONLY,

                // Basic information will always be available, extended info only with extended probe
                DEFAULT,

                // All information will always be available
                ALL_BASIC,

                // Integration is disabled
                DISABLED,
            }

        }

        public static class ThaumcraftIntegration {

            @Config.Comment("Master switch for all Thaumcraft integrations")
            @Config.Name("Thaumcraft Integration - Enabled")
            public static boolean enableThaumcraftIntegration = true;

        }

        public static class PatchouliIntegration {

            public static Flags flags;

            public static class Flags {

                @Config.Comment("If true, shows a page in the Altar section detailing the effects of the Infinity Egg (Creative Item)")
                @Config.Name("Altar - Show Infinity Booster")
                public static boolean altar_enableInfinity = false;

                @Config.Comment("If true, shows a page describing the Bottle of Warm Blood. Non-craftable item")
                @Config.Name("Artifacts - Enable Bottle of Warm Blood")
                public static boolean artifacts_enableBottleWarmBlood = false;

                @Config.Comment("If true, shows a page describing the Bottle of Lilith's Blood. Non-craftable item")
                @Config.Name("Artifacts - Enable Lilith's Blood")
                public static boolean artifacts_enableLilithsBlood = false;

                @Config.Comment("If true, shows a page describing the workings of the Silver Vat")
                @Config.Name("Artifacts - Enable Silver Vat")
                public static boolean artifacts_enableSilverVat = false;

                @Config.Comment("If true, shows more info for Bottling Skill and Expertise")
                @Config.Name("Brewing - Expertise Extension")
                public static boolean brewing_enableExpertiseExtension = false;

                @Config.Comment("If true, shows ritual details in the Brew book")
                @Config.Name("Brewing - Ritual Details Extension")
                public static boolean brewing_enableRitualsExtension = false;

                @Config.Comment("If true, shows which Capacity ingredients also remove ceiling, allowing for more powerful potions")
                @Config.Name("Brewing - Reveal Remove Ceiling")
                public static boolean brewing_revealRemoveCeiling = false; // Not a flag, used by CauldronCapacityProcessor

                @Config.Comment("If true, shows how much power a Cauldron recipe requires")
                @Config.Name("Brewing - Show Required Power")
                public static boolean brewing_showRequiredPower = false;

                @Config.Comment("If true, shows more information about Instant, Liquid and Gas dispersals, as Witchery does for Triggered dispersal")
                @Config.Name("Brewing - Dispersal Details Extension")
                public static boolean brewing_extendedDispersal = false;

                @Config.Comment("If true, shows an additional page for Inferno Brew Effect detailing how to summon a Demon")
                @Config.Name("Brew Effects - Inferno Details Extension")
                public static boolean brewEffects_infernoExtendedDetails = false;

                @Config.Comment("If true, the Blight effect will show in the Brew Effects List")
                @Config.Name("Brew Effects - Show Blight")
                public static boolean brewEffects_showBlight = false;

                @Config.Comment("If true, the Floating effect will show in the Brew Effects List")
                @Config.Name("Brew Effects - Show Floating")
                public static boolean brewEffects_showFloating = false;

                @Config.Comment("If true, the Healing effect will show in the Brew Effects List")
                @Config.Name("Brew Effects - Show Healing")
                public static boolean brewEffects_showHealing = false;

                @Config.Comment("If true, the Lava Hold effect will show in the Brew Effects List")
                @Config.Name("Brew Effects - Show Lava Hold")
                public static boolean brewEffects_showLavaHold = false;

                @Config.Comment("If true, the Decanting effect will show in the Brew Effects List")
                @Config.Name("Brew Effects - Show Decanting")
                public static boolean brewEffects_showDecanting = false;

                @Config.Comment("If true, the Raise Land effect will show in the Brew Effects List")
                @Config.Name("Brew Effects - Show Raise Land")
                public static boolean brewEffects_showRaiseLand = false;

                @Config.Comment("If true, the Repell Attacker effect will show in the Brew Effects List")
                @Config.Name("Brew Effects - Show Repell Attacker")
                public static boolean brewEffects_showRepellAttacker = false;

                @Config.Comment("If true, the Weaken Vampires effect will show in the Brew Effects List")
                @Config.Name("Brew Effects - Show Weaken Vampires")
                public static boolean brewEffects_showWeakenVampires = false;

                @Config.Comment("If true, shows an additional page for the Rite of Shifting Seasons listing the Foci")
                @Config.Name("Circle Magic - Show Shifting Sesons Foci")
                public static boolean circleMagic_showShiftingSeasonsFoci = false;

                @Config.Comment("If true, adds a few more pages about how Brazier works")
                @Config.Name("Conjuring - Enable Extended Intro")
                public static boolean conjuring_enableExtendedIntro = false;

                @Config.Comment("Some Brazier Summoning Recipes can summon an extra entity. Set this to true to show this info in the manual")
                @Config.Name("Conjuring - Show Extra Entity")
                public static boolean conjuring_showExtraEntity = false;

                @Config.Comment("If true, adds a few pages explaining what blocks are ideal to be bound to spectral entities and their recipes")
                @Config.Name("Fetish - Details Extension")
                public static boolean conjuring_enableFetishExtension = false;

                @Config.Comment("If true, adds some pages that vaguely explain the predictions that the Crystal Ball might foresee")
                @Config.Name("Constructs - Show Crystal Ball Predictions")
                public static boolean constructs_revealCrystalBallPredictions = false;

                @Config.Comment("If true, adds a new entry that explains Fume Funnels and their role in upgrading the Witches' Oven")
                @Config.Name("Fumes - Explain Funnels")
                public static boolean fumes_enableFunnels = false;

                @Config.Comment("If true, adds an entry to the Observations chapter, adding new lore to the Werewolf transformation in a similar way " +
                        "to how Witchery does for Vampirism (in Observations of an Immortal). Content is original.")
                @Config.Name("Observations - Add Observations of a Lycanthrope")
                public static boolean observations_enableLycanthropyLore = false;

                @Config.Comment("If true, adds an entry to the Lycanthropy section in Observations chapter, with an introduction on lycanthropy in general.")
                @Config.Name("Observations - Add Lycanthropy Intro")
                public static boolean observations_enableLycanthropyIntro = false;

                @Config.Comment("If true, adds an entry to the Observations chapter, documenting the progression of becoming a werewolf. Each page will be " +
                        "unlocked after reaching a higher level in lycanthropy.")
                @Config.Name("Observations - Add Lycanthropy Progress")
                public static boolean observations_enableLycanthropyProgress = false;

                @Config.Comment("If true, adds an entry to the Vampirism section in Observations chapter, with an introduction on vampirism in general.")
                @Config.Name("Observations - Add Vampirism Intro")
                public static boolean observations_enableVampirismIntro = false;

                @Config.Comment("If true, adds an entry to the Observations chapter, documenting the progression of becoming a vampire. Each page will be " +
                        "unlocked after reaching a higher level in vampirism.")
                @Config.Name("Observations - Add Vampirism Progress")
                public static boolean observations_enableVampirismProgress = false;

                @Config.Comment("If true, adds an entry to the Resources section, describing Silver Deposits.")
                @Config.Name("Resources - Enable Silver Deposits")
                public static boolean resources_enableSilverDeposits = false;

                @Config.Comment("If true, adds a page regarding the Statue of The Goddess. Being considered an almost-creative item, some pack makers " +
                        "might want to disable its recipe or hide it altogether. Keep this flag to false if it's the case.")
                @Config.Name("Statues - Show Statue of The Goddess")
                public static boolean statues_showGoddess = false;

                @Config.Comment("If true, adds a page regarding the Statue of Broken Curses. Being considered an almost-creative item, some pack makers " +
                        "might want to disable its recipe or hide it altogether. Keep this flag to false if it's the case.")
                @Config.Name("Statues - Show Statue of Broken Curses")
                public static boolean statues_showBrokenCurses = false;

                @Config.Comment("If true, adds a page regarding the Statue of Occluded Summons. Being considered an almost-creative item, some pack makers " +
                        "might want to disable its recipe or hide it altogether. Keep this flag to false if it's the case.")
                @Config.Name("Statues - Show Statue of Broken Curses")
                public static boolean statues_showOccludedSummons = false;

                @Config.Comment("If true, shows more information about how to get into symbology and how it works in general")
                @Config.Name("Symbology - Extended Intro")
                public static boolean symbology_enableExtendedIntro = false;

                @Config.Comment("If true, shows the drawn symbol inside the book pages")
                @Config.Name("Symbology - Stroke Visualization")
                public static boolean symbology_enableStrokeVisualization = false;

                @Config.Comment("If true, shows a small text indicating that the spell is secret")
                @Config.Name("Symbology - Show Secret")
                public static boolean symbology_showSecret = false;

                @Config.Comment("If true, shows a small text indicating that the spell requires knowledge")
                @Config.Name("Symbology - Show Knowledge")
                public static boolean symbology_showKnowledge = false;

            }

            @Config.RequiresWorldRestart
            @Config.Comment("Defines the rules for which secret Witchery content is shown in the Patchouli book.\n" +
                    "ALWAYS_SHOW -> Secret content is always shown in the book.\n" +
                    "PROGRESS (default) -> Secret content is locked behind advancements. Players will discover the " +
                    "secret by themselves, gaining the advancement and permanently revealing the knowledge in the book.\n" +
                    "DISABLED -> Secret content is always hidden.")
            @Config.Name("Patchouli Integration - Secret Policy")
            public static EPatchouliSecretPolicy common_showSecretsPolicy = EPatchouliSecretPolicy.PROGRESS;

            @Config.RequiresWorldRestart
            @Config.Comment("Defines the stretegy used to hide secret elements.\n" +
                    "OBFUSCATE (default) -> Text will be obfuscated (unreadable), Items will show question marks, etc. " +
                    "Players will know that a secret is there, but pages will never be empty.\n" +
                    "INVISIBLE -> Hidden itemelements will not show. If all elements of a page are secret (a recipe page " +
                    "for a secret recipe, for example) the page will simply be white")
            @Config.Name("Patchouli Integration - Obfuscation Strategy")
            public static EPatchouliObfuscationStrategy common_obfuscationStrategy = EPatchouliObfuscationStrategy.OBFUSCATE;

            @Config.RequiresMcRestart
            @Config.Comment("[WIP] If true, WitcheryCompanion will replace the Witchery mechanic of crafting Torn Pages with " +
                    "the Observations of an Immortal book with its own, including it in the Patchouli Guide. Torn Page " +
                    "will be replaced with a new, transparent-to-players item (and compatible with old worlds) that can " +
                    "be right-clicked to add a new page to the Observations section of the Patchouli guide. Can still be " +
                    "combined with Witchery Observations book. If false, this section will be hidden altogether and old " +
                    "mechanic will still work.")
            @Config.Name("Patchouli Integration - Revamp Vampire Book")
            public static boolean common_replaceImmortalsBook = false;

            @Config.Comment("If true, Torn Pages will only have a chance of unlocking new knowledge, as it may contain " +
                    "duplicate pages. Pages will always be unlocked sequentially, but later pages will be increasingly harder " +
                    "to unlock")
            @Config.Name("Patchouli Integration - Harder Immortal Pages")
            public static boolean common_harderImmortalPages = false;

            public enum EPatchouliSecretPolicy {
                ALWAYS_SHOW,
                PROGRESS,
                DISABLED
            }

            public enum EPatchouliObfuscationStrategy {
                OBFUSCATE,
                INVISIBLE
            }

            public static void reloadPatchouliFlags() {
                // This method maps each flag's ID to the corresponding config value
                // PatchouliApiIntegration is responsible for:
                // - prefixing the flag ids with the namespace
                // - checking if Patchouli is loaded before making calls to the API
                // - reloading book contents once only, after all flags are set
                HashMap<String, Boolean> flags = new HashMap<>();

                // Companion Flags
                flags.put("altar/show_infinity", Flags.altar_enableInfinity);
                flags.put("artifacts/devices/enable_silver_vat", Flags.artifacts_enableSilverVat);
                flags.put("artifacts/misc/enable_bottle_warm_blood", Flags.artifacts_enableBottleWarmBlood);
                flags.put("artifacts/misc/enable_bottle_lilith_blood", Flags.artifacts_enableLilithsBlood);
                flags.put("brewing/expertise", Flags.brewing_enableExpertiseExtension);
                flags.put("brewing/extended_dispersal", Flags.brewing_extendedDispersal);
                flags.put("brewing/rituals", Flags.brewing_enableRitualsExtension);
                flags.put("brewing/show_ceiling", Flags.brewing_revealRemoveCeiling);
                flags.put("brewing/show_power", Flags.brewing_showRequiredPower);
                flags.put("brew_effects/inferno_details", Flags.brewEffects_infernoExtendedDetails);
                flags.put("brew_effects/show_blight", Flags.brewEffects_showBlight);
                flags.put("brew_effects/show_floating", Flags.brewEffects_showFloating);
                flags.put("brew_effects/show_healing", Flags.brewEffects_showHealing);
                flags.put("brew_effects/show_lavahold", Flags.brewEffects_showLavaHold);
                flags.put("brew_effects/show_decanting", Flags.brewEffects_showDecanting);
                flags.put("brew_effects/show_raiseland", Flags.brewEffects_showRaiseLand);
                flags.put("brew_effects/show_repellattacker", Flags.brewEffects_showRepellAttacker);
                flags.put("brew_effects/show_weakenvampires", Flags.brewEffects_showWeakenVampires);
                flags.put("circle_magic/shifting_seasons_foci", Flags.circleMagic_showShiftingSeasonsFoci);
                flags.put("conjuring/show_extra", Flags.conjuring_showExtraEntity);
                flags.put("conjuring/extended_intro", Flags.conjuring_enableExtendedIntro);
                flags.put("conjuring/extended_fetish", Flags.conjuring_enableFetishExtension);
                flags.put("crystal_ball/reveal_predictions", Flags.constructs_revealCrystalBallPredictions);
                flags.put("fumes/funnels", Flags.fumes_enableFunnels);
                flags.put("observations/add_werewolf", Flags.observations_enableLycanthropyLore);
                flags.put("observations/show_lycanthropy_intro", Flags.observations_enableLycanthropyIntro);
                flags.put("observations/show_lycanthropy_progress", Flags.observations_enableLycanthropyProgress);
                flags.put("observations/revamp_book", PatchouliIntegration.common_replaceImmortalsBook);
                flags.put("observations/show_vampirism_intro", Flags.observations_enableVampirismIntro);
                flags.put("observations/show_vampirism_progress", Flags.observations_enableVampirismProgress);
                flags.put("resources/enable_silver_deposits", Flags.resources_enableSilverDeposits);
                flags.put("statues/show_goddess", Flags.statues_showGoddess);
                flags.put("statues/show_broken_curses", Flags.statues_showBrokenCurses);
                flags.put("statues/show_occluded_summons", Flags.statues_showOccludedSummons);
                flags.put("symbology/extended_intro", Flags.symbology_enableExtendedIntro);
                flags.put("symbology/stroke_visualization", Flags.symbology_enableStrokeVisualization);
                flags.put("symbology/show_secret", Flags.symbology_showSecret);
                flags.put("symbology/show_knowledge", Flags.symbology_showKnowledge);

                PatchouliApiIntegration.updateFlags(flags);
                PatchouliApiIntegration.reloadBook();

            }

        }

    }

    @Mod.EventBusSubscriber(modid = WitcheryCompanion.MODID)
    public static class ConfigSyncHandler {

        @SubscribeEvent
        public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
            if(event.getModID().equals(WitcheryCompanion.MODID)) {
                ConfigManager.sync(WitcheryCompanion.MODID, Config.Type.INSTANCE);
                reloadConfig();
            }
        }

        public static void reloadConfig() {
            // Flags are always reloaded, but Book Contents won't be triggered
            // Content is reloaded only when PatchouliAPIIntegration 'readyToReload'
            // is true, which is set as such only on PlayerJoinedWorldEvent
            if (Loader.isModLoaded(Mods.PATCHOULI)) {
                IntegrationConfigurations.PatchouliIntegration.reloadPatchouliFlags();
            }

        }

    }
}
