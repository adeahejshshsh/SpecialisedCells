package com.adeahejshshsh.specialisedcells.datagen;

import appeng.api.ids.AEItemIds;
import com.adeahejshshsh.specialisedcells.SCTags;
import com.adeahejshshsh.specialisedcells.SpecialisedCells;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class SCItemTagsGenerator extends ItemTagsProvider {
    private static final Identifier TOOLS_PAXELS = Identifier.fromNamespaceAndPath("c", "tools/paxels");
    private static final Identifier TOOLS_WRENCHES = Identifier.fromNamespaceAndPath("c", "tools/wrench");
    private static final Identifier WRENCHES = Identifier.fromNamespaceAndPath("c", "wrenches");
    private static final Identifier QUARTZ_KNIFE = Identifier.fromNamespaceAndPath("ae2", "knife");

    public SCItemTagsGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, SpecialisedCells.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(SCTags.ARMORY_CELL_STORABLE)
                .addTags(
                        Tags.Items.ARMORS,
                        Tags.Items.TOOLS)
                .add(
                        Items.LEATHER_HORSE_ARMOR,
                        Items.IRON_HORSE_ARMOR,
                        Items.GOLDEN_HORSE_ARMOR,
                        Items.DIAMOND_HORSE_ARMOR,
                        Items.ELYTRA,
                        Items.CARROT_ON_A_STICK,
                        Items.WARPED_FUNGUS_ON_A_STICK,
                        Items.FLINT_AND_STEEL,
                        item(AEItemIds.ENTROPY_MANIPULATOR),
                        item(AEItemIds.CHARGED_STAFF))
                .addOptionalTag(tagKey(TOOLS_PAXELS))
                .addOptionalTag(tagKey(TOOLS_WRENCHES))
                .addOptionalTag(tagKey(WRENCHES))
                .addOptionalTag(tagKey(QUARTZ_KNIFE));

        tag(SCTags.ORE_CELL_STORABLE)
                .addTags(
                        Tags.Items.ORES,
                        Tags.Items.RAW_MATERIALS,
                        SCTags.STORAGE_BLOCKS_RAW_MATERIALS,
                        Tags.Items.DUSTS);

        // copied from ElementalCraft and added to, thanks Sirttas!
        tag(SCTags.STORAGE_BLOCKS_RAW_MATERIALS)
                .addTags(Tags.Items.STORAGE_BLOCKS_RAW_COPPER, Tags.Items.STORAGE_BLOCKS_RAW_IRON,
                        Tags.Items.STORAGE_BLOCKS_RAW_GOLD);
        for (String metal : new String[] {
                "silver", "lead", "tin", "zinc", "aluminum", "nickel", "uranium", "osmium", "desh", "calorite",
                "ostrum", "platinum", "iesnium", "unobtainium", "crimson_iron", "allthemodium", "vibranium",
                "iridium", "titanium", "azure_silver", "antimony", "tungsten", "bauxite" }) {
            tag(SCTags.STORAGE_BLOCKS_RAW_MATERIALS)
                    .addOptionalTag(tagKey(Identifier.fromNamespaceAndPath("c", "storage_blocks/raw_" + metal)));
        }
        for (String metal : new String[] { "aquite", "charoite", "falsite", "ventium", "horizonite" }) {
            tag(SCTags.STORAGE_BLOCKS_RAW_MATERIALS)
                    .addOptionalTag(tagKey(Identifier.fromNamespaceAndPath("blue_skies",
                            "storage_blocks/raw_" + metal)));
        }
    }

    private static TagKey<Item> tagKey(Identifier location) {
        return TagKey.create(Registries.ITEM, location);
    }

    public static Item item(Identifier location) {
        return BuiltInRegistries.ITEM.getValue(location);
    }
}
