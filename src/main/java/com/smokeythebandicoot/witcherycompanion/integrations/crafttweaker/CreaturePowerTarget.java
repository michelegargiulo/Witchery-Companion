package com.smokeythebandicoot.witcherycompanion.integrations.crafttweaker;

import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenDoc;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IBlockPos;
import net.minecraft.util.math.RayTraceResult;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenGetter;

import javax.annotation.Nullable;

/** What the player was looking at when a creature power was activated */
@ModOnly(value = "witchery")
@ZenClass("mods.smokeythebandicoot.witcherycompanion.CreaturePowerTarget")
@ZenRegister
public class CreaturePowerTarget {

    private final RayTraceResult hit;

    public CreaturePowerTarget(RayTraceResult hit) {
        this.hit = hit;
    }

    @ZenGetter("isBlock")
    @ZenDoc(value = "True if the target is a block (see blockPos and side)")
    public boolean isBlock() {
        return hit.typeOfHit == RayTraceResult.Type.BLOCK;
    }

    @ZenGetter("isEntity")
    @ZenDoc(value = "True if the target is a creature or another entity (see entity)")
    public boolean isEntity() {
        return hit.typeOfHit == RayTraceResult.Type.ENTITY;
    }

    @ZenGetter("blockPos")
    @ZenDoc(value = "Position of the block that was hit. Null if the target is not a block")
    @Nullable
    public IBlockPos getBlockPos() {
        return isBlock() && hit.getBlockPos() != null ? CraftTweakerMC.getIBlockPos(hit.getBlockPos()) : null;
    }

    @ZenGetter("side")
    @ZenDoc(value = "Face of the block that was hit: \"down\", \"up\", \"north\", \"south\", \"west\" or \"east\". Null if the target is not a block")
    @Nullable
    public String getSide() {
        return isBlock() && hit.sideHit != null ? hit.sideHit.getName() : null;
    }

    @ZenGetter("entity")
    @ZenDoc(value = "The entity that was hit. Null if the target is not an entity")
    @Nullable
    public IEntity getEntity() {
        return isEntity() && hit.entityHit != null ? CraftTweakerMC.getIEntity(hit.entityHit) : null;
    }

    @ZenGetter("hitX")
    @ZenDoc(value = "X coordinate of the exact point that was hit")
    public double getHitX() {
        return hit.hitVec == null ? 0 : hit.hitVec.x;
    }

    @ZenGetter("hitY")
    @ZenDoc(value = "Y coordinate of the exact point that was hit")
    public double getHitY() {
        return hit.hitVec == null ? 0 : hit.hitVec.y;
    }

    @ZenGetter("hitZ")
    @ZenDoc(value = "Z coordinate of the exact point that was hit")
    public double getHitZ() {
        return hit.hitVec == null ? 0 : hit.hitVec.z;
    }

}
