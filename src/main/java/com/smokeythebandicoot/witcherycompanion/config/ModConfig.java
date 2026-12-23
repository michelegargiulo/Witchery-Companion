package com.smokeythebandicoot.witcherycompanion.config;

import com.smokeythebandicoot.witcherycompanion.WitcheryCompanion;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Config(modid = WitcheryCompanion.MODID, name = "witchery_companion")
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

        @Config.Comment("Configuration for patches related to Blocks")
        @Config.Name("Block Tweaks")
        public static BlockTweaks blocks;

        @Config.Comment("Configuration for patches related to Books")
        @Config.Name("Book Tweaks")
        public static BookTweaks books;

        @Config.Comment("Configuration for patches related to Brews")
        @Config.Name("Brews Tweaks")
        public static BrewsTweaks brews;

        @Config.Comment("Configuration for patches related to Circle Magic")
        @Config.Name("Circle Magic Tweaks")
        public static CircleMagicTweaks circleMagic;

        @Config.Comment("Configuration for patches related to Dimensions")
        @Config.Name("Dimension Tweaks")
        public static DimensionTweaks dimensions;

        @Config.Comment("Configuration for patches related to Entities")
        @Config.Name("Entity Tweaks")
        public static EntityTweaks entities;

        @Config.Comment("Configuration for patches related to Fetishes")
        @Config.Name("Fetish Tweaks")
        public static FetishEffectsTweaks fetishes;

        @Config.Comment("Configuration for patches related to Infusions")
        @Config.Name("Infusion Tweaks")
        public static InfusionTweaks infusions;

        @Config.Comment("Configuration for patches related to Items")
        @Config.Name("Item Tweaks")
        public static ItemTweaks items;

        @Config.Comment("Configuration for patches related to Loot")
        @Config.Name("Loot Tweaks")
        public static LootTweaks loot;

        @Config.Comment("Configuration for patches related to Potions")
        @Config.Name("Potion Tweaks")
        public static PotionTweaks potions;

        @Config.Comment("Configuration for patches related to Rites")
        @Config.Name("Rites Tweaks")
        public static RiteEffectsTweaks rites;

        @Config.Comment("Configuration for patches related to Shape Shifting")
        @Config.Name("Shape Shifting Tweaks")
        public static ShapeShiftingTweaks shapeShifting;

        @Config.Comment("Configuration for patches related to Spells")
        @Config.Name("Spells Tweaks")
        public static SpellEffectTweaks spells;

        @Config.Comment("Configuration for patches related to Transformations")
        @Config.Name("Transformation Tweaks")
        public static TransformationTweaks transformations;

        @Config.Comment("Configuration for patches related to World Generation")
        @Config.Name("Worldgen Tweaks")
        public static WorldGenTweaks worldgen;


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

            @Config.Comment("Fixes an edge-case crash that happens when villagers try to sleep")
            @Config.Name("Villager - Fix Crash On Sleeping")
            public static boolean villagerExtendedData_fixCrashOnSleeping = true;

            @Config.Comment("Prevents the '/locate' command to be fully replaced by Witchery, and instead modifies the" +
                    "Vanilla one for better compatibility with other mods that may interact with it")
            @Config.Name("Commands - Less Invasive Locate Command")
            @Config.RequiresMcRestart
            public static boolean tweak_lessInvasiveLocateCommand = true;

        }

        public static class BrewsTweaks {

            @Config.Comment("Configuration for patches related to Triggered Dispersal")
            @Config.Name("Triggered Dispersal Tweaks")
            public static TriggeredDispersalTweaks triggeredDispersal;

            @Config.Comment("Configuration for patches related to Brew of Erosion")
            @Config.Name("Brew of Erosion")
            public static ErosionBrewTweaks erosion;

            @Config.Comment("Configuration for patches related to Other Brews")
            @Config.Name("Others")
            public static OtherBrewTweaks others;


            @Config.Comment("Needs to be enabled for some Brew Patches to work. Enabled for extended flexibility on when certain" +
                    "brews should be applied")
            @Config.Name("Common - Extend Flexibility")
            public static boolean common_tweakBrewApplications = true;

            @Config.Comment("By default, Witchery puts a hard cap to the total amount of power (number and strength of effects) that can " +
                    "be put into a brew. After such amount, a Nether Star (by default) is required to disable this ceiling. Witchery Default Ceiling is 7. " +
                    "Can be set to Integer.MAX_VALUE (" + Integer.MAX_VALUE + ") to disable Power Ceiling altogether")
            @Config.Name("Common - Tweak Custom Power Ceiling")
            @Config.RangeInt(min = 1)
            public static int common_tweakCustomPowerCeiling = 7;

            @Config.Comment("If true, completes implementation of the throwing skill, that is used to throw splash brews further. To improve " +
                    "this skill, throw more splash brews. Max distance is controlled by the Tweak Throwing Skill Max Power config")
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

            @Config.Comment("Factor of the range at which a Brew Ritual can be cast from the circle. With a coven of N witches (less " +
                    "than 6) the maximum distance is 2 * ((N + 1) * factor)^2 blocks, in the same dimension. Default: 4, as in " +
                    "Witchery. Lower values mean that more witches are needed to reach the same range. A coven of 6 or more witches " +
                    "has no distance limit (and no dimension limit, with a Leonard's potion), whatever this value")
            @Config.Name("Cauldron Rituals - Tweak Range Factor Per Witch")
            @Config.RangeInt(min = 1, max = 1000)
            public static int brewRitual_tweakRangeFactorPerWitch = 4;


            public static class TriggeredDispersalTweaks {

                @Config.Comment("If true, Companion will replace the entire logic and inner workings of the Triggered " +
                        "Dispersal. This will make this dispersal work in the first place and improves several aspects")
                @Config.Name("Common - Enable Trigger Dispersal Rework")
                public static boolean triggeredDispersal_enableRework = true;

                @Config.Comment("If true, Doors will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Door")
                public static boolean triggeredDispersal_enableDoor = true;

                @Config.Comment("If true, Trap Doors will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Trap Door")
                public static boolean triggeredDispersal_enableTrapdoor = true;

                @Config.Comment("If true, Levers will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Lever")
                public static boolean triggeredDispersal_enableLever = true;

                @Config.Comment("If true, Buttons will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Button")
                public static boolean triggeredDispersal_enableButton = true;

                @Config.Comment("If true, Pressure Plates will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Pressure Plate")
                public static boolean triggeredDispersal_enablePressurePlate = true;

                @Config.Comment("If true, Fence Gates will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Fence Gate")
                public static boolean triggeredDispersal_enableFenceGate = true;

                @Config.Comment("If true, Tripwires will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Tripwire")
                public static boolean triggeredDispersal_enableTripwireHook = true;

                @Config.Comment("If true, Chests will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Chest")
                public static boolean triggeredDispersal_enableChest = true;

                @Config.Comment("If true, Ender Chests will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Ender Chest")
                public static boolean triggeredDispersal_enableEnderChest = true;

                @Config.Comment("If true, Crafting Tables will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Crafting Table")
                public static boolean triggeredDispersal_enableCraftingTable = true;

                @Config.Comment("If true, Beds will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Bed")
                public static boolean triggeredDispersal_enableBeds = true;

                @Config.Comment("If true, Grasspers will be able to be cursed with Triggered Dispersal brews")
                @Config.Name("Triggered Dispersal - Grassper")
                public static boolean triggeredDispersal_enableGrasspers = true;

            }

            public static class ErosionBrewTweaks {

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

            }

            public static class OtherBrewTweaks {

                @Config.Comment("If true, fixes the brew from breaking blocks even if the 'ignore blocks' modifier has been added")
                @Config.Name("Brew of Blast - Fix Terrain Damage")
                public static boolean blast_fixExplosionBreakingBlocks = true;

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

            }

        }

        public static class BlockTweaks {

            @Config.Comment("Configuration for patches related to Altars")
            @Config.Name("Altar Tweaks")
            public static AltarTweaks altar;

            @Config.Comment("Configuration for patches related to Crops")
            @Config.Name("Crop Tweaks")
            public static CropTweaks crops;

            @Config.Comment("Configuration for patches related to Crystal Balls")
            @Config.Name("Crystal Ball Tweaks")
            public static CrystalBallTweaks crystalBall;

            @Config.Comment("Configuration for patches related to Dream Weavers")
            @Config.Name("Dream Weaver Tweaks")
            public static DreamweaverTweaks dreamweaver;

            @Config.Comment("Configuration for patches related to Kettle")
            @Config.Name("Kettle Tweaks")
            public static KettleTweaks kettle;

            @Config.Comment("Configuration for patches related to Mirror Block")
            @Config.Name("Mirror Tweaks")
            public static MirrorTweaks mirror;

            @Config.Comment("Configuration for patches related to Statues")
            @Config.Name("Statues Tweaks")
            public static StatuesTweaks statues;

            @Config.Comment("Configuration for patches related to Witch's Cauldron")
            @Config.Name("Witch's Cauldron Tweaks")
            public static WitchsCauldronTweaks cauldron;

            @Config.Comment("Configuration for patches related to Witches' Oven")
            @Config.Name("Witches Oven Tweaks")
            public static WitchesOvenTweaks witchesOven;

            @Config.Comment("Configuration for patches related to other devices (Spinning Wheel, Poppet Shelf, etc.)")
            @Config.Name("Other Devices Tweaks")
            public static OtherDevicesTweaks otherDevices;


            @Config.Comment("Fix Alder Door rendering when disguised, as the rendering of the door does not reflect its state " +
                    "(for example it renders open while it is closed, etc.)")
            @Config.Name("Alder Door - Fix Disguised Alder Door Rendering")
            public static boolean alderDoor_fixDisguiseRendering = true;

            @Config.Comment("Fix Alder Door reacting to redstone. The Alder door should provide redstone power, but should be " +
                    "inert to it. Pressure plates, levers etc should never open/close the door, only right-clicking it")
            @Config.Name("Alder Door - Fix Redstone Behavior")
            public static boolean alderDoor_fixRedstoneBehavior = true;

            @Config.Comment("Cursed Blocks are not fully implemented. If you enable this, they still won't work, but " +
                    "at least they should not crash the game as often")
            @Config.Name("Cursed Blocks - Fix Null Brew Action List Crash")
            public static boolean cursedBlock_fixNullActionListCrash = true;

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

            @Config.Comment("If true, makes the Grassper interact better with things like Pipes, conduits, etc.")
            @Config.Name("Grassper - Tweak Enable Item Handler Capability")
            public static boolean grassper_tweakEnableItemHandlerCap = true;

            @Config.Comment("If true, makes the Grassper Axis-aligned bounding box tighter.")
            @Config.Name("Grassper - Tweak Reduce AABB")
            @Config.RequiresMcRestart
            public static boolean grassper_tweakReduceAABB = false;

            @Config.Comment("If true, fixes slipperiness of Perpetual Ice Slabs (and Double Slabs). NOTE: That might not " +
                    "work on lower-half ice slabs due to a bug in Vanilla Minecraft")
            @Config.Name("Perpetual Ice Slab - Fix No Slipperiness")
            public static boolean perpetualIceSlabs_fixSlipperiness = true;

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


            public static class AltarTweaks {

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

            }

            public static class CropTweaks {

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

            }

            public static class CrystalBallTweaks {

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

            }

            public static class DreamweaverTweaks {

                @Config.Comment("If true, on placement, Dream weavers will face depending on the clicked block's face, " +
                        "rather than the player's orientation. Also fixes other minor placement issues.")
                @Config.Name("Common - Fix Placement")
                public static boolean dreamweaver_fixPlacement = true;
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

            public static class MirrorTweaks {

                @Config.Comment("Fixes a crash when entering or exiting a Mirror (\"Cannot get property facing\"). A Mirror is " +
                        "two blocks tall, so an entity collides with both halves in the same tick. The first half teleports " +
                        "it to another dimension and the second half is then processed with data of the old dimension. " +
                        "Seen with Fluidlogged API. Disable only to compare behaviour")
                @Config.Name("Mirror - Fix Crash on Stale Collision")
                public static boolean mirror_fixStaleCollisionCrash = true;

                @Config.Comment("If true, prevents the splash sound from playing when a player uses the 'mirror go home' chant")
                @Config.Name("Mirror - Tweak Disable Splash Sound Mirror Go Home")
                public static boolean mirror_tweakDisableSplashSoundMirrorGoHome = false;

                @Config.Comment("If true, prevents the splash sound from playing when a player colliders with the mirror and gets teleported")
                @Config.Name("Mirror - Tweak Disable Splash Sound On Collision")
                public static boolean mirror_tweakDisableSplashSoundOnCollision = false;

            }

            public static class StatuesTweaks {

                @Config.Comment("Fixes a problem with the bounding box of the Statue of Goddess. Being two blocks high, when a " +
                        "player stands on top of it on a server it will be kicked for flying. If this config is true, the bounding " +
                        "box height will be reduced to 1.6, the maximum allowed without being kicked")
                @Config.Name("Statue of Goddess - Fix Flying On Servers")
                public static boolean goddessStatue_fixFlyingOnServers = true;

                @Config.Comment("If true, when the player holds any block and right-clicks the statue, it won't place the block")
                @Config.Name("Statue of Hobgoblin Patron - Fix Block Placing")
                public static boolean hobgoblinPatronStatue_fixBlockPlacing = true;

                @Config.Comment("Fixes a problem with rendering of the statue, where the skin of the bound player is visible " +
                        "without the overlay due to W:R using the original (no longer working) Witchery texture for the statue")
                @Config.Name("Statue of Hobgoblin Patron - Fix Rendering")
                public static boolean hobgoblinPatronStatue_fixRendering = true;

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

                @Config.Comment("Tightens bounding boxes around the Statue of Broken Curse and Statue of Occluded Summons.")
                @Config.Name("Creative Statues - Tweak Tighten Bounding Boxes")
                public static boolean creativeStatues_tweakTightenBoundingBoxes = true;

            }

            public static class WitchesOvenTweaks {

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

            }

            public static class WitchsCauldronTweaks {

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

            }

            public static class OtherDevicesTweaks {

                @Config.Comment("If true, makes Bear Traps and Wolf Traps break if there is no block with a solid upper face beneath. " +
                        "Also applies to Wolf Traps")
                @Config.Name("Bear Trap - Tweak Surface Requirement")
                public static boolean bearTrap_tweakNeedsSolidSurface = false;

                @Config.Comment("Fixes fetish blocks not dropping when they are harvested due to TileEntity being null " +
                        "when the getDrops method is called")
                @Config.Name("Block Fetish - Fix No Drops on Harvest")
                public static boolean blockFetish_fixNoDropsOnHarvest = true;

                @Config.Comment("Fixes fetish blocks resetting their data on world reload or when many blocks are " +
                        "updated at once, including Players bound to them")
                @Config.Name("Block Fetish - Fix Data Loss on World Reload")
                public static boolean blockFetish_fixMissingDataOnWorldReload = true;

                @Config.Comment("Fix an edge case where the coffin would not have a color associated with it, causing a crash.")
                @Config.Name("Coffin - Fix Edge Case Crash")
                public static boolean coffin_fixEdgeCrash = true;

                @Config.Comment("Fix crash when one of the coffin pieces is moved by a piston.")
                @Config.Name("Coffin - Fix Crash When Moved By Piston")
                public static boolean coffin_fixPistonMoveCrash = true;

                @Config.Comment("If true, makes the Distillery interact better with things like Pipes, conduits, etc.")
                @Config.Name("Distillery - Tweak Enable Item Handler Capability")
                public static boolean distillery_tweakEnableItemHandlerCap = true;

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

                @Config.Comment("If true, fixes JEI Plugin compat for the Spinning Wheel.")
                @Config.Name("Spinning Wheel - Fix JEI Plugin")
                public static boolean spinningWheel_fixJeiPlugin = true;

                @Config.Comment("If true, makes the Spinning Wheel interact better with things like Pipes, conduits, etc.")
                @Config.Name("Spinning Wheel - Tweak Enable Item Handler Capability")
                public static boolean spinningWheel_tweakEnableItemHandlerCap = true;

                @Config.Comment("If true, when the Wolf Trap is activated, warns the player about approaching werewolves")
                @Config.Name("Wolf Trap - Tweak Warn Players")
                public static boolean wolfTrap_warnPlayers = false;

                @Config.Comment("If true, the Wolf Trap will drop itself when broken. It is a tweak, as Witchery intentionally " +
                        "makes the wolf trap impossible to relocate once placed")
                @Config.Name("Wolf Trap - Tweak Drop On Break")
                public static boolean wolfTrap_tweakDropOnBreak = false;

            }

        }

        public static class BookTweaks {

            @Config.Comment("If true, tries to fix the placement of the plant rendering in the Herbology Book")
            @Config.Name("Herbology Book - Fix Plant Rendering")
            public static boolean herbologyBook_fixPlantRendering = true;

        }

        public static class CircleMagicTweaks {

            @Config.Comment("If true, fixes a crash involving mods trying to get the Circle Glyph blockstate from the " +
                    "Chalk metadata (for example, FutureMC bees)")
            @Config.Name("Circle Glyph - Fix Out Of Bounds Crash")
            public static boolean circleGlyph_fixOutOfBoundsCrash = true;

            @Config.Comment("If true, prevents the Circle Glyph from being directly replaced by other blocks.")
            @Config.Name("Circle Glyph - Prevent Being Replaced")
            public static boolean circleGlyph_preventBeingReplaced = true;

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
                    "must be drawn, or the rite does not start")
            @Config.Name("Circle - Fix Incomplete Circles Recognized")
            public static boolean circle_fixIncompleteCirclesRecognized = true;

            @Config.Comment("If true, fixes rites performed at a Bound Waystone failing without a message (the items are " +
                    "returned) when there is no altar near the waystone: Witchery checks the altar next to the circle when the " +
                    "rite starts, but then takes the power from an altar next to the waystone. With this fix the altar next " +
                    "to the circle pays, including the upkeep of the Rite of Protection")
            @Config.Name("Circle - Fix Altar Power Of Remote Rites")
            public static boolean circle_fixRemoteRitePower = true;

            @Config.Comment("If true, fixes rite conditions that are negated (\"negate\": true) always passing, because the " +
                    "negation was never applied. With this fix, Rite of Total Eclipse and its portable version can only be " +
                    "performed during the day, as their data intends. Setting this to false restores the previous behaviour")
            @Config.Name("Rite Conditions - Fix Negated Conditions")
            public static boolean riteConditions_fixNegatedConditions = true;

        }

        public static class DimensionTweaks {

            @Config.Comment("Configuration for patches related to Mirror Dimension")
            @Config.Name("Mirror Dimension Tweaks")
            public static MirrorDimensionTweaks mirror;

            @Config.Comment("Configuration for patches related to Spirit Dimension")
            @Config.Name("Spirit World Tweaks")
            public static SpiritDimensionTweaks spirit;

            @Config.Comment("Configuration for patches related to Torment Dimension")
            @Config.Name("Torment Dimension Tweaks")
            public static TormentDimensionTweaks torment;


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


            public static class MirrorDimensionTweaks {

                @Config.Comment("Sets the dimension ID for the Mirror dimension")
                @Config.Name("Mirror - Tweak Dimension ID")
                @Config.RequiresMcRestart
                public static int mirror_tweakID = 13;

                @Config.Comment("Fixes the Mirror in Mirror (MiM) feature.")
                @Config.Name("Mirror - Fix MiM")
                public static boolean mirror_fixMirrorInMirror = true;

                @Config.Comment("Fixes Mirrors in Mirror Dimension always teleporting to Overworld dimension.")
                @Config.Name("Mirror - Fix Always TP To Overworld")
                public static boolean mirror_fixAlwaysTpToOverworld = true;

                @Config.Comment("Tweaks to modify the required power to use the Mirror in Mirror (MiM) feature (traverse the rooms " +
                        "inside of the Mirror dimension. Witchery default is 3000")
                @Config.Name("Mirror - Tweak MiM Power Requirement")
                @Config.RangeDouble(min = 1.0, max = 10000.0)
                public static float mirror_inMirrorPowerConsumption = 3000;

            }

            public static class SpiritDimensionTweaks {

                @Config.Comment("Sets the dimension ID for the Spirit World dimension")
                @Config.Name("Spirit World - Tweak Dimension ID")
                @Config.RequiresMcRestart
                public static int spiritWorld_tweakID = 11;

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
                @Config.RangeInt(min = 0, max = 60000)
                public static int spiritWorld_tweakNightmareSpawnCooldown = 600;

                @Config.Comment("If true, the items in the extra inventory slots that other mods add to the player (Baubles, Bring Me The Rings " +
                        "through it, and Cosmetic Armor Reworked) are treated like the rest of the inventory when crossing the Spirit World barrier: the ones that are not allowed " +
                        "to cross (see the CraftTweaker lists mods.smokeythebandicoot.witcherycompanion.SpiritWorld) are stored and given back when " +
                        "the player comes back. If false, items in those slots always cross, as in Witchery")
                @Config.Name("Spirit World - Tweak Extra Slots Follow Transfer Lists")
                public static boolean spiritWorld_tweakExtraSlotsFollowTransferLists = false;

            }

            public static class TormentDimensionTweaks {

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

            }

        }

        public static class EntityTweaks {

            @Config.Comment("Configuration for patches related to Bosses")
            @Config.Name("Bosses Tweaks")
            public static BossesTweaks bosses;

            @Config.Comment("Configuration for patches related to Coven Witches")
            @Config.Name("Coven Witches Tweaks")
            public static CovenWitchTweaks covenWitch;

            @Config.Comment("Configuration for patches related to Familiars")
            @Config.Name("Familiars Tweaks")
            public static FamiliarsTweaks familiars;

            @Config.Comment("Configuration for patches related to Flame Imps")
            @Config.Name("Flame Imps Tweaks")
            public static FlameImpTweaks flameImp;

            @Config.Comment("Configuration for patches related to Hobgoblins")
            @Config.Name("Hobgoblins Tweaks")
            public static HobgoblinTweaks hobgoblins;

            @Config.Comment("Configuration for patches related to Spectral Familiars")
            @Config.Name("Spectral Familiars Tweaks")
            public static SpectralFamiliarTweaks spectralFamiliar;

            @Config.Comment("Configuration for patches related to Spectre")
            @Config.Name("Spectre Tweaks")
            public static SpectreTweaks spectre;

            @Config.Comment("Configuration for patches related to Treefd")
            @Config.Name("Treefd Tweaks")
            public static TreefydTweaks treefyd;

            @Config.Comment("Configuration for patches related to Other Entities")
            @Config.Name("Other Entities Tweaks")
            public static OtherEntitiesTweaks others;


            public static class BossesTweaks {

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
            }

            public static class CovenWitchTweaks {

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

            }

            public static class FamiliarsTweaks {

                @Config.Comment("Fix players losing Cat familiars on World reload")
                @Config.Name("Cat Familiar - Fix Owner on World Reload")
                @Config.RequiresMcRestart
                public static boolean cat_fixOwnerDisconnect = true;

                @Config.Comment("Fix players losing Toad familiars on World reload")
                @Config.Name("Toad Familiar - Fix Owner on World Reload")
                @Config.RequiresMcRestart
                public static boolean toad_fixOwnerDisconnect = true;

                @Config.Comment("Fix players losing Owl familiars on World reload")
                @Config.Name("Owl Familiar - Fix Owner on World Reload")
                @Config.RequiresMcRestart
                public static boolean owl_fixOwnerDisconnect = true;

                @Config.Comment("If true, allows Owls to sit. (No visual change, but the owl won't follow the owner)")
                @Config.Name("Owl - Fix Sitting Behaviour")
                public static boolean owl_fixSitting = true;

                @Config.Comment("If true, Owls won't take items, except breeding items")
                @Config.Name("Owl - Tweak Disable Taking Items")
                public static boolean owl_tweakDisableTakeItems = true;

                @Config.Comment("If true, Owls' model will change slightly when sitting")
                @Config.Name("Owl - Tweak Sit Model Change")
                public static boolean owl_tweakSitModelChange = true;

                @Config.Comment("If true, Owl children will be smaller than adult counterparts")
                @Config.Name("Owl - Tweak Render Small Children")
                public static boolean owl_tweakRenderChildSmaller = true;

            }

            public static class FlameImpTweaks {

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

            }

            public static class HobgoblinTweaks {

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

            }

            public static class SpectralFamiliarTweaks {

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

            }

            public static class SpectreTweaks {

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

            }

            public static class TreefydTweaks {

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

            }

            public static class OtherEntitiesTweaks {

                @Config.Comment("If true, prevents Banshees from attacking other Banshees, making the execution of some " +
                        "rituals easier as they won't kill each other")
                @Config.Name("Banshee - Tweak Ingore Other Banshees")
                public static boolean banshee_tweakDoNotAttackOtherBanshees = false;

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

                @Config.Comment("If true, Mandrakes (and the hurt sound of Mindrakes) use the sound of the original Witchery, which is " +
                        "the sound of a Ghast being hurt. W:R uses a different Ghast sound event, that no vanilla mob uses. " +
                        "Fixes the scream of the Mandrake")
                @Config.Name("Mandrake - Fix Scream Sound")
                public static boolean mandrake_fixScreamSound = true;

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

        }

        public static class FetishEffectsTweaks {

            @Config.Comment("Sets the amount of ticks between Sentinel effect activations")
            @Config.Name("Sentinel Effect - Tweak Cooldown")
            public static int infusedSpiritSentinel_tweakCooldown = 600;

            @Config.Comment("Sets the amount of ticks between Twister effect activations")
            @Config.Name("Twister Effect - Tweak Cooldown")
            public static int infusedSpiritTwister_tweakCooldown = 10;

        }

        public static class InfusionTweaks {

            @Config.Comment("Configuration for patches related to Overworld Infusion")
            @Config.Name("Overworld Infusion Tweaks")
            public static OverworldInfusionTweaks overworldInfusionTweaks;

            @Config.Comment("Configuration for patches related to the Infernal (Nether) Infusion")
            @Config.Name("Infernal Infusion Tweaks")
            public static InfernalInfusionTweaks infernalInfusionTweaks;

            @Config.Comment("Fix Soul Infusions progress reset when player dies")
            @Config.Name("Soul Brews - Fix Persistency After Death")
            @Config.RequiresMcRestart
            public static boolean soulBrews_fixPersistency = true;

            @Config.Comment("X-Offset in pixels for the Infusion Energy Bar")
            @Config.Name("Infusion Energy Bar - Offset X")
            public static float infusion_tweakEnergyBarOffsetX = 0;

            @Config.Comment("Y-Offset in pixels for the Infusion Energy Bar")
            @Config.Name("Infusion Energy Bar - Offset Y")
            public static float infusion_tweakEnergyBarOffsetY = 0;

            @Config.Comment("X-Offset in pixels for the Creature Power Energy Bar")
            @Config.Name("Infusion Creature Energy Bar - Offset X")
            public static float infusion_tweakCreatureBarOffsetX = 0;

            @Config.Comment("Y-Offset in pixels for the Creature Power Energy Bar")
            @Config.Name("Infusion Creature Energy Bar - Offset Y")
            public static float infusion_tweakCreatureBarOffsetY = 0;

            @Config.Comment("If true, an infusion is not removed when its energy runs out: a player with an infusion that needs more energy \n" +
                    "than the player has fails, with the failure sound, but keeps the infusion and the creature power (with 0 energy, if that was \n" +
                    "what was left). The Rite of Infusion Recharge recharges the current infusion, and the infusion rites replace it with another one. \n" +
                    "Witchery removes the infusion in this case (the player is 'defused')")
            @Config.Name("Infusion - Tweak Keep Infusion When Energy Runs Out")
            public static boolean infusion_tweakKeepWhenEnergyRunsOut = false;

            @Config.Comment("If true, the Infusion Energy Bar is still drawn, empty, when the infusion has no energy left (Witchery hides it). \n" +
                    "Useful with 'Infusion - Tweak Keep Infusion When Energy Runs Out', so that the player sees that it still has an infusion")
            @Config.Name("Infusion Energy Bar - Tweak Draw When Empty")
            public static boolean infusion_tweakDrawEmptyEnergyBar = true;

            @Config.Comment("Only if 'Infusion Energy Bar - Tweak Draw When Empty' is false: also hides the Creature Power Energy Bar (the charges) \n" +
                    "while the infusion has no energy, so that recharging the infusion makes both bars appear again")
            @Config.Name("Infusion Creature Energy Bar - Tweak Hide When No Energy")
            public static boolean infusion_tweakHideCreatureBarWithoutEnergy = false;

            public static class InfernalInfusionTweaks {

                @Config.Comment("Configuration for the creature powers of the Infernal infusion: the API, and the extended powers of Witchery: Companion with the numbers of each")
                @Config.Name("Creature Powers Tweaks")
                public static CreaturePowersTweaks creaturePowers;

                public static class CreaturePowersTweaks {

                    @Config.Comment("Configuration for the Llama creature power")
                    @Config.Name("Llama")
                    public static LlamaTweaks llama;

                    @Config.Comment("Configuration for the Mule creature power")
                    @Config.Name("Mule")
                    public static MuleTweaks mule;

                    @Config.Comment("Configuration for the Donkey creature power")
                    @Config.Name("Donkey")
                    public static DonkeyTweaks donkey;

                    @Config.Comment("Configuration for the Rabbit creature power")
                    @Config.Name("Rabbit")
                    public static RabbitTweaks rabbit;

                    @Config.Comment("Configuration for the Vindicator creature power")
                    @Config.Name("Vindicator")
                    public static VindicatorTweaks vindicator;

                    @Config.Comment("Configuration for the Skeleton Horse creature power")
                    @Config.Name("Skeleton Horse")
                    public static SkeletonHorseTweaks skeletonHorse;

                    @Config.Comment("Configuration for the Hobgoblin creature power")
                    @Config.Name("Hobgoblin")
                    public static HobgoblinTweaks hobgoblin;

                    @Config.Comment("Configuration for the Polar Bear creature power")
                    @Config.Name("Polar Bear")
                    public static PolarBearTweaks polarBear;

                    @Config.Comment("Configuration for the Parrot creature power")
                    @Config.Name("Parrot")
                    public static ParrotTweaks parrot;

                    @Config.Comment("Configuration for the Enderman creature power")
                    @Config.Name("Enderman")
                    public static EndermanTweaks enderman;

                    @Config.Comment("Configuration for the Evoker creature power")
                    @Config.Name("Evoker")
                    public static EvokerTweaks evoker;

                    @Config.Comment("Configuration for the Guardian creature power")
                    @Config.Name("Guardian")
                    public static GuardianTweaks guardian;

                    @Config.Comment("Configuration for the Zombie creature power")
                    @Config.Name("Zombie")
                    public static ZombieTweaks zombie;

                    @Config.Comment("Configuration for the Husk creature power")
                    @Config.Name("Husk")
                    public static HuskTweaks husk;

                    @Config.Comment("Configuration for the Stray creature power")
                    @Config.Name("Stray")
                    public static StrayTweaks stray;

                    @Config.Comment("Configuration for the Cave Spider creature power")
                    @Config.Name("Cave Spider")
                    public static CaveSpiderTweaks caveSpider;

                    @Config.Comment("Configuration for the Shulker creature power")
                    @Config.Name("Shulker")
                    public static ShulkerTweaks shulker;

                    @Config.Comment("Configuration for the Endermite creature power")
                    @Config.Name("Endermite")
                    public static EndermiteTweaks endermite;

                    @Config.Comment("Configuration for the Vex creature power")
                    @Config.Name("Vex")
                    public static VexTweaks vex;

                    @Config.Comment("If true, enables the Creature Powers API: the creature powers of the Infernal (Nether) infusion \n" +
                            "can be given to other creatures (like the ones of other mods), removed or replaced, and custom powers \n" +
                            "can be registered, by other mods or by CraftTweaker. It adds a server tick for the abilities of the custom \n" +
                            "powers. Does nothing by itself: without CraftTweaker scripts or mods that use it, nothing changes")
                    @Config.Name("Creature Powers - Tweak Enable API")
                    @Config.RequiresMcRestart
                    public static boolean creaturePowers_tweakEnableApi = true;

                    @Config.Comment("If true, a player that has the creature power of a creature that no longer gives one behaves as if \n" +
                            "they never got it. It happens when the power was removed or replaced with the Creature Powers API, or when the \n" +
                            "mod of the creature was removed. The power is dropped, instead of causing errors when the player data is loaded")
                    @Config.Name("Creature Powers - Fix Removed Power")
                    @Config.RequiresMcRestart
                    public static boolean creaturePowers_fixRemovedPower = true;

                    @Config.Comment("If true, a player that has the creature power of an undead creature (Zombie, Skeleton, Zombie Pigman, Husk, \n" +
                            "Stray, Skeleton Horse...: any creature that Minecraft considers undead) burns in the sunlight. It is much slower than the \n" +
                            "burning of the vampires: see 'Undead Sunlight' in 'Creature Powers Tweaks' for the rate")
                    @Config.Name("Creature Powers - Tweak Undead Burn In Sunlight")
                    @Config.RequiresMcRestart
                    public static boolean creaturePowers_tweakUndeadBurnInSun = false;

                    @Config.Comment("Ticks between the checks of the sunlight for a player that has an undead creature power (see 'Creature Powers - Tweak Undead Burn In Sunlight'). The vampires of Witchery are checked every 20 ticks")
                    @Config.Name("Undead Sunlight - Burn Interval")
                    @Config.RangeInt(min = 1, max = 24000)
                    public static int undeadSun_burnInterval = 200;

                    @Config.Comment("Seconds that the player burns each time the sun reaches it")
                    @Config.Name("Undead Sunlight - Fire Seconds")
                    @Config.RangeInt(min = 1, max = 60)
                    public static int undeadSun_fireSeconds = 2;

                    @Config.Comment("If true, a helmet protects the player from the sunlight. Vampires of Witchery are not protected by it")
                    @Config.Name("Undead Sunlight - Helmet Protects")
                    public static boolean undeadSun_helmetProtects = true;

                    @Config.Comment("If true, a creature of the golem family (the Shulker, for example) that has a creature power can be enslaved and sacrificed. Witchery does not allow any golem to be enslaved. Needs the Creature Powers API")
                    @Config.Name("Creature Powers - Tweak Enslave Golems With A Power")
                    public static boolean creaturePowers_tweakEnslaveGolemsWithPower = true;

                    public static class LlamaTweaks {

                        @Config.Comment("If true, the Llama gives the same creature power as the Horse. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean llama_enabled = false;

                    }

                    public static class MuleTweaks {

                        @Config.Comment("If true, the Mule gives the same creature power as the Horse. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean mule_enabled = false;

                    }

                    public static class DonkeyTweaks {

                        @Config.Comment("If true, the Donkey gives the same creature power as the Horse. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean donkey_enabled = false;

                    }

                    public static class RabbitTweaks {

                        @Config.Comment("If true, the Rabbit gives a passive, partial fall damage negation and Jump Boost upon activation")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean rabbit_enabled = false;

                        @Config.Comment("Amplifier of the Jump Boost effect that the Rabbit power gives when activated (1 is Haste II)")
                        @Config.Name("Jump Boost Amplifier")
                        @Config.RangeInt(min = 0, max = 10)
                        public static int rabbit_jumpBoostAmplifier = 1;

                        @Config.Comment("Ticks of the Jump Boost effect that the Rabbit power gives (300 are 15 seconds)")
                        @Config.Name("Jump Boost Duration")
                        @Config.RangeInt(min = 1, max = 72000)
                        public static int rabbit_jumpBoostDuration = 500;

                        @Config.Comment("How much energy per unit of fall damage is consumed from the Rabbit power passive ability")
                        @Config.Name("Energy per Unit of Damage")
                        @Config.RangeDouble(min = 0.01, max = 200.0)
                        public static float rabbit_energyPerDamageUnit = 1.0f;

                        @Config.Comment("How much fall damage the Rabbit power passive ability absorbs in percent. " +
                                "0 = no damage is absorbed, 1 = all damage is absorbed. " +
                                "Energy is only consumed for absorbed damage")
                        @Config.Name("Absorbed Fall Damage Percent")
                        @Config.RangeDouble(min = 0.0, max = 1.0)
                        public static float rabbit_absorbedFallDamagePercent = 0.5f;

                    }

                    public static class VindicatorTweaks {

                        @Config.Comment("If true, the Vindicator gives the Zombie power of Witchery, without what this mod adds to the Zombie. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean vindicator_enabled = false;

                    }

                    public static class SkeletonHorseTweaks {

                        @Config.Comment("If true, the Skeleton Horse gives the power of the Horse and the lesser underwater respiration of the Skeleton. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean skeletonHorse_enabled = false;

                    }

                    public static class HobgoblinTweaks {

                        @Config.Comment("If true, the Hobgoblin gives a creature power: activating it gives Haste. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean hobgoblin_enabled = false;

                        @Config.Comment("Amplifier of the Haste effect that the Hobgoblin power gives when activated (1 is Haste II)")
                        @Config.Name("Haste Amplifier")
                        @Config.RangeInt(min = 0, max = 10)
                        public static int hobgoblin_hasteAmplifier = 1;

                        @Config.Comment("Ticks of the Haste effect that the Hobgoblin power gives (300 are 15 seconds)")
                        @Config.Name("Haste Duration")
                        @Config.RangeInt(min = 1, max = 72000)
                        public static int hobgoblin_hasteDuration = 300;

                    }

                    public static class PolarBearTweaks {

                        @Config.Comment("If true, the Polar Bear gives a creature power: Water Breathing and Strength when activated, and a faster swim. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean polarBear_enabled = false;

                        @Config.Comment("Amplifier of the Water Breathing effect that the Polar Bear power gives when activated")
                        @Config.Name("Water Breathing Amplifier")
                        @Config.RangeInt(min = 0, max = 10)
                        public static int polarBear_waterBreathingAmplifier = 0;

                        @Config.Comment("Amplifier of the Strength effect that the Polar Bear power gives when activated (1 is Strength II)")
                        @Config.Name("Strength Amplifier")
                        @Config.RangeInt(min = 0, max = 10)
                        public static int polarBear_strengthAmplifier = 1;

                        @Config.Comment("Ticks of the effects that the Polar Bear power gives when activated (600 are 30 seconds)")
                        @Config.Name("Effects Duration")
                        @Config.RangeInt(min = 1, max = 72000)
                        public static int polarBear_effectDuration = 600;

                        @Config.Comment("How much faster a player with the Polar Bear power swims: 1.3 is 30% faster. The player keeps its controls: it adds a part of the acceleration that swimming gives, in the direction of the keys")
                        @Config.Name("Swim Boost")
                        @Config.RangeDouble(min = 1, max = 3)
                        public static double polarBear_swimBoost = 1.3;

                    }

                    public static class ParrotTweaks {

                        @Config.Comment("If true, the Parrot gives the flight of the Bat, and a random sound when activated. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean parrot_enabled = false;

                    }

                    public static class EndermanTweaks {

                        @Config.Comment("If true, the Enderman power burns the player in water, and in the rain and snow. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean enderman_enabled = false;

                        @Config.Comment("Ticks between the hits of the Enderman power when the player is in water, or in the rain or snow")
                        @Config.Name("Damage Interval")
                        @Config.RangeInt(min = 1, max = 200)
                        public static int enderman_damageInterval = 10;

                        @Config.Comment("Damage of each hit of the Enderman power when the player is in water, or in the rain or snow")
                        @Config.Name("Damage")
                        @Config.RangeDouble(min = 0, max = 100)
                        public static double enderman_damage = 1.0;

                    }

                    public static class EvokerTweaks {

                        @Config.Comment("If true, the Evoker gives the Zombie power of Witchery, and summons Vexes against the creature that the player aims at. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean evoker_enabled = false;

                        @Config.Comment("Infusion energy that the Evoker power spends for each Vex it summons, on top of what any activation costs")
                        @Config.Name("Infusion Cost")
                        @Config.RangeInt(min = 0, max = 1000)
                        public static int evoker_infusionCost = 10;

                        @Config.Comment("Ticks that a Vex summoned with the Evoker power lives")
                        @Config.Name("Vex Lifetime")
                        @Config.RangeInt(min = 20, max = 72000)
                        public static int evoker_vexLifetime = 600;

                    }

                    public static class GuardianTweaks {

                        @Config.Comment("If true, the Guardian gives a creature power: it breathes underwater, spending a charge and infusion energy when the air runs out. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean guardian_enabled = false;

                        @Config.Comment("Creature charges that the Guardian and Stray powers spend to restore the air of the player when it runs out")
                        @Config.Name("Charge Cost")
                        @Config.RangeInt(min = 0, max = 20)
                        public static int guardian_chargeCost = 1;

                        @Config.Comment("Infusion energy that the Guardian and Stray powers spend to restore the air of the player when it runs out")
                        @Config.Name("Infusion Cost")
                        @Config.RangeInt(min = 0, max = 1000)
                        public static int guardian_infusionCost = 5;

                        @Config.Comment("Air (in ticks, 300 is a full bar) that the Guardian and Stray powers restore")
                        @Config.Name("Air Restored")
                        @Config.RangeInt(min = 1, max = 300)
                        public static int guardian_airRestored = 300;

                    }

                    public static class ZombieTweaks {

                        @Config.Comment("If true, the Zombie power turns healing into damage and poison into healing (and drains infusion energy for it). Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean zombie_enabled = false;

                        @Config.Comment("Infusion energy that the Zombie power drains for each health point that Regeneration, Poison or Instant Health move. It also applies to the Husk and the Stray")
                        @Config.Name("Infusion Per Health Point")
                        @Config.RangeDouble(min = 0, max = 100)
                        public static double zombie_infusionPerHealthPoint = 1.0;

                    }

                    public static class HuskTweaks {

                        @Config.Comment("If true, the Husk gives the Zombie power, immunity to Hunger, and a refill of hunger when activated. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean husk_enabled = false;

                        @Config.Comment("Infusion energy that the Husk power spends for each point of hunger that it refills")
                        @Config.Name("Infusion Per Hunger Point")
                        @Config.RangeInt(min = 0, max = 100)
                        public static int husk_infusionPerHungerPoint = 1;

                    }

                    public static class StrayTweaks {

                        @Config.Comment("If true, the Stray gives the Zombie power and the Guardian power. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean stray_enabled = false;

                        @Config.Comment("Charges that sacrificing a Stray gives (a Zombie gives 10)")
                        @Config.Name("Sacrifice Charges")
                        @Config.RequiresMcRestart
                        @Config.RangeInt(min = 1, max = 20)
                        public static int stray_sacrificeCharges = 5;
                    }

                    public static class CaveSpiderTweaks {

                        @Config.Comment("If true, the Cave Spider gives the Spider power, resistance to poison, and poisons what the player hits. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean caveSpider_enabled = false;

                        @Config.Comment("Chance (0 to 1) that a creature hit by a player with the Cave Spider power is poisoned (or healed, if undead)")
                        @Config.Name("Poison Chance")
                        @Config.RangeDouble(min = 0, max = 1)
                        public static double caveSpider_poisonChance = 0.1;

                        @Config.Comment("Ticks of the Poison that the Cave Spider power gives (100 are 5 seconds)")
                        @Config.Name("Poison Duration")
                        @Config.RangeInt(min = 1, max = 72000)
                        public static int caveSpider_poisonDuration = 100;

                        @Config.Comment("Amplifier of the Poison that the Cave Spider power gives (0 is Poison I)")
                        @Config.Name("Poison Amplifier")
                        @Config.RangeInt(min = 0, max = 10)
                        public static int caveSpider_poisonAmplifier = 0;

                        @Config.Comment("Health points that the Cave Spider power gives to an undead creature that it would have poisoned: undead cannot be poisoned in Minecraft. 4 is what Poison I does in 5 seconds")
                        @Config.Name("Undead Heal")
                        @Config.RangeDouble(min = 0, max = 100)
                        public static double caveSpider_undeadHeal = 4.0;

                        @Config.Comment("Fraction (0 to 1) of the duration that the Cave Spider power removes from every Poison effect applied to the player")
                        @Config.Name("Poison Resistance")
                        @Config.RangeDouble(min = 0, max = 1)
                        public static double caveSpider_poisonResistance = 0.2;

                        @Config.Comment("Infusion energy that the Cave Spider power spends each time it shortens a Poison effect. Without it, the effect is not shortened")
                        @Config.Name("Poison Resistance Infusion Cost")
                        @Config.RangeInt(min = 0, max = 100)
                        public static int caveSpider_poisonResistanceInfusionCost = 1;

                    }

                    public static class ShulkerTweaks {

                        @Config.Comment("If true, the Shulker gives a creature power: levitating while the Witch's Hand is held, immunity to fall damage and to Levitation (for charges). Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean shulker_enabled = false;

                        @Config.Comment("Amplifier of the Levitation effect that the Shulker power gives while the Witch's Hand is held")
                        @Config.Name("Levitation Amplifier")
                        @Config.RangeInt(min = 0, max = 10)
                        public static int shulker_levitationAmplifier = 0;

                        @Config.Comment("Multiplier of the movement input of the player while levitating with the Shulker power. 0.3 is the same as sneaking")
                        @Config.Name("Movement Multiplier")
                        @Config.RangeDouble(min = 0, max = 1)
                        public static double shulker_movementMultiplier = 0.3;

                        @Config.Comment("Infusion energy that levitating costs every second (paid when each second starts, and when the player starts). 0 for free. Levitating stops, as if the hand was released, when the player cannot pay it")
                        @Config.Name("Infusion Cost Per Second")
                        @Config.RangeInt(min = 0, max = 100)
                        public static int shulker_infusionCostPerSecond = 1;

                        @Config.Comment("Creature charges that the power spends each time it cancels a Levitation effect (the ones of the Shulker bullets, for example). A player that does not have them gets the effect. 0 for free")
                        @Config.Name("Charges Per Cancelled Levitation")
                        @Config.RangeInt(min = 0, max = 20)
                        public static int shulker_chargesPerCancelledLevitation = 1;

                        @Config.Comment("If true, a player with the Shulker power takes no fall damage: levitating and letting go of the hand high in the air would otherwise kill it")
                        @Config.Name("Fall Damage Immunity")
                        public static boolean shulker_fallDamageImmunity = true;

                    }

                    public static class EndermiteTweaks {

                        @Config.Comment("If true, the Endermite gives a creature power: no Endermites from the Ender Pearls of the player, and Endermites against the Endermen that it hits. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean endermite_enabled = false;

                        @Config.Comment("Endermites that are spawned when a player with the Endermite power hits an Enderman")
                        @Config.Name("Spawn Count")
                        @Config.RangeInt(min = 0, max = 20)
                        public static int endermite_spawnCount = 3;

                        @Config.Comment("Creature charges that the Endermite power spends when it spawns Endermites")
                        @Config.Name("Charge Cost")
                        @Config.RangeInt(min = 0, max = 20)
                        public static int endermite_chargeCost = 1;

                        @Config.Comment("Ticks that the Endermites summoned by the power live. They also disappear when the Enderman they hunt is dead")
                        @Config.Name("Hunt Lifetime")
                        @Config.RangeInt(min = 20, max = 72000)
                        public static int endermite_huntLifetime = 1200;

                    }

                    public static class VexTweaks {

                        @Config.Comment("If true, the Vex gives a creature power: double damage taken and dealt, and intangibility when activated. Scripts can still remove or replace it")
                        @Config.Name("Enabled")
                        @Config.RequiresMcRestart
                        public static boolean vex_enabled = false;

                        @Config.Comment("Multiplier of the damage that a player with the Vex power takes")
                        @Config.Name("Damage Taken Multiplier")
                        @Config.RangeDouble(min = 0, max = 100)
                        public static double vex_damageTakenMultiplier = 2.0;

                        @Config.Comment("Multiplier of the damage that a player with the Vex power deals")
                        @Config.Name("Damage Given Multiplier")
                        @Config.RangeDouble(min = 0, max = 100)
                        public static double vex_damageGivenMultiplier = 2.0;

                        @Config.Comment("Ticks that the player is intangible when activating the Vex power (60 are 3 seconds)")
                        @Config.Name("Phase Duration")
                        @Config.RangeInt(min = 1, max = 72000)
                        public static int vex_phaseDuration = 60;

                        @Config.Comment("If true, the player always goes back to where the power was activated when it ends. If false, only if the player ended inside blocks")
                        @Config.Name("Always Return")
                        public static boolean vex_alwaysReturn = false;

                    }

                }

            }

            public static class OverworldInfusionTweaks {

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

            }

        }

        public static class ItemTweaks {

            @Config.Comment("Configuration for patches related to Poppets")
            @Config.Name("Poppet Tweaks")
            public static PoppetsTweaks poppets;

            @Config.Comment("Configuration for patches related to Other Items")
            @Config.Name("Other Items Tweaks")
            public static OtherItemsTweaks others;


            public static class PoppetsTweaks {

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

                @Config.Comment("If true, fixes a crash that happens when a Voodoo Protection Poppet protects its owner")
                @Config.Name("Voodoo Protection Poppet - Fix Crash on Protect")
                public static boolean voodooProtectionPoppet_fixCrashOnCurseProtect = true;

                @Config.Comment("Represents the amount of damage that the poppet takes when it protects its owner from a " +
                        "curse. Default 350 (Vanilla Witchery value). Needs voodooProtectionPoppet_fixCrashOnCurseProtect=true to work")
                @Config.Name("Voodoo Protection Poppet - Tweak Damage Taken on Protect")
                public static int voodooProtectionPoppet_tweakDamageTaken = 350;

            }

            public static class OtherItemsTweaks {

                @Config.Comment("If true, allows CraftTweaker integration with Bark Belt")
                @Config.Name("Bark Belt - Tweak Enable Crafttweaker Integration")
                public static boolean barkBelt_tweakCraftTweakerIntegration = true;

                @Config.Comment("If true, fixes the Boline having no attack speed attribute: it swung as fast as a bare hand, and its tooltip " +
                        "showed no attack speed. With the fix it gets the attack speed of the option 'Tweak Attack Speed' below. Tweaker mods (CraftTweaker, ...) can still change " +
                        "the attack speed of the item afterwards")
                @Config.Name("Boline - Fix Missing Attack Speed")
                public static boolean boline_fixMissingAttackSpeed = true;

                @Config.Comment("Attack speed of the Boline, in attacks per second: the same value that the tooltip shows. Vanilla swords have " +
                        "1.6, a bare hand has 4.0. Default 1.6 (like a sword). Needs 'Boline - Fix Missing Attack Speed' to work")
                @Config.Name("Boline - Tweak Attack Speed")
                @Config.RangeDouble(min = 0.1, max = 20.0)
                public static double boline_tweakAttackSpeed = 1.6;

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

                @Config.Comment("If true, fixes Witch Hunter armor pieces counting their armor value twice: once in the armor bar " +
                        "(and in the vanilla armor attribute) and a second time through Witchery's own protection. With the fix, " +
                        "the protection comes exclusively from the armor value of the item (the vanilla armor attribute), so the " +
                        "armor bar, the tooltip and the damage reduction agree, and tweaker mods that change the armor value " +
                        "of an item (Material Changer, CraftTweaker, ...) work as expected")
                @Config.Name("Witch Hunter Clothes - Fix Double Armor Count")
                public static boolean hunterClothes_fixDoubleArmorCount = true;

                @Config.Comment("Armor multiplier of Garlicked Witch Hunter armor (and Dawn Hunter armor) against vampires. " +
                        "While being attacked by a vampire, each piece counts its armor value multiplied by this number. " +
                        "1.0 disables the bonus. Default 2.5 (Witchery value). Needs 'Witch Hunter Clothes - Fix Double Armor Count' to work")
                @Config.Name("Witch Hunter Clothes - Tweak Armor Multiplier vs Vampires")
                @Config.RangeDouble(min = 1.0, max = 10.0)
                public static double hunterClothes_tweakVampireArmorMultiplier = 2.5;

                @Config.Comment("Armor multiplier of Silvered Witch Hunter armor (and Dawn Hunter armor) against werewolves. " +
                        "While being attacked by a werewolf, each piece counts its armor value multiplied by this number. " +
                        "1.0 disables the bonus. Default 2.5 (Witchery value). Needs 'Witch Hunter Clothes - Fix Double Armor Count' to work")
                @Config.Name("Witch Hunter Clothes - Tweak Armor Multiplier vs Werewolves")
                @Config.RangeDouble(min = 1.0, max = 10.0)
                public static double hunterClothes_tweakWerewolfArmorMultiplier = 2.5;

                @Config.Comment("If true, fixes the Huntsman's Spear having no attack speed attribute: it swung as fast as a bare hand, and its tooltip " +
                        "showed no attack speed. With the fix it gets the attack speed of the option 'Tweak Attack Speed' below. Tweaker mods (CraftTweaker, ...) can still change " +
                        "the attack speed of the item afterwards")
                @Config.Name("Huntsman's Spear - Fix Missing Attack Speed")
                public static boolean huntsmanSpear_fixMissingAttackSpeed = true;

                @Config.Comment("Attack speed of the Huntsman's Spear, in attacks per second: the same value that the tooltip shows. Vanilla swords have " +
                        "1.6, a bare hand has 4.0. Default 1.6 (like a sword). Needs 'Huntsman's Spear - Fix Missing Attack Speed' to work")
                @Config.Name("Huntsman's Spear - Tweak Attack Speed")
                @Config.RangeDouble(min = 0.1, max = 20.0)
                public static double huntsmanSpear_tweakAttackSpeed = 1.6;

                @Config.Comment("If true, enables CraftTweaker integration for all types of Mutandis conversions")
                @Config.Name("Mutandis - Tweak Enable CraftTweaker Integration")
                public static boolean mutandis_tweakEnableCraftTweaker = true;

                @Config.Comment("If true, when the Seer Stone is shift-right-clicked Throwing Skills won't be printed, " +
                        "as it is a mechanic not yet implemented in Witchery: Resurrected")
                @Config.Name("Seer Stone - Tweak Unprint Throwing Skills")
                public static boolean seerStone_tweakUnprintThrowingSkill = false;

                @Config.Comment("Tweaks the max item use duration (how many ticks can the item be used for) for Taglock Kits. Used only in conjunction " +
                        "with Crystal Balls divining feature. Larger values will allow divining a creature for longer")
                @Config.Name("TaglockKit - Tweak Max Item Use Duration")
                @Config.RangeInt(min = 1, max = 12000)
                public static int taglockKit_tweakMaxItemUseDuration = 1200;

                @Config.Comment("If true, fixes Vampire clothes counting their armor value twice (armor bar and damage reduction " +
                        "were higher than the item's tooltip), and makes the metallic (upgraded) Vampire armor actually have " +
                        "the armor value of iron armor, as Witchery intends, instead of that of leather armor. " +
                        "With the fix, the protection comes exclusively from the armor value of the item (the vanilla armor " +
                        "attribute), so tweaker mods that change the armor value of an item (Material Changer, CraftTweaker, ...) " +
                        "work as expected")
                @Config.Name("Vampire Clothes - Fix Double Armor Count")
                public static boolean vampireClothes_fixDoubleArmorCount = true;

            }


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

        public static class PotionTweaks {

            @Config.Comment("Configuration for patches related to Resizing Potion")
            @Config.Name("Resizing Potion Tweaks")
            public static ResizingPotionTweaks resizing;

            @Config.Comment("Configuration for patches related to Other Potions")
            @Config.Name("Other Potions Tweaks")
            public static OtherPotionsTweaks className;


            public static class OtherPotionsTweaks {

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
            }

            public static class ResizingPotionTweaks {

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


        }

        public static class RiteEffectsTweaks {

            @Config.Comment("Configuration for patches related to Curses")
            @Config.Name("Curses Tweaks")
            public static CursesTweaks curses;

            @Config.Comment("Configuration for patches related to Rite Of The Forest")
            @Config.Name("Rite Of The Forest Tweaks")
            public static ForestationTweaks forestation;

            @Config.Comment("Configuration for patches related to Rite Of Moving Earth")
            @Config.Name("Rite Of Moving Earth Tweaks")
            public static MovingEarthTweaks movingEarth;

            @Config.Comment("Configuration for patches related to Rite Of Prior Incarnation")
            @Config.Name("Rite Of Prior Incarnation Tweaks")
            public static PriorIncarnationTweaks priorIncarnation;

            @Config.Comment("Configuration for patches related to the teleportation rites (Waystone, Creature Waystone and Entity Transposition)")
            @Config.Name("Teleportation Rites Tweaks")
            public static TeleportationRitesTweaks teleportation;

            @Config.Comment("Configuration for patches related to other rite effects")
            @Config.Name("Other Rite Effect Tweaks")
            public static OtherRiteEffectsTweaks others;


            public static class CursesTweaks {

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

            }

            public static class ForestationTweaks {

                @Config.Comment("If true, adds the Rite of the Forest for Dark Oak and Acacia saplings, that Witchery does not " +
                        "have. They work like the other ones: replace the sapling of the rite with the desired one. The new " +
                        "rites are placed after the ones of Witchery. Default: true (the rites are missing in Witchery). " +
                        "Needs a world reload")
                @Config.Name("Rite of the Forest - Tweak Add Dark Oak And Acacia")
                @Config.RequiresWorldRestart
                public static boolean forestation_tweakAddDarkOakAndAcacia = true;

                @Config.Comment("Saplings of other mods that get their own Rite of the Forest, one entry per rite. They are " +
                        "added after the ones of Witchery. The sapling is sacrificed instead of the Oak Sapling and the tree " +
                        "that grows is the one of the sapling, fully grown, like in the rites of Witchery. Format:\n" +
                        "    modid:block[property=value,...]|width|depth\n" +
                        "The block state is the one of the sapling BLOCK (not the item): many mods use one block for several " +
                        "saplings, and the property tells which one (check it with F3 looking at the planted sapling). " +
                        "width and depth are optional (default 1|1) and are the surface in blocks that the tree needs: the " +
                        "ritual only plants a sapling if this area, centered on the sapling, is free at ground level and one " +
                        "block above (no trees, leaves or saplings of this kind), so trees that need more space are spread " +
                        "out more. Trees that only grow from a group of saplings (like Dark Oak, 2x2) take a fourth field, " +
                        "'grid': the whole area is planted with saplings. Examples:\n" +
                        "    natura:overworld_sapling2[foliage=eucalyptus]|5|5\n" +
                        "    natura:redwood_sapling[foliage=redwood]|7|7|grid\n" +
                        "Invalid entries are ignored and reported in the log. Default: empty. Needs a world reload")
                @Config.Name("Rite of the Forest - Tweak Additional Saplings")
                @Config.RequiresWorldRestart
                public static String[] forestation_tweakAdditionalSaplings = new String[0];

                @Config.Comment("If true, the added Rites of the Forest are shown in the Rites book. Witchery hides all its " +
                        "forestation rites except the Oak one (its page says to replace the sapling), so they are hidden " +
                        "by default. Needs a world reload")
                @Config.Name("Rite of the Forest - Tweak Show Added Rites In Book")
                @Config.RequiresWorldRestart
                public static boolean forestation_tweakShowAddedRitesInBook = false;

            }

            public static class MovingEarthTweaks {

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

            }

            public static class TeleportationRitesTweaks {

                @Config.Comment("Sets how the extra altar power required by the teleportation rites (Waystone, Creature Waystone and " +
                        "Entity Transposition) grows with the distance an entity is teleported. The extra power is charged for " +
                        "each entity that is actually teleported, on top of the power the rite already requires. Distance is the " +
                        "3D distance, in blocks, between the entity and its destination (for Entity Transposition: between the " +
                        "entity and the circle). One chunk is 16 blocks, and the distance in chunks is the distance in blocks / 16. " +
                        "Teleporting to another dimension ignores this setting and uses 'Teleportation Rites - Cross Dimension Flat " +
                        "Cost' instead. Valid values:\n" +
                        "NONE: no extra power based on distance (default Witchery behavior)\n" +
                        "LINEAR_PER_BLOCK: extra power = 'Linear Cost Per Block' * distance in blocks\n" +
                        "LINEAR_PER_CHUNK: extra power = 'Linear Cost Per Chunk' * distance in chunks\n" +
                        "EXPONENTIAL_PER_CHUNK: extra power = 'Exponential Scale' * ('Exponential Growth Per Chunk' ^ distance in chunks - 1)\n" +
                        "EXPONENTIAL_PER_BLOCK: extra power = 'Exponential Scale' * ('Exponential Growth Per Block' ^ distance in blocks - 1)")
                @Config.Name("Teleportation Rites - Distance Cost Mode")
                public static ETeleportationDistanceCostMode teleportationRites_distanceCostMode = ETeleportationDistanceCostMode.NONE;

                @Config.Comment("LINEAR_PER_BLOCK mode only: altar power required for each block of distance. For example, with a " +
                        "value of 2.0 teleporting an entity 500 blocks away requires 1000 extra power. Default: 1.0, but it has " +
                        "no effect unless the Distance Cost Mode is LINEAR_PER_BLOCK")
                @Config.Name("Teleportation Rites - Linear Cost Per Block")
                @Config.RangeDouble(min = 0.0, max = 1000000.0)
                public static double teleportationRites_linearCostPerBlock = 1.0;

                @Config.Comment("LINEAR_PER_CHUNK mode only: altar power required for each chunk (16 blocks) of distance. For example, " +
                        "with a value of 10.0 teleporting an entity 10 chunks away requires 100 extra power. Default: 10.0, but it has " +
                        "no effect unless the Distance Cost Mode is LINEAR_PER_CHUNK")
                @Config.Name("Teleportation Rites - Linear Cost Per Chunk")
                @Config.RangeDouble(min = 0.0, max = 1000000.0)
                public static double teleportationRites_linearCostPerChunk = 10.0;

                @Config.Comment("Exponential modes only: the scale factor of the formula 'scale * (growth ^ distance - 1)', so the cost is zero " +
                        "at distance 0 and grows faster and faster with the distance. Default: 1.0, but it has no effect unless the " +
                        "Distance Cost Mode is one of the EXPONENTIAL modes")
                @Config.Name("Teleportation Rites - Exponential Scale")
                @Config.RangeDouble(min = 0.0, max = 1000000.0)
                public static double teleportationRites_exponentialScale = 1.0;

                @Config.Comment("EXPONENTIAL_PER_BLOCK mode only: the growth factor applied for each block of distance. Small values go " +
                        "a long way: with a scale of 1.0, a growth of 1.005 requires about 12 power at 500 blocks, a growth of " +
                        "1.01 requires about 144 at 500 blocks and about 20000 at 1000 blocks. If the result is too big for any " +
                        "altar the teleportation is simply impossible: use 'Max Extra Cost' to set a limit. Default: 1.005")
                @Config.Name("Teleportation Rites - Exponential Growth Per Block")
                @Config.RangeDouble(min = 1.0, max = 2.0)
                public static double teleportationRites_exponentialGrowthPerBlock = 1.005;

                @Config.Comment("EXPONENTIAL_PER_CHUNK mode only: the growth factor applied for each chunk (16 blocks) of distance. With a " +
                        "scale of 1.0, a growth of 1.08 requires about 12 power at 32 chunks (512 blocks), and about 138 at 64 " +
                        "chunks (1024 blocks). If the result is too big for any altar the teleportation is simply impossible: " +
                        "use 'Max Extra Cost' to set a limit. Default: 1.08")
                @Config.Name("Teleportation Rites - Exponential Growth Per Chunk")
                @Config.RangeDouble(min = 1.0, max = 2.0)
                public static double teleportationRites_exponentialGrowthPerChunk = 1.08;

                @Config.Comment("If greater than zero, caps the extra power charged for each teleported entity (after distance, " +
                        "cross-dimension and player/entity multipliers). 0 means no cap. Default: 0")
                @Config.Name("Teleportation Rites - Max Extra Cost")
                @Config.RangeDouble(min = 0.0, max = 100000000.0)
                public static double teleportationRites_maxExtraCost = 0.0;

                @Config.Comment("If false, teleportation rites cannot send entities to another dimension (the rite fails and the " +
                        "player gets back the sacrificed items). Applies to the Waystone, Creature Waystone and Entity " +
                        "Transposition rites. Default: true, as in Witchery. Note that Witchery already forbids teleporting " +
                        "to and from the Spirit World and the Mirror dimension with these rites")
                @Config.Name("Teleportation Rites - Allow Cross Dimension")
                public static boolean teleportationRites_allowCrossDimension = true;

                @Config.Comment("Extra altar power required to teleport an entity to another dimension, regardless of the " +
                        "distance (the distance setting is not used in this case). Charged for each entity, before the " +
                        "player/entity multipliers. Default: 0, as in Witchery")
                @Config.Name("Teleportation Rites - Cross Dimension Flat Cost")
                @Config.RangeDouble(min = 0.0, max = 100000000.0)
                public static double teleportationRites_crossDimensionFlatCost = 0.0;

                @Config.Comment("Multiplier applied to the extra power (distance based or cross-dimension) charged for each teleported " +
                        "entity that is a player. Use it with the multiplier for other entities to make teleporting players " +
                        "cheaper or more expensive than teleporting anything else. Default: 1.0")
                @Config.Name("Teleportation Rites - Player Cost Multiplier")
                @Config.RangeDouble(min = 0.0, max = 1000000.0)
                public static double teleportationRites_playerCostMultiplier = 1.0;

                @Config.Comment("Multiplier applied to the extra power (distance based or cross-dimension) charged for each teleported " +
                        "entity that is not a player (creatures, items, etc.). Default: 1.0")
                @Config.Name("Teleportation Rites - Other Entities Cost Multiplier")
                @Config.RangeDouble(min = 0.0, max = 1000000.0)
                public static double teleportationRites_otherEntityCostMultiplier = 1.0;

                @Config.Comment("If true, removes the fixed power cost that teleportation rites require in their data: in the base mod " +
                        "this is the 3000 power of the Entity Transposition rite (the Waystone rites have none). The extra power " +
                        "set by the other options of this category is not affected. The change is applied when the rites " +
                        "are loaded (world load or datapack reload), and the rite description in the book is updated too. Default: false")
                @Config.Name("Teleportation Rites - Remove Base Power Cost")
                public static boolean teleportationRites_removeBasePowerCost = false;

                public enum ETeleportationDistanceCostMode {
                    // No extra power based on distance
                    NONE,

                    // Linear in the distance in blocks
                    LINEAR_PER_BLOCK,

                    // Linear in the distance in chunks (blocks / 16)
                    LINEAR_PER_CHUNK,

                    // Exponential in the distance in chunks (blocks / 16)
                    EXPONENTIAL_PER_CHUNK,

                    // Exponential in the distance in blocks
                    EXPONENTIAL_PER_BLOCK,
                }

            }

            public static class PriorIncarnationTweaks {

                @Config.Comment("If true, when player opens a container the Witchery-added NBT for rite of Prior " +
                        "Incarnation is removed, as it wouldn't be of any use regardless")
                @Config.Name("Rite of Prior Incarnation - Fix NBT Persisting After Pickup")
                @Config.RequiresMcRestart
                public static boolean priorIncarnation_fixNbtNotRemoved = true;

                @Config.Comment("If true, the Rite of Prior Incarnation won't be registered at all. Useful if you have other " +
                        "mods that provide the same functionality (Open Blocks, Tomb Many Graves, etc)")
                @Config.Name("Rite of Prior Incarnation - Tweak Disable Rite")
                @Config.RequiresMcRestart
                public static boolean priorIncarnation_tweakDisableRite = false;

            }

            public static class OtherRiteEffectsTweaks {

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

                @Config.Comment("If true, Rite of Broken Earth will only break things that can be broken with a Brew of " +
                        "Erosion, including (if enabled) CraftTweaker-defined blockstates")
                @Config.Name("Rite of Broken Earth - Tweak Align Breakables With Erosion")
                public static boolean brokenEarth_tweakAlignBreakablesWithErosion = false;

                @Config.Comment("If true, fixes the 'witchery:copy_data' item return of rites not copying the NBT of the " +
                        "sacrificed item (the NBT was passed as capability data). The returned item now keeps the NBT of the " +
                        "sacrificed item. This also affects the rites of W:R that use it (for example, the portable rites that " +
                        "return an Attuned Stone for a Charged Attuned Stone)")
                @Config.Name("Rite Item Returns - Fix Copy Data NBT")
                public static boolean copyDataReturn_fixCopyNbt = true;

                @Config.Comment("If true, backports from 0.6 a bugfix for the Rite of Binding (Copy Waystone type) where a player " +
                        "tries to duplicate a bound waystone but the result of the rite is a bound waystone with no location data")
                @Config.Name("Rite of Binding (Copy Waystone) - Fix Result")
                public static boolean copyWaystone_fixResult = true;

            }

        }

        public static class ShapeShiftingTweaks {

            @Config.Comment("Fix 'ghost entities' being rendered in world when player changes dimension")
            @Config.Name("Shape Shifting - Fix Floating Entities")
            public static boolean shapeShift_fixFloatingEntities = true;

            @Config.Comment("If true, when player shapeshifts into a form that has more HP, its health percentage is preserved")
            @Config.Name("Shape Shifting - Tweak Preserve HP Ratio on Transform")
            public static boolean shapeShift_tweakPreserveHpPercentOnTransform = false;

            @Config.Comment("If true, when player transforms back into its normal form, its health percentage is preserved")
            @Config.Name("Shape Shifting - Tweak Preserve HP Ratio on De-transform")
            public static boolean shapeShift_tweakPreserveHpPercentOnDetransform = false;

            @Config.Comment("Disallow Elytra usage when the entity is Resized or Transformed")
            @Config.Name("Elytra - Disallow When Resized Or Transformed")
            public static boolean shapeShift_tweakDisallowElytraWhenTransformedOrResized = true;

        }

        public static class SpellEffectTweaks {

            @Config.Comment("Configuration for patches related to Avada Kedavra")
            @Config.Name("Avada Kedavra Tweaks")
            public static AvadaKedavraTweaks avadaKedavra;

            @Config.Comment("Configuration for patches related to other spell effects")
            @Config.Name("Other Spell Effects Tweaks")
            public static OtherSpellTweaks others;


            @Config.Comment("Fix crash an Entity (such as Lord of Torment, or Lilith) uses a Spell that has been disabled. " +
                    "As a side effect of enabling this, spell projectiles will have a default size and a random color.")
            @Config.Name("Spell Effect Render - Fix Crash On Disabled Spell Cast")
            public static boolean renderSpellEffect_fixCrashOnDisabledSpell = true;

            @Config.Comment("If true, reduces to a single line an exception logging occuring because a Spell Effect " +
                    "has been disabled in config. As the log spam only happens at load-time, this option requires a MC restart")
            @Config.Name("Spell Effect - Tweak Reduce Logging On Disabled Effects")
            @Config.RequiresMcRestart
            public static boolean spellEffect_tweakMuteLogSpamOnDisable = true;


            public static class AvadaKedavraTweaks {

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

            }

            public static class OtherSpellTweaks {

                @Config.Comment("Fixes weird behaviour when Alohomora is used on Rowan Doors")
                @Config.Name("Alohomora Symbol Effect - Fix Effect On Rowan Doors")
                @Config.RequiresMcRestart
                public static boolean alohomora_fixOnRowanDoors = true;

                @Config.Comment("Fixes doors having different hinge position and facing on transformation")
                @Config.Name("Colloportus Symbol Effect - Fix Preserve Door Properties")
                @Config.RequiresMcRestart
                public static boolean colloportus_fixPreserveDoorProperties = true;

            }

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

            @Config.Comment("If true enables CraftTweaker integration for Creature Powers: powers of the Infernal infusion \n" +
                    "given to other creatures, removed or replaced, and custom powers with their behaviour written in ZenScript, \n" +
                    "with mods.smokeythebandicoot.witcherycompanion.CreaturePowers. \n" +
                    "NOTE: Requires 'Creature Powers - Tweak Enable API' to be enabled")
            @Config.Name("CraftTweaker Integration - Enable Creature Powers")
            @Config.RequiresMcRestart
            public static boolean enableCreaturePowers = true;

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
            // Nothing to refresh at the moment
        }

    }
}
