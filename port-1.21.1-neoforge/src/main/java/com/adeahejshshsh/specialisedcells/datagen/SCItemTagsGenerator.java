package com.adeahejshshsh.specialisedcells.datagen;

import appeng.api.ids.AEItemIds;
import com.adeahejshshsh.specialisedcells.SCTags;
import com.adeahejshshsh.specialisedcells.SpecialisedCells;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.concurrent.CompletableFuture;

@ParametersAreNonnullByDefault
public class SCItemTagsGenerator extends ItemTagsProvider {
    // 1.21 起使用 c: 公共标签命名空间
    private static final ResourceLocation TOOLS_PAXELS = ResourceLocation.fromNamespaceAndPath("c", "tools/paxels");
    private static final ResourceLocation TOOLS_WRENCHES = ResourceLocation.fromNamespaceAndPath("c", "tools/wrench");
    private static final ResourceLocation WRENCHES = ResourceLocation.fromNamespaceAndPath("c", "wrenches");
    private static final ResourceLocation QUARTZ_KNIFE = ResourceLocation.fromNamespaceAndPath("ae2", "knife");
    private static final ResourceLocation STORAGE_BLOCKS_RAW_PREFIX = ResourceLocation.fromNamespaceAndPath("c",
            "storage_blocks/raw_");

    public SCItemTagsGenerator(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider,
            CompletableFuture<TagLookup<Block>> pBlockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, SpecialisedCells.MODID, existingFileHelper);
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
                    .addOptionalTag(tagKey(ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/raw_" + metal)));
        }
        for (String metal : new String[] { "aquite", "charoite", "falsite", "ventium", "horizonite" }) {
            tag(SCTags.STORAGE_BLOCKS_RAW_MATERIALS)
                    .addOptionalTag(tagKey(ResourceLocation.fromNamespaceAndPath("blue_skies",
                            "storage_blocks/raw_" + metal)));
        }
    }

    private static TagKey<Item> tagKey(ResourceLocation location) {
        return TagKey.create(net.minecraft.core.registries.Registries.ITEM, location);
    }

    public static Item item(ResourceLocation location) {
        return BuiltInRegistries.ITEM.get(location);
    }
}
