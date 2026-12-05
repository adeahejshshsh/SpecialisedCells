package com.adeahejshshsh.specialisedcells;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class SCTags {
    public static final TagKey<Item> ARMORY_CELL_STORABLE = create("armory_cell_storable");
    public static final TagKey<Item> ORE_CELL_STORABLE = create("ore_cell_storable");
    /** 1.21 起 NeoForge 使用 {@code c:} 公共标签命名空间（1.20.x 的 {@code forge:} 已弃用）。 */
    public static final TagKey<Item> STORAGE_BLOCKS_RAW_MATERIALS = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/raw_materials"));

    private static TagKey<Item> create(String name) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SpecialisedCells.MODID, name));
    }
}
