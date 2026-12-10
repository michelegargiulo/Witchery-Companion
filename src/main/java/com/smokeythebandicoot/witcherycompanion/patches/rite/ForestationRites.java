package com.smokeythebandicoot.witcherycompanion.patches.rite;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.smokeythebandicoot.witcherycompanion.WitcheryCompanion;
import com.smokeythebandicoot.witcherycompanion.api.customrite.RiteChain;
import com.smokeythebandicoot.witcherycompanion.config.ModConfig;
import com.smokeythebandicoot.witcherycompanion.utils.ForestationEntry;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.msrandom.witchery.util.WitcheryUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Additional Rites of the Forest. W:R defines them in data (data/witchery/rites/nature/*_forestation.json), one per
 * sapling, and its effect ("witchery:forestation") plants the sapling and applies Bone Meal to it. This class
 * generates more of those rites from the config (and Dark Oak and Acacia, that W:R does not have) and adds them to the
 * rite data that RiteManager is about to parse, right after the last forestation of W:R. The rites are copies of
 * the Rite of the Forest of Oak, so power, circles and the other sacrifices stay the ones of W:R (also if a data pack
 * changes them).
 * <p>
 * The effect itself is patched by RiteEffectForestationMixin, which uses {@link #prepare} and
 * {@link #growsWithBonemeal}.
 */
public final class ForestationRites {

    private static final String TEMPLATE_KEY = "witchery:nature/oak_forestation";
    private static final String[] ANCHORS = {"witchery:hawthorn_forestation", "witchery:alder_forestation",
            "witchery:rowan_forestation", "witchery:jungle_forestation", "witchery:birch_forestation",
            "witchery:spruce_forestation", "witchery:oak_forestation"};
    private static final String GROUP = "witchery:nature";

    /** What the effect needs to know about a sapling that this class added a rite for */
    public static final class Spec {
        public final IBlockState state;
        public final int width;
        public final int depth;
        public final boolean grid;

        Spec(IBlockState state, int width, int depth, boolean grid) {
            this.state = state;
            this.width = width;
            this.depth = depth;
            this.grid = grid;
        }
    }

    /** Written when RiteManager reloads (server thread), read by the rite effect (server thread) */
    private static volatile Map<IBlockState, Spec> specs = Collections.emptyMap();
    private static volatile Set<Block> bonemealBlocks = Collections.emptySet();

    private ForestationRites() {}

    // ------------------------------------------------------------------------------------------------------------
    // Rite data
    // ------------------------------------------------------------------------------------------------------------

    /** Adds the forestation rites to the data. Returns the same map if there is nothing to add */
    public static Map<ResourceLocation, ? extends JsonElement> appendRites(Map<ResourceLocation, ? extends JsonElement> original) {
        specs = Collections.emptyMap();
        bonemealBlocks = Collections.emptySet();

        boolean addVanilla = ModConfig.PatchesConfiguration.RiteEffectsTweaks.ForestationTweaks.forestation_tweakAddDarkOakAndAcacia;
        String[] lines = ModConfig.PatchesConfiguration.RiteEffectsTweaks.ForestationTweaks.forestation_tweakAdditionalSaplings;
        if (!addVanilla && (lines == null || lines.length == 0)) return original;

        JsonElement template = original.get(new ResourceLocation(TEMPLATE_KEY));
        if (template == null || !template.isJsonObject()) {
            WitcheryCompanion.logger.error("Rite of the Forest: {} was not found in the rite data, additional forestation rites are not added", TEMPLATE_KEY);
            return original;
        }

        // Rites to add, in order: (data name, parsed entry)
        List<ForestationEntry> entries = new ArrayList<>();
        if (addVanilla) {
            entries.add(ForestationEntry.parse("minecraft:sapling[type=dark_oak]|2|2|grid"));
            entries.add(ForestationEntry.parse("minecraft:sapling[type=acacia]"));
        }
        if (lines != null) {
            for (String line : lines) {
                if (line == null || line.trim().isEmpty()) continue;
                try {
                    entries.add(ForestationEntry.parse(line));
                } catch (IllegalArgumentException e) {
                    WitcheryCompanion.logger.error("Rite of the Forest: ignoring the sapling '{}': {}", line, e.getMessage());
                }
            }
        }

        Map<ResourceLocation, JsonElement> result = new LinkedHashMap<>(original);
        RiteChain chain = readChain(result);
        String anchor = null;
        for (String candidate : ANCHORS) {
            if (chain.contains(candidate)) {
                anchor = candidate;
                break;
            }
        }
        if (anchor == null) {
            WitcheryCompanion.logger.error("Rite of the Forest: no forestation rite of W:R found in the rite chain, additional forestation rites are not added");
            return original;
        }

        Map<IBlockState, Spec> newSpecs = new HashMap<>();
        Set<Block> newBlocks = new HashSet<>();
        Map<ResourceLocation, JsonObject> newRites = new LinkedHashMap<>();
        Set<String> touchedExisting = new java.util.LinkedHashSet<>();
        Map<String, ResourceLocation> keysById = keysById(result);
        List<String> addedIds = new ArrayList<>();

        for (ForestationEntry entry : entries) {
            String problem = null;
            Block block = null;
            IBlockState state = null;
            Item item = null;
            int meta = 0;

            ResourceLocation blockId = new ResourceLocation(entry.blockId);
            if (!Block.REGISTRY.containsKey(blockId)) {
                problem = "the block does not exist (is the mod installed?)";
            } else {
                block = Block.REGISTRY.getObject(blockId);
                for (Map.Entry<String, String> prop : entry.properties.entrySet()) {
                    IProperty<?> property = block.getBlockState().getProperty(prop.getKey());
                    if (property == null) {
                        problem = "the block has no property '" + prop.getKey() + "'";
                    } else if (!property.parseValue(prop.getValue()).isPresent()) {
                        problem = "'" + prop.getValue() + "' is not a valid value for the property '" + prop.getKey() + "'";
                    }
                }
                if (problem == null) {
                    // The same state that W:R builds from the rite data: the effect looks up the specs by it
                    state = WitcheryUtils.parseBlockState(entry.stateString());
                    item = Item.getItemFromBlock(block);
                    if (item == Items.AIR) problem = "the block has no item to sacrifice";
                    else meta = block.damageDropped(state);
                }
            }
            if (problem != null) {
                WitcheryCompanion.logger.error("Rite of the Forest: ignoring the sapling '{}': {}", entry.stateString(), problem);
                continue;
            }

            String name = entry.safeName() + "_forestation";
            ResourceLocation key = new ResourceLocation("witchery", "nature/" + name);
            for (int i = 2; result.containsKey(key) || newRites.containsKey(key); i++) {
                WitcheryCompanion.logger.warn("Rite of the Forest: {} already exists in the rite data, using a different name", key);
                key = new ResourceLocation("witchery", "nature/" + name + "_" + i);
            }
            String id = "witchery:" + key.getPath().substring("nature/".length());

            for (String changed : chain.insertAfter(anchor, id, GROUP)) {
                if (keysById.containsKey(changed)) touchedExisting.add(changed);
            }
            anchor = id;
            addedIds.add(id);

            JsonObject rite = copyOf(template.getAsJsonObject());
            JsonObject firstIngredient = rite.getAsJsonObject("sacrifices").getAsJsonArray("items").get(0)
                    .getAsJsonObject().getAsJsonObject("ingredient");
            firstIngredient.addProperty("item", item.getRegistryName().toString());
            firstIngredient.addProperty("data", meta);
            rite.getAsJsonObject("result").addProperty("state", entry.stateString());
            if (ModConfig.PatchesConfiguration.RiteEffectsTweaks.ForestationTweaks.forestation_tweakShowAddedRitesInBook) rite.remove("hidden");
            else rite.addProperty("hidden", true);
            newRites.put(key, rite);

            newSpecs.put(state, new Spec(state, entry.width, entry.depth, entry.grid));
            // Saplings of W:R and Blocks.SAPLING are already grown by the effect
            if (block != net.minecraft.init.Blocks.SAPLING) newBlocks.add(block);
        }

        if (newRites.isEmpty()) return original;

        // Neighbours of the new rites get their links rewritten (on a copy, the data of W:R is never modified)
        for (String id : touchedExisting) {
            ResourceLocation key = keysById.get(id);
            JsonObject copy = copyOf(result.get(key).getAsJsonObject());
            writeLinks(copy, chain.get(id));
            result.put(key, copy);
        }
        for (Map.Entry<ResourceLocation, JsonObject> e : newRites.entrySet()) {
            String id = "witchery:" + e.getKey().getPath().substring("nature/".length());
            writeLinks(e.getValue(), chain.get(id));
            result.put(e.getKey(), e.getValue());
        }

        specs = newSpecs;
        bonemealBlocks = newBlocks;
        WitcheryCompanion.logger.info("Rite of the Forest: added {} rite(s): {}", addedIds.size(), addedIds);
        return result;
    }

    private static RiteChain readChain(Map<ResourceLocation, JsonElement> data) {
        RiteChain chain = new RiteChain();
        for (Map.Entry<ResourceLocation, JsonElement> entry : data.entrySet()) {
            ResourceLocation key = entry.getKey();
            int slash = key.getPath().indexOf('/');
            if (slash < 0 || !entry.getValue().isJsonObject()) continue;
            String id = key.getNamespace() + ":" + key.getPath().substring(slash + 1);
            String group = key.getNamespace() + ":" + key.getPath().substring(0, slash);
            JsonElement sorting = entry.getValue().getAsJsonObject().get("sorting");
            String left = null;
            String right = null;
            if (sorting != null && sorting.isJsonObject()) {
                left = asStringOrNull(sorting.getAsJsonObject().get("left"));
                right = asStringOrNull(sorting.getAsJsonObject().get("right"));
            }
            chain.add(id, group, left, right);
        }
        return chain;
    }

    private static Map<String, ResourceLocation> keysById(Map<ResourceLocation, JsonElement> data) {
        Map<String, ResourceLocation> keys = new HashMap<>();
        for (Map.Entry<ResourceLocation, JsonElement> entry : data.entrySet()) {
            ResourceLocation key = entry.getKey();
            int slash = key.getPath().indexOf('/');
            if (slash < 0 || !entry.getValue().isJsonObject()) continue;
            keys.put(key.getNamespace() + ":" + key.getPath().substring(slash + 1), key);
        }
        return keys;
    }

    private static String asStringOrNull(JsonElement element) {
        return element == null || element.isJsonNull() ? null : element.getAsString();
    }

    private static JsonObject copyOf(JsonObject original) {
        return new JsonParser().parse(original.toString()).getAsJsonObject();
    }

    private static void writeLinks(JsonObject riteJson, RiteChain.Node node) {
        JsonElement existing = riteJson.get("sorting");
        JsonObject sorting = existing != null && existing.isJsonObject() ? existing.getAsJsonObject() : new JsonObject();
        sorting.remove("left");
        sorting.remove("right");
        if (node.left != null) sorting.addProperty("left", node.left);
        if (node.right != null) sorting.addProperty("right", node.right);
        riteJson.add("sorting", sorting);
    }

    // ------------------------------------------------------------------------------------------------------------
    // Rite effect
    // ------------------------------------------------------------------------------------------------------------

    /** True for the saplings (other than W:R's and Blocks.SAPLING) that the effect must keep fertilizing until they grow */
    public static boolean growsWithBonemeal(Object block) {
        return block instanceof Block && bonemealBlocks.contains(block);
    }

    /**
     * Called before the effect plants a sapling at pos. If the sapling has a footprint (width x depth, centered on the
     * sapling) and something is in the way, returns false and the sapling is not planted. If the tree needs a group of
     * saplings, the rest of the group is planted here (the effect plants and fertilizes the one at pos right after).
     * Saplings with no spec (the ones of W:R) are not touched.
     */
    public static boolean prepare(World world, BlockPos pos, IBlockState state) {
        Spec spec = specs.get(state);
        if (spec == null) return true;
        // The effect does nothing when the position is solid
        if (world.getBlockState(pos).getMaterial().isSolid()) return true;

        int minX = pos.getX() - (spec.width - 1) / 2;
        int minZ = pos.getZ() - (spec.depth - 1) / 2;
        BlockPos.MutableBlockPos cell = new BlockPos.MutableBlockPos();
        for (int x = minX; x < minX + spec.width; x++) {
            for (int z = minZ; z < minZ + spec.depth; z++) {
                for (int dy = 0; dy <= 1; dy++) {
                    cell.setPos(x, pos.getY() + dy, z);
                    if (dy == 0 && x == pos.getX() && z == pos.getZ()) continue;
                    if (!isFree(world, cell)) return false;
                }
            }
        }

        if (spec.grid) {
            Block block = state.getBlock();
            for (int x = minX; x < minX + spec.width; x++) {
                for (int z = minZ; z < minZ + spec.depth; z++) {
                    if (x == pos.getX() && z == pos.getZ()) continue;
                    cell.setPos(x, pos.getY(), z);
                    if (block.canPlaceBlockAt(world, cell)) {
                        world.setBlockState(cell.toImmutable(), state, 2);
                    }
                }
            }
        }
        return true;
    }

    /** Same test as the effect uses for its own positions: air, or a replaceable block that is not a liquid */
    private static boolean isFree(World world, BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        Block block = state.getBlock();
        return block.isAir(state, world, pos) || (!state.getMaterial().isLiquid() && block.isReplaceable(world, pos));
    }

}
