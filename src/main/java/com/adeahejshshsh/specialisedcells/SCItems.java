package com.adeahejshshsh.specialisedcells;

import appeng.api.ids.AEItemIds;
import com.adeahejshshsh.specialisedcells.items.ItemEnchantedBookCell;
import com.adeahejshshsh.specialisedcells.items.ItemOreCell;
import com.adeahejshshsh.specialisedcells.items.ItemTagBasedCell;
import com.adeahejshshsh.specialisedcells.items.ItemTagWrapper;
import com.adeahejshshsh.specialisedcells.items.ItemUnlimitedCell;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

public class SCItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SpecialisedCells.MODID);

    public static final ItemLike CELL_COMPONENT_1K = item(AEItemIds.CELL_COMPONENT_1K);
    public static final ItemLike CELL_COMPONENT_4K = item(AEItemIds.CELL_COMPONENT_4K);
    public static final ItemLike CELL_COMPONENT_16K = item(AEItemIds.CELL_COMPONENT_16K);
    public static final ItemLike CELL_COMPONENT_64K = item(AEItemIds.CELL_COMPONENT_64K);
    public static final ItemLike CELL_COMPONENT_256K = item(AEItemIds.CELL_COMPONENT_256K);

    public static final DeferredItem<Item> ARMORY_CELL_HOUSING = ITEMS.registerItem("armory_cell_housing", Item::new);
    public static final DeferredItem<Item> ARMORY_CELL_1K = ITEMS.registerItem("armory_cell_1k", props -> new ItemTagBasedCell(props, 1.5, 16, 31, 1, SCTags.ARMORY_CELL_STORABLE, CELL_COMPONENT_1K, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_CELL_4K = ITEMS.registerItem("armory_cell_4k", props -> new ItemTagBasedCell(props, 2, 32, 31, 4, SCTags.ARMORY_CELL_STORABLE, CELL_COMPONENT_4K, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_CELL_16K = ITEMS.registerItem("armory_cell_16k", props -> new ItemTagBasedCell(props, 2.5, 48, 31, 16, SCTags.ARMORY_CELL_STORABLE, CELL_COMPONENT_16K, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_CELL_64K = ITEMS.registerItem("armory_cell_64k", props -> new ItemTagBasedCell(props, 3.0, 64, 31, 64, SCTags.ARMORY_CELL_STORABLE, CELL_COMPONENT_64K, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_CELL_256K = ITEMS.registerItem("armory_cell_256k", props -> new ItemTagBasedCell(props, 3.5, 80, 31, 256, SCTags.ARMORY_CELL_STORABLE, CELL_COMPONENT_256K, ARMORY_CELL_HOUSING));

    public static final DeferredItem<Item> ENCHANTED_BOOK_CELL_HOUSING = ITEMS.registerItem("enchanted_book_cell_housing", props -> new Item(props) {
        @Override
        public boolean isFoil(@NotNull ItemStack pStack) {
            return true;
        }
    });
    public static final DeferredItem<Item> ENCHANTED_BOOK_CELL_1K = ITEMS.registerItem("enchanted_book_cell_1k", props -> new ItemEnchantedBookCell(props, 1.5, 16, 63, 1, CELL_COMPONENT_1K, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_CELL_4K = ITEMS.registerItem("enchanted_book_cell_4k", props -> new ItemEnchantedBookCell(props, 2, 32, 63, 4, CELL_COMPONENT_4K, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_CELL_16K = ITEMS.registerItem("enchanted_book_cell_16k", props -> new ItemEnchantedBookCell(props, 2.5, 48, 63, 16, CELL_COMPONENT_16K, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_CELL_64K = ITEMS.registerItem("enchanted_book_cell_64k", props -> new ItemEnchantedBookCell(props, 3.0, 64, 63, 64, CELL_COMPONENT_64K, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_CELL_256K = ITEMS.registerItem("enchanted_book_cell_256k", props -> new ItemEnchantedBookCell(props, 3.5, 80, 63, 256, CELL_COMPONENT_256K, ENCHANTED_BOOK_CELL_HOUSING));

    public static final DeferredItem<Item> ORE_CELL_HOUSING = ITEMS.registerItem("ore_cell_housing", Item::new);
    public static final DeferredItem<Item> ORE_CELL_1K = ITEMS.registerItem("ore_cell_1k", props -> new ItemOreCell(props, 1, 8, 63, 1, SCTags.ORE_CELL_STORABLE, CELL_COMPONENT_1K, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_CELL_4K = ITEMS.registerItem("ore_cell_4k", props -> new ItemOreCell(props, 1.5, 32, 63, 4, SCTags.ORE_CELL_STORABLE, CELL_COMPONENT_4K, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_CELL_16K = ITEMS.registerItem("ore_cell_16k", props -> new ItemOreCell(props, 2, 64, 63, 16, SCTags.ORE_CELL_STORABLE, CELL_COMPONENT_16K, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_CELL_64K = ITEMS.registerItem("ore_cell_64k", props -> new ItemOreCell(props, 2.5, 128, 63, 64, SCTags.ORE_CELL_STORABLE, CELL_COMPONENT_64K, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_CELL_256K = ITEMS.registerItem("ore_cell_256k", props -> new ItemOreCell(props, 3.0, 256, 63, 256, SCTags.ORE_CELL_STORABLE, CELL_COMPONENT_256K, ORE_CELL_HOUSING));

    public static final DeferredItem<Item> UNLIMITED_DISK_HOUSING = ITEMS.registerItem("unlimited_disk_housing", Item::new);
    public static final DeferredItem<Item> UNLIMITED_DISK_1K = ITEMS.registerItem("unlimited_disk_1k", props -> new ItemUnlimitedCell(props, 1.5, 1, CELL_COMPONENT_1K, UNLIMITED_DISK_HOUSING));
    public static final DeferredItem<Item> UNLIMITED_DISK_4K = ITEMS.registerItem("unlimited_disk_4k", props -> new ItemUnlimitedCell(props, 2.0, 4, CELL_COMPONENT_4K, UNLIMITED_DISK_HOUSING));
    public static final DeferredItem<Item> UNLIMITED_DISK_16K = ITEMS.registerItem("unlimited_disk_16k", props -> new ItemUnlimitedCell(props, 2.5, 16, CELL_COMPONENT_16K, UNLIMITED_DISK_HOUSING));
    public static final DeferredItem<Item> UNLIMITED_DISK_64K = ITEMS.registerItem("unlimited_disk_64k", props -> new ItemUnlimitedCell(props, 3.0, 64, CELL_COMPONENT_64K, UNLIMITED_DISK_HOUSING));
    public static final DeferredItem<Item> UNLIMITED_DISK_256K = ITEMS.registerItem("unlimited_disk_256k", props -> new ItemUnlimitedCell(props, 3.5, 256, CELL_COMPONENT_256K, UNLIMITED_DISK_HOUSING));

    public static final DeferredItem<ItemTagWrapper> TAG_WRAPPER = ITEMS.registerItem("tag_wrapper", ItemTagWrapper::new);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SPECIALISED_CELLS_TAB = SpecialisedCells.CREATIVE_MODE_TABS.register("specialised_cells", () -> CreativeModeTab.builder()
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> ARMORY_CELL_1K.get().getDefaultInstance())
            .title(Component.translatable("itemGroup.specialised_cells"))
            .displayItems((parameters, output) -> {
                for (DeferredHolder<Item, ? extends Item> entry : ITEMS.getEntries()) {
                    if (entry == TAG_WRAPPER) {
                        continue;
                    }
                    output.accept(entry.get());
                }
            }).build());

    static void init(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }

    private static ItemLike item(Identifier location) {
        return DeferredItem.createItem(location);
    }
}
