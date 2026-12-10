package com.smokeythebandicoot.witcherycompanion.api.creaturepower;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * The part of the Creature Powers API that has no Minecraft types: replays a list of "entity -> power" operations on
 * top of a map. Generic so that it can be unit tested with plain strings.
 * @param <I> type of the ids (ResourceLocation in the game)
 * @param <K> type of the keys of the map (the entity class in the game)
 * @param <P> type of the powers (CreaturePower in the game)
 */
public final class PowerOperations {

    private PowerOperations() { }

    /** An operation on the power of an entity: either the entity gets the power with the given id, or it loses its power */
    public static final class Op<I> {
        private final I entityId;
        @Nullable
        private final I powerId;

        /** @param powerId id of the power that the entity gets. Null to remove the power of the entity */
        public Op(I entityId, @Nullable I powerId) {
            this.entityId = entityId;
            this.powerId = powerId;
        }

        public I getEntityId() {
            return entityId;
        }

        @Nullable
        public I getPowerId() {
            return powerId;
        }

        public boolean isRemoval() {
            return powerId == null;
        }

        @Override
        public String toString() {
            return isRemoval() ? "remove(" + entityId + ")" : "associate(" + entityId + " -> " + powerId + ")";
        }
    }

    /**
     * Applies the operations to the map, in order. An operation that cannot be applied is skipped and reported, the
     * others are applied anyway.
     * @param keyOf gives the key of the map for an entity id. Null if the entity does not exist
     * @param powerOf gives the power for a power id. Null if the power does not exist. The caller decides what it is
     *                resolved against: it must NOT read the map that is being modified if the result of an operation
     *                must not depend on the previous ones
     * @return a description of every operation that was skipped
     */
    public static <I, K, P> List<String> apply(Map<K, P> map, Collection<? extends Op<I>> ops,
                                               Function<I, K> keyOf, Function<I, P> powerOf) {
        List<String> problems = new ArrayList<>();
        for (Op<I> op : ops) {
            K key = keyOf.apply(op.getEntityId());
            if (key == null) {
                problems.add(op + " ignored: unknown entity '" + op.getEntityId() + "'");
                continue;
            }
            if (op.isRemoval()) {
                map.remove(key);
                continue;
            }
            P power = powerOf.apply(op.getPowerId());
            if (power == null) {
                problems.add(op + " ignored: unknown creature power '" + op.getPowerId() + "'");
                continue;
            }
            map.put(key, power);
        }
        return problems;
    }

}
