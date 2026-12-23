# Witchery: Companion

A Companion to Witchery: Resurrected fixing bugs, crashes, patching things and adding integrations and
configurability. Witchery: Resurrected is a required dependency, and is the original 1.7.10 Witchery
jar in the resource packs folder.



## Current Features (as of v0.40.0-beta):
### Bugfixes:
- **Blocks**
  - **[Altar]** Fix Altar not providing power on world load/reload
  - **[Altar]** Fix Placed Items (Arthana, Pentacle, etc.) not dropping anything when breaking Altar blocks below them
  - **[Altar]** Fix client crash when the player joins a world where Placed Items are within view in the first frame
  - **[Altar]** Fix Altar multiblock not being assembled correctly, causing the Altar to provide multiple power sources
  - **[Circle Glyphs]** Prevent circle glyphs from being accidentally replaced by players
  - **[Coffin]** Fix edge-case crash when placing the Coffin across chunk boundaries
  - **[Coffin]** Fix crash when piston moves the top block of the coffin
  - **[Crystal Ball]** Fix a cooldown desync after using
  - **[Cursed Blocks]** Fix crash when using trigger dispersal. ~They still don't work, but they should not crash the game~ Now it works, even on supported Tile Entities! Try cursing chests, pressure plates, doors and even Beds and Tripwires! More info on the Wiki
  - **[Dream Weaver]** Fix their facing upon placement
  - **[Wolf Altar]** Fix fences connecting to the statue and buttons being able to be placed on it
  - **[Fetish]** Fix fetish blocks not having drops (Scarecrows, Trent Effiges, Vines)
  - **[Fetish]** Fix fetishes forgetting data on world reload, including the players they are bound to
  - **[Garlic Garland]** Fix the Garlic Garland being placed with the wrong facing upon placement
  - **[Garlic Garland]** Fix inconsistent Bounding Box
  - **[Kettle]** Fix throwing splash brews immediately after brewing them
  - **[Mandrake Crop]** Fix spawning mandrakes even when not fully mature
  - **[Mandrake Crop]** Fix harvesting and mandrake spawning when right-clicking with TiC Kama
  - **[Mirror]** Fix Exit Mirrors in Mirror Dimension always teleporting to the Overworld
  - **[Mirror]** Fix a crash caused by stale data when entering or exiting mirrors when Fluidlogged API mod is installed
  - **[Poppet Shelf]** Fix upside-down poppet rendering
  - **[Snowbell Crop]** Fix Snowbell Flower not dropping (Includes tweak to set drop chance)
  - **[Stockade]** Fix weird rendering when player head is too close to the stockade
  - **[Spirit Portal Block]** Fix Spirit Portal Block not being completely broken when there are no longer the conditions to stay lit
  - **[Spirit Portal Block]** Fix Spirit Portal Block being able to support buttons, levers, etc on its surface
  - **[Spirit Portal Block]** Fix Spirit Portal Block having wrong collision box when placed along the Z-axis
  - **[Statue of Broken Curses]** Tweak to reduce the bounding box volume
  - **[Statue of Goddess]** Fix being kicked from servers for flying when standing on top of the statue
  - **[Statue of Hobgoblin Patron]** Tweak to reduce the bounding box volume
  - **[Statue of Hobgoblin Patron]** Fix placing blocks when right-clicking the statue
  - **[Statue of Hobgoblin Patron]** Fix rendering
  - **[Statue of Occluded Summons]** Tweak to reduce the bounding box volume
  - **[Witch's Cauldron]** Fix bottling skill being impossible to increase
  - **[Witch's Cauldron]** Fix right-clicking with an empty Bucket voiding the brew inside
  - **[Witch's Cauldron]** Fix right-clicking with an Empty Bucket on an empty Cauldron giving a water bucket
  - **[Witch's Cauldron]** Fix right-clicking with a Forge fluid handler voiding the brew inside
  - **[Witch's Cauldron]** Fix custom crafting recipes for non-brewing ingredients. Required for CraftTweaker Witch's Cauldron integration to work
  - **[Witches Oven]** Fix Lava Buckets and other burnable items in containers being voided
  - **[Witches Oven]** Fix particles spawning too low
  - **[Wolf Altar]** Fix being kicked from servers for flying when standing on top of the statue
- **Books**
  - **[Herbology Book]** Fix plants being rendered above text
- **Brews**
  - **[Common]** Fix Liquid Dispersal having no effect
  - **[Common]** Completely overhaul the Triggered Dispersal system, fixing crashes, broken rendering, making it work on some modded blocks with an api that is easy to adopt and implement
  - **[Common]** Fix Nether Star not removing power ceiling (Brews that include Nether Stars can have an unlimited amount of effects with full strength and duration modifiers) (not configurable)
  - **[Brew of Blast]** Fix breaking terrain even if the 'ignore blocks' modifier was added
  - **[Brew of Erosion]** Fix random integer crash
  - **[Brew of Frog's Tongue]** Fix crash when the brew pulls a null entity
  - **[Brew of Raising]** Fix crash on some dispersal methods (by @MsRandom)
  - **[Brew of Tidal Hold]** Fix entity suffocation in ghost blocks
- **Circle Magic**
  - Fix crash when golden glyph is right-clicked with a seer stone on a valid ritual when the player has no Coven
  - Fix incomplete circles being recognized as valid
  - Fix rites remote rites (rites with a bound waystone) checking for an altar at the *target* location instead the one at the origin
- **Common**
  - **[Common]** Fix crash when pulling null entity
  - **[Common]** Fix some misspelled language entries (for us_en) and add the few missing ones
  - **[Common]** Fix Spectator players falling into the void after changing dimension or reloading world
  - **[Common]** Prevent the `/locate` command to be fully replaced by Witchery, and instead modify the Vanilla one
  - **[Loot]** Fix crash with Levelled random enchant
- **Dimensions**
  - **[Spirit World]** Fix endless spawn of Nightmares
- **Entity**
  - **[All Familiars]** Fix Familiars (Owl, Toad, Cat) losing their owner on world reload or on dimension change
  - **[Coven Witch]** Fix Brew of the Grotesque quest requiring a negative amount of items
  - **[Enchanted Broom]** Fix server freeze when the player is on the broom that breaks while flying
  - **[Fairest]** Fix randomly spawning with missing texture
  - **[Mandrakes]** Fix Mandrakes using wrong Ghast sound on spawning
  - **[Rowan Boat]** Fix missing Rowan Boat entity model texture (not configurable)
  - **[Owl]** Fix Owls being unable to sit
  - **[Voodoo Protection Poppet]** Fix crash when trying to protect its owner from a curse
  - **[Poppet Protection Poppet]** Fix crash when trying to protect its owner from a poppet
  - **[Vampires]** Fix Vampire entities not attacking villagers
  - **[Villagers]** Fix rare crash when Villagers try to sleep
  - **[Apothecary Villager]** Fix missing Zombified texture
  - **[Spectral Familiar]** Fix broken model after un-sitting
  - **[Spectral Familiar]** Fix familiar not doing anything while interacted with sniffable item while sitting
  - **[Spectral Familiar]** Fix consuming item even when player is in creative
  - **[Winged Monkey]** Fix Fly to Waypoint AI
  - **[Winged Monkey]** Fix Defend Owner AI
  - **[Winged Monkey]** Fix Sitting Behavior
  - **[Winged Monkey]** Fix Crash when interacted with some items
- **Fluids**
  - **[Soul Brews]** Enable Forge Universal Bucket, otherwise fluids like Flowing Spirit could not be picked up (non-configurable)
- **Infusions**
  - **[Soul Brews]** Fix losing Soul brews (so the Mystic Branch knowledge) upon death
- **Integrations**
  - **[Botania]** Fix crash when a vampire player dies and Baubles is installed but Botania is not
  - **[Thaumcraft]** Fix Thaumcraft Integration registering aspects too early
  - **[Just Enough Items]** Fix JEI force reloading on world load or dimension change, causing the game to hang and 
  breaking other mods interacting with JEI (e.g. Calculator & Groovyscript)
- **Items**
  - **[Arthana]** Fix opening Altar GUI when right-clicking on the altar to place it
  - **[Boline]** Fix not having attack speed attribute
  - **[Cane Sword]** Fix regaining full durability upon sheathing/unsheathing
  - **[Hunter Clothes]** Fix armor counting twice
  - **[Vampire Clothes]** Fix armor counting twice
  - **[Huntsman Spear]** Fix not having attack speed attribute
  - **[Icy Needle]** Fix having an effect only when right-clicking on a block
  - **[Mystic Branch]** Fix opening Altar GUI when right-clicking on the altar to place it
  - **[Rowan Boat]** Fix Rowan Boat not having texture (not configurable)
  - **[Spectral Stone]** Fix NBT being retained after entity is released, effectively duping it
  - **[Lingering Potion]** Fix unlocalized name (not configurable)
- **Mutations**
  - **[Mindrake Bulb]** Fix Mindrake bulb mutation happening but destroying crops instead of mutating them to mindrakes (non-configurable) 
- **Potions**
  - **[Fortune]** Fix Brew of Fortune having no effect
- **Rites**
  - **[Rite of Broken Earth]** Fix NPE when foci location could not be determined
  - **[Rite of Prior Incarnation]** Fix "WitcheryPriIncUsr" NBT data persisting after item pickup
  - **[Rite of Binding]** (Copy Waystone version) Fix result always being an empty bound waystone
- **Symbology**
  - **[Common]** Fix crash when bosses (Lord of Torment, Lilith) use spells that have been disabled in config
  - **[Common]** Fix crash when client and server have mismatching spell configuration
  - **[Alohomora]** Fix blockstate glitching when using it on some door types
  - **[Alohomora]** Fix crash on Rowan Doors
  - **[Colloportus]** Fix doors having different hinge and facing on transformation
- **World**
  - **[Apothecary]** Fix crash when generating book in chests and item frames when Tinkers' Construct or Thaumcraft are 
  installed due to duplicate loot pool entries


### Tweaks
- **Blocks**
  - **[Altar]** Dyeable Altars 
  - **[Crystal Ball]** Tweak to customize cooldown 
  - **[Crystal Ball]** Tweak to customize Altar Power consumption for each use
  - **[Ender Bramble]** Tweak to configure minimum and maximum teleportation distance
  - **[Fetishes]** Tweak to customize cooldown of Sentinel and Twister spirit effects
  - **[Grassper]** Tweak to tighten Grasspers' AABB around their visual model
  - **[Mandrake Crop]** Tweak to customize Mandrake Root item drop chance and Mandrake entity spawn chance
  - **[Witch's Cauldron]** Tweak to set glass bottle size to 250mB instead of 333/334mB (depending on whether draining or filling)
  - **[Witches Oven]** Implement recipe caching to improve performance. In large modpacks
  - **[Spirit Portal Block]** Tweak to change texture and transparency to better reflect the original Witchery texture
- **Brews**
  - **[Common]** Tweak to modify Cauldron Ritual range multiplier per member of the Witch Coven
  - **[Common]** Tweak to disable power ceiling. Fixes some 'non bugs' related to the impossibility of applying certain
    brews with power greater than one (healing, damage, etc)
  - **[Common]** Tweak to force all brews to still apply effect to blocks/entities even if the 'ignore' modifiers
    are applied. This is needed for example to make a Brew of Blast, with ignore blocks modifier, to make an explosion when
    hitting a block (but the explosion won't damage terrain). Each brew is then delegated to ignore the effects, depending
    on applied modifiers
  - **[Common]** Tweak to customize Power Ceiling
- **Dimensions**
  - **[Spirit World]** Tweak to modify spawn cap of Nightmare entities around each player
  - **[Spirit World]** Tweak to modify spawn cooldown of Nightmares
  - **[Spirit World]** Tweak to modify default dimension ID to 11 (configurable)
  - **[Torment]** Tweak to modify default dimension ID to 12 (configurable)
  - **[Mirror World]** Tweak to modify default dimension ID to 13 (configurable)
- **Entities**
  - **[Common]** (For almost all entities) Tweak to give them their own loot table instead of hard-coded loot 
  - **[Baba Yaga]** Tweak to modify gifts given to owners frequency, max distance and max items
  - **[Baba Yaga]** Tweak to give them their own loot table for gifted items
  - **[Banshee]** Tweak to make them ignore each-other, to easy some rituals that require them nearby
  - **[Cat Familiar]** Separate their loot table from Vanilla ocelots loot table
  - **[Coven Witch]** Separate their loot table from Vanilla witches loot table
  - **[Duplicate]** Tweak to configure custom lifespan (in ticks) of duplicates
  - **[Flame Imp]** Tweak to add CraftTweaker compat to manipulate items that can be given to him (shinies) and gifts that it gives in exchange
  - **[Flame Imp]** Tweak to modify Shiny cooldown  
  - **[Flame Imp]** Tweak to not consume shinies given to it while on cooldown  
  - **[Flame Imp]** Tweak to give random gifts based on a loot table instead of being hardcoded  
  - **[Hobgoblin]** Tweak to control the maximum number of trades per level (Witchery default is 1)
  - **[Hobgoblin]** Tweak to allow the Hobgoblin to generate trades even when there are no villages nearby
  - **[Hobgoblin]** Tweak to customize Koboldite drop chance (both with and without Koboldite Pickaxe)
  - **[Hobgoblin]** Tweak to customize Ore Smelting chance (both with and without Koboldite Pickaxe)
  - **[Lilith]** Tweak to disable enchanting items given to her
  - **[Lord of Torment]** Tweak to disable mid-fight teleportation to Torment dimension
  - **[Lord of Torment]** Fix a crash when deflecting their projectiles while Ignianima spell effect is disabled
  - **[Owl]** Tweak to disable taking items (since flying AI is bugged and might dupe items)
  - **[Owl]** Tweak to change the model slightly when the owl is sitting
  - **[Owl]** Tweak to render children Owls smaller
  - **[Spectre]** Tweak to set max lifespan
  - **[Spectre]** Tweak to wait a minimum delay before de-spawning
  - **[Spectre]** Tweak to modify spectre attributes (Follow range, Movement speed, Attack damage)
  - **[Winged Monkey]** Tweak to modify entity mount offset
- **Infusion**
  - **[Common]** Tweak Infusion Energy Bar and Creature Charge bar position
- **Items**
  - **[Boline]** Tweak to modify attack speed attribute
  - **[Huntsman Spear]** Tweak to modify attack speed attribute
  - **[Hunter Clothes]** Tweak to modify armor protection for silvered clothes against werewolves and for garlicked clothes against vampires
  - **[Chalk]** Tweak Chalk max stack size to 1, to avoid weird item loss due to stacking problems
  - **[Creative Medallion]** Tweak to modify player coven with the Creative Medallion
  - **[Creative Medallion]** Tweak to enable non-creative mode players to use the medallion
  - **[Brew of Erosion]** Tweak behaviour to align with the Erosion Brew
  - **[Seer Stone]** Tweak to not print throwing skill (unimplemented feature by W:R)
  - **[Voodoo Poppet]** Tweak to disable PvP and/or PvE effects (only usable on players/mobs) + optional tooltip that informs players
  - **[Vampiric Poppet]** Tweak to disable PvP and/or PvE effects (only usable on players/mobs) + optional tooltip that informs players
  - **[Voodoo Protection Poppet]** Tweak amount of damage taken to protect its owner from a curse
  - **[Poppet Protection Poppet]** Tweak amount of damage taken to protect its owner from a poppet
- **Rites**
  - **[Common]** Tweak to modify the maximum amount of members of a Witch Coven
  - **[Common]** Tweak to modify Rite range multiplier per member of the Witch Coven
  - **[Common]** Add a blacklist of dimension IDs where the circle magic can not be performed. The Spirit World does not allow circle magic regardless.
  - **[Broken Earth]** Tweak to control what blocks can be destroyed using the same rules as the Brew of Erosion (including its CraftTweaker customization)
  - **[Forestation]** Tweak to add missing Dark Oak and Acacia forestation rites
  - **[Forestation]** Tweak to add custom Forestation rites in the config file
  - **[Moving Earth]** Tweak to disable moving TileEntity (for dupes)
  - **[Moving Earth]** Tweak to disable voiding blocks above the ritual. This will make the ritual stop (fail) when
    there is not enough space above to move the terrain upwards
  - **[Moving Earth]** Tweak refund policy to modify the cases in which the ritual refunds the player
    - **0**: Never refund - even if the ritual fails to move terrain, even by 1 block, it won't refund the player
    - **1**: Refund if partial - if the ritual does not move the blocks all the way up, it will refund the player
    - **2**: Refund on fail - only refund the player when the ritual could not move any block
  - **[Moving Earth]** Tweak to configure a blacklist of blockstates that the ritual should not move
  - **[Moving Earth]** Tweak to configure indicators of failure (smoke particles and sounds) will be generated near the
    unmovable block
  - **[Teleportation Rites]** (Waystone, Creature Waystone and Entity Transposition) Tweak to charge extra altar power for each teleported entity, growing with the distance (linear or exponential, per block or per chunk), with a configurable cap
  - **[Teleportation Rites]** Tweak to charge a flat amount of extra altar power for cross-dimensional teleportation, or to disable it entirely
  - **[Teleportation Rites]** Tweak to scale the extra cost differently when the teleported entity is a player or any other entity
  - **[Teleportation Rites]** Tweak to remove the fixed power cost of teleportation rites (the 3000 power of the Entity Transposition rite)
  - **[Prior Incarnation]** Tweak to completely remove this rite from the game (useful if a there's a conflicting mod or one that provides the same or better functionality is installed)
- **Potions**
  - **[Common]** Elytra cannot be used while resized (enabled by default)
  - **[Common]** Add all missing potion effects Icons and Descriptions
  - **[Mortal Coil]** Tweak to spare spectators from dying
  - **[Ill Fitting]** Tweak to configure minimum amplifier to remove armor cursed with Curse of Binding (can be tweaked to prevent removing such armor entirely)
- **Transformations**
  - **[Common]** Elytra cannot be used while transformed (enabled by default)
  - **[Common]** Tweak to preserve HP percentage on transformation that change players' HP
  - **[Vampire]** Tweak to configure certain dimension to always be "night" so that vampires are always safe there
  - **[Werewolf]** Tweak to prevent Werewolf transformation to remove armor with Curse of Binding. They can take configurable amount of damage if they happen to wear any armor. WARN: having this enabled with keepInventory can lead to death loops
  - **[Werewolf]** Tweak to configure certain dimension to always be "full moon", forcing transformations. Useful with space mods that add the Moon/Luna as a dimension, or for dimension mods like Twilight Forest or The Midnight
  - **[Werewolf]** Tweak to configure certain dimension to never be "full moon". Useful for space mods that add planets that are far away from the solar system/The Overworld 


### New Content
- **New Rites**
  - Add Forestation rites (Dark Oak and Acacia), enabled by default
- **New Creature Powers** (all disabled by default)
  - **Cave Spider**
    - Can do everything Spiders can
    - Passive: Resistance to poison, attacking has a chance to poison the victim
  - **Enderman**
    - Passive: takes damage while touching water and while standing in the rain. Seek shelter!
  - **Endermite**
    - Passive: cancels the chance of spawning an Endermite when using an Ender pearl. Attacking endermen will spawn endermites to attack it
  - **Evoker**
    - Being an undead, has the sun allergy
    - Passive: attacking an enemy will summon a temporary Vex that attacks the target
  - **Guardian**
    - Passive: When player runs out of air underwater, a charge is spent and air meter is fully replenished
  - **Hobgoblin**
    - Active: Gives Haste II for 15 seconds
  - **Husk**
    - Being an undead, has the sun allergy
    - Passive: Immune to hunger potion effect
    - Active: Spends a charge to completely refill hunger bar and saturation
  - **Parrot**
    - Active: Spends a charge to play a random sound: a Spider noise, Creeper Fuse or Zombie noise. Scare your friends!
  - **Polar Bear**
    - Passive: Player swims faster
    - Active: Gives Water Breathing I and Strength II for 30 seconds
  - **Rabbit**
    - Passive: Halves fall damage, consuming infusion energy for each saves HP
    - Active: Gives Jump Boost
  - **Shulker**
    - Passive: Consumes a charge to negate a Levitation status effect, also completely negates fall damage
    - Active: Gives levitation status effect, stops as soon as the player stops using the Witch's Hand
  - **Stray**
    - Being an undead, has the sun allergy
    - Passive: When player runs out of air underwater, a charge is spent and air meter is fully replenished
    **Undead**: They now burn in the sun (players with a power of any undead will gain sun allergy and burn in the sunlight)
  - **Vex**
    - Passive: Takes and Deals double damage
    - Active: Player becomes intangible for a short time
  - **Zombie**
    - Passive: Inverted healing: Regeneration damages players with the Zombie creature power, up to 0.5 hearths. Poison regenerates HP instead


### Integrations
- **Baubles**
  - **[Charm of Fanciful Thinking]**
    - Can be worn as a Bauble (CHARM).
    - Protects you from Nightmares' attacks
  - **[Moon Charm]**
    - Can be worn as a Bauble (CHARM)
    - Will prevent Werewolf transformations
    - Must be unequipped in order to force transformations
  - **[Overworld Infusion]**
    - Can knockback players that are wearing Baubles made out of metal (for example, Moon Charms)
  - **[Spirit World]**
    - Ability to decide which items can go to and from the spirit world. Included support for 'Bring me the Rings' addon

- **Cosmetic Armor Reworked**
  - **[Spirit World]**
    - Ability to decide which items can go to and from the spirit world. Included support for 'Bring me the Rings' addon

- **CraftTweaker**
    - **[Altar]** 
        - Register or un-register Blocks nearby the altar that can power the Altar (power sources)
        - Register or un-register Altar Boosters
        - Register or un-register Altar Placed Items
    - **[Bark Belt]**
        - Customize blocks on which the player can stand on to recharge
    - **[Brazier]**
        - Custom recipes (Summoning, Potion Effects, Graveyard Myst)![img.png](img.png)
    - **[Brew of Erosion]**
        - Customize what the brew can mine, destroy or ignore, including a maximum harvest level
    - **[Brew of Flowers]**
        - Customize which flowers can spawn in which biome types
    - **[Custom Rites]**
        - Create brand-new Circle Magic rites using Zenscript
    - **[Custom Creature Powers]**
        - Manage existing creature powers for Infernal Infusion absorbed creatures
        - Add or remove creature powers for any entity
        - Create brand new powers using Zenscript and assign to any entity
    - **[Distillery]**
        - Custom recipes
    - **[Kettle]**
        - Add / Remove Heat sources (blocks that placed underneath it provide heat)
        - Custom recipes
    - **[Witch's Cauldron]** 
        - Add / Remove Heat sources (blocks that placed underneath it provide heat)
        - Custom recipes
    - **[Hobgoblin trades]** 
        - Customize trades and various aspects related to them
    - **[Mutandis]** 
        - Custom mutations (Grass-type, Clay-type and plants)
    - **[Overworld Infusion]**
        - Metal Items (items that can be pulled from the ground. Entities using them can be disarmed or knockbacked)
        - Custom throwables (blocks that can be thrown as rocks)
        - Custom ore transformations (ingots can be extracted from such blocks, leaving stone behind)
        - Metal entities (entities that are considered made out of metal and can be knockbacked)
    - **[Spectral Familiar]**
        - Custom sniffs. Can be used to specify a item <--> block relationship. Make it sniff the item, it tries to find the block
    - **[Rites]**
        - Custom Rites, including:
          - Sacrifices
          - Altar Power
          - Effects
          - Position in the book
          - Required Coven
          - More, see Wiki for more info
    - **[Coven Quests]** 
        - Custom Coven Quests, including:
          - Goal
          - Requirements
            - Familiar (generic or specific type)
            - Infusion (generic or specific type)
            - Bottling Skill
            - Progress unlocked through the Progress API
            - Custom, see Wiki for more info
          - Chance of being selected
          - Custom 'not interested', 'quest accepted' and 'quest completed' messages (localizable)
          - More, see Wiki for more info
    - **[Spinning Wheel]** 
        - Custom recipes
    - **[Spirit World]** 
        - Select which item to keep when traveling to and from the Spirit World. Includes compat for Baubles, Bring me the Rings and Cosmetic Armor Reworked
    - **[Vampire Transformation]** 
        - Decide which entities can provide blood to Vampire players, how much and up to which level
    - **[Flame Imps]**
        - Customize gifts for each level with custom criteria
        - Customize items that can be donated to them (shinies) and their affection boost
    - **[Player]**
        - Hooks into Witchery extended data to expose various progress and capability of the player so that it can be used to customize recipes and events in CraftTweaker. For example, current form, bottling skill, familiar info, etc. More info on the Wiki

- **Just Enough Items**
  - **[Altar]** Show power sources
  - **[Bark Belt]** Show blocks that can recharge Bark Charges
  - **[Goblin]** Show possible Goblin trades
  - **[Flame Imp]** Show items that the Imp accepts as gifts and their respective affection boost
  - **[Flame Imp]** Show items that the Imp will gift to the player and the level required to have that item gifted (requires Just Enough Resources)
  - **[Mirror]** Show Duplication Grenade recipe
  - **[Mutandis]** Show mutations (grass, clay and plants)
  - **[Sun Collector]** Show Sun Grenade recipe
  - **[Wolf Altar]** Show Moon Charm recipe

- **Just Enough Resources**
  - **[Entities]** Integration to register many entities and their loot in entity drops category

- **The One Probe**
  - **[Altar]** Shows Available power, Max power, Recharge rate and Enhancement Level
  - **[Witch's Cauldron]** Shows whether the cauldron is boiling and has enough power for the current ingredients, among with the ingredients themselves
  - **[Crystal Ball]** Shows Owner and Cooldown
  - **[Hobgoblin]** Shows current profession name
  - **[Flame Imp]** Shows whether the Imp has a contract and with whom, it's trade level and cooldown status (extended information)
  - **[Grassper]** Shows current held item
  - **[Kettle]** Shows if the Kettle has enough power for the recipe and if it's ruined. Also shows inserted items, shows dimension and familiar requirements and, in case of correct recipe, its output.
  - **[Mirror]** Show if the Mirror is the exit for the Overworld.
  - **[Sun Collector]** Show charge progress.
  - **[Statue of Hobgoblin Patron]** Show Owner and worship level.

- **Enchantment Descriptions**
  - Add Enchantment descriptions for all enchantments added by Witchery

- **Quark**
  - Fix Right-click to harvest not spawning Mandrakes from Mandrake crops
  - Fix double-door Quark tweak allowing players to open Rowan Doors for which they do not possess the keys

- **Patchouli**
  - Implement configurable, dynamic, in-depth in-game documentation. Implements almost all features and all content of the Witchery books (except book of biomes)
  - Adds huge amounts of other content, documented directly from the official Witchery Wiki. No more online look-ups to find those Mutating Sprig mutations! Also contains renders of structures and entities.
  - Some secrets are obfuscated in the book. It tracks progress and unlocks pages accordingly, so that new players still have to discover the contents, but once unlocked they remain in the book for easy retrieval

### Performance
- Implement caching for the Altar Power Source map
- Implement caching for the Mutandis plant transformations
- Implement recipe caching for the Witches' Oven smelting recipes

### Commands
- '/witcheryprogress' command: control the progress the player has made into the mod. Currently only used to hide secret Patchouli pages until the player discovers the mechanic themselves.
- '/witcheryblood' command: control the blood reserve of a Vampire player
- 'witcheryskill' command: get and set the bottling skill and throwing skill of a player

### API
- Witchery: Companion provides accessors tens of variables and methods scattered across blocks, items, entities and more. See 'com.smokeythebandicoot.witcherycompanion.api' package for more info
- Witchery: Companion provides a package that contains extensive APIs for many aspects. Companion API stands in the middle between Witchery: Resurrected (where Mixins inject API functionality) and external API users. Companion itself uses the API for things like CraftTweaker integration or Progress. Check wiki for information about how to use Witchery: Companion API
- Witchery: Companion provides an API for the following aspects:
  - **Altar** - Manage power sources, altar boosters, placed items, altar dyeing
  - **Bark Belt** - Manage which blocks can recharge Bark Belt
  - **Brazier** - Custom Recipes
  - **Witch's Cauldron** - Custom Recipes (does not support Custom Rituals yet)
  - **Coven Quests** - Manage custom quests (requirements, goals, messages and more)
  - **Creature Powers** - Manage Infernal Infusion creature powers, select which creatures have which combination of powers, remove existing ones and create brand new ones
  - **Rites** - Custom rites (item sacrifices, altar power, effect, coven requirement, custom requirements)
  - **Distillery** - Custom recipes
  - **Erosion Brew** - Manage which blocks are transformed (eroded) or deleted on impact
  - **Flowers Brew** - Manage spawned flowers
  - **Goblin Trading** - Custom trades
  - **Infernal Imp** - Manage shinies and trades
  - **Kettle** - Custom recipes
  - **Mutandis** - Custom transformations, including dimension requirements
  - **Overworld Infusion** - Manage 'metal' items, throwable blocks, ore transformations, 'metal entities'
  - **Polynesia Charm** - Manage animal trades
  - **Rite of Moving Earth** - Manage unmovable blocks
  - **Spectral Familiar** - Manage ores
  - **Spinning Wheel** - Custom recipes
  - **Spirit World Transfer** - Manage items that can cross to and from the spirit world. Has support for Baubles, Bring me the Rings and Cosmetic Armor Reworked
  - **Treefyd** - Manage boost items
  - **Vampire Blood** - Manage which entities can provide blood to Player Vampires, how much they have and up to which level they can fill the reserve
  - **Witchery Progress**: keep track of player progress within Witchery
  - **Triggered Dispersal**: add support for your own Blocks and TileEntities for Triggered Dispersal brews
  - **Brew Builder**: an API that can build Brews by providing a list of required items depending on the desired effects, their power, dispersal and their modifiers, etc. It is dynamic, meaning that it can provide the correct result even when the user/modpack maker changes or removes Witchery Brews data

### Misc.
- Witchery: Companion implements a Plugin that **automatically downloads Witchery 1.7.10 jar** and puts it in the resourcepacks folder, as it is a required dependency for Witchery: Resurrected
- Witchery: Companion implements a **Progress System**. Tracks what the player does (complete a brew, discover a new recipe, level up as werewolf or vampire) and fires an event. Also supports commands and unlocks pages in Patchouli book, if installed
- Compatible with [CleanroomMC](https://github.com/CleanroomMC/Cleanroom)

### Bugs, Feature Requests and Future Plans
- Refer to [Github issue page](https://github.com/michelegargiulo/Witchery-Companion/issues) to report bugs, check the current progress on the mod, request features or simply ask questions

### Help Wanted
- Fix Owl AI for transporting items
- Brew Bucket item does not exist yet. Needs implementation. Will make possible to move brews between cauldrons
- Groovyscript Integration
- Cubic Chunks has multiple incompatibilities
