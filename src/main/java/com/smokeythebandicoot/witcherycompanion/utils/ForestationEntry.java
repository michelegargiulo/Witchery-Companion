package com.smokeythebandicoot.witcherycompanion.utils;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * One line of the "additional saplings" config of the Rite of the Forest, parsed without touching any Minecraft class
 * (so it can be unit-tested on its own). Format:
 * <pre>
 *     modid:block[property=value,...]|width|depth[|grid]
 * </pre>
 * The block state is written like W:R writes it in its rites. Width and depth are the surface (in blocks) that the
 * tree needs, and are optional together (default 1|1). "grid" means that the tree only grows from a group of saplings
 * (like Dark Oak, 2x2): the whole width x depth area is filled with saplings.
 */
public final class ForestationEntry {

    public static final int MAX_SIZE = 15;
    private static final Pattern ID_PART = Pattern.compile("[a-z0-9_.\\-/]+");
    private static final Pattern PROP_PART = Pattern.compile("[a-z0-9_.\\-]+");

    public final String blockId;
    public final Map<String, String> properties;
    public final int width;
    public final int depth;
    public final boolean grid;

    private ForestationEntry(String blockId, Map<String, String> properties, int width, int depth, boolean grid) {
        this.blockId = blockId;
        this.properties = properties;
        this.width = width;
        this.depth = depth;
        this.grid = grid;
    }

    /** Block state in the syntax understood by W:R: "modid:block[a=b,c=d]" (no brackets without properties) */
    public String stateString() {
        if (properties.isEmpty()) return blockId;
        StringBuilder sb = new StringBuilder(blockId).append('[');
        boolean first = true;
        for (Map.Entry<String, String> e : properties.entrySet()) {
            if (!first) sb.append(',');
            sb.append(e.getKey()).append('=').append(e.getValue());
            first = false;
        }
        return sb.append(']').toString();
    }

    /** Name that is safe to use in a resource path: "natura_overworld_sapling2_eucalyptus" */
    public String safeName() {
        StringBuilder sb = new StringBuilder(blockId.replace(':', '_').replace('/', '_'));
        for (String value : properties.values()) {
            sb.append('_').append(value);
        }
        return sb.toString();
    }

    /** @throws IllegalArgumentException with a human readable message when the line is not valid */
    public static ForestationEntry parse(String raw) {
        if (raw == null || raw.trim().isEmpty()) throw new IllegalArgumentException("empty entry");
        String[] parts = raw.trim().split("\\|", -1);
        if (parts.length != 1 && parts.length != 3 && parts.length != 4) {
            throw new IllegalArgumentException("expected 'block', 'block|width|depth' or 'block|width|depth|grid'");
        }

        String state = parts[0].trim().toLowerCase(Locale.ROOT);
        String idText = state;
        Map<String, String> props = new LinkedHashMap<>();
        int open = state.indexOf('[');
        if (open != -1) {
            if (!state.endsWith("]")) throw new IllegalArgumentException("missing ']' in the block state");
            idText = state.substring(0, open);
            String inner = state.substring(open + 1, state.length() - 1);
            if (!inner.trim().isEmpty()) {
                for (String pair : inner.split(",", -1)) {
                    String[] kv = pair.split("=", -1);
                    if (kv.length != 2) throw new IllegalArgumentException("invalid property '" + pair + "'");
                    String key = kv[0].trim();
                    String value = kv[1].trim();
                    if (!PROP_PART.matcher(key).matches() || !PROP_PART.matcher(value).matches()) {
                        throw new IllegalArgumentException("invalid property '" + pair + "'");
                    }
                    props.put(key, value);
                }
            }
        }

        String namespace = "minecraft";
        String path = idText.trim();
        int colon = path.indexOf(':');
        if (colon != -1) {
            namespace = path.substring(0, colon);
            path = path.substring(colon + 1);
        }
        if (!ID_PART.matcher(namespace).matches() || !ID_PART.matcher(path).matches()) {
            throw new IllegalArgumentException("invalid block id '" + idText + "'");
        }

        int width = 1;
        int depth = 1;
        boolean grid = false;
        if (parts.length >= 3) {
            width = parseSize(parts[1], "width");
            depth = parseSize(parts[2], "depth");
        }
        if (parts.length == 4) {
            if (!parts[3].trim().equalsIgnoreCase("grid")) {
                throw new IllegalArgumentException("the fourth field can only be 'grid'");
            }
            grid = true;
        }
        return new ForestationEntry(namespace + ":" + path, props, width, depth, grid);
    }

    private static int parseSize(String text, String what) {
        int value;
        try {
            value = Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(what + " '" + text.trim() + "' is not a number");
        }
        if (value < 1 || value > MAX_SIZE) {
            throw new IllegalArgumentException(what + " must be between 1 and " + MAX_SIZE);
        }
        return value;
    }

}
