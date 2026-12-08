package com.adeahejshshsh.specialisedcells;

import appeng.api.ids.AEItemIds;
import com.adeahejshshsh.specialisedcells.items.ItemEnchantedBookCell;
import com.adeahejshshsh.specialisedcells.items.ItemOreCell;
import com.adeahejshshsh.specialisedcells.items.ItemTagBasedCell;
import com.adeahejshshsh.specialisedcells.items.ItemTagWrapper;
import com.adeahejshshsh.specialisedcells.items.ItemUniversalCell;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SCItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SpecialisedCells.MODID);
    /** 仅在前置 MEGA Cells 安装时注册（1M~256M 专用元件） */
    public static final DeferredRegister.Items MEGA_ITEMS = DeferredRegister.createItems(SpecialisedCells.MODID);
    /** 仅在 AE2Things 安装时注册（1k~256k 通用磁盘） */
    public static final DeferredRegister.Items AE2THINGS_ITEMS = DeferredRegister.createItems(SpecialisedCells.MODID);
    /** 仅在 AE2MEGAThings 安装时注册（1M~256M 通用磁盘） */
    public static final DeferredRegister.Items AE2MEGATHINGS_ITEMS = DeferredRegister.createItems(SpecialisedCells.MODID);

    public static final ItemLike CELL_COMPONENT_1K = item(AEItemIds.CELL_COMPONENT_1K);
    public static final ItemLike CELL_COMPONENT_4K = item(AEItemIds.CELL_COMPONENT_4K);
    public static final ItemLike CELL_COMPONENT_16K = item(AEItemIds.CELL_COMPONENT_16K);
    public static final ItemLike CELL_COMPONENT_64K = item(AEItemIds.CELL_COMPONENT_64K);
    public static final ItemLike CELL_COMPONENT_256K = item(AEItemIds.CELL_COMPONENT_256K);


    public static final ItemLike MEGA_COMPONENT_1M = item(Identifier.fromNamespaceAndPath("megacells", "cell_component_1m"));
    public static final ItemLike MEGA_COMPONENT_4M = item(Identifier.fromNamespaceAndPath("megacells", "cell_component_4m"));
    public static final ItemLike MEGA_COMPONENT_16M = item(Identifier.fromNamespaceAndPath("megacells", "cell_component_16m"));
    public static final ItemLike MEGA_COMPONENT_64M = item(Identifier.fromNamespaceAndPath("megacells", "cell_component_64m"));
    public static final ItemLike MEGA_COMPONENT_256M = item(Identifier.fromNamespaceAndPath("megacells", "cell_component_256m"));

    public static final DeferredItem<Item> ARMORY_CELL_HOUSING = ITEMS.registerItem("armory_cell_housing", Item::new);
    public static final DeferredItem<Item> ARMORY_CELL_1K = ITEMS.registerItem("armory_cell_1k", props -> new ItemTagBasedCell(props, 1.5, 16, 31, 1, SCTags.ARMORY_CELL_STORABLE, CELL_COMPONENT_1K, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_CELL_4K = ITEMS.registerItem("armory_cell_4k", props -> new ItemTagBasedCell(props, 2, 32, 31, 4, SCTags.ARMORY_CELL_STORABLE, CELL_COMPONENT_4K, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_CELL_16K = ITEMS.registerItem("armory_cell_16k", props -> new ItemTagBasedCell(props, 2.5, 48, 31, 16, SCTags.ARMORY_CELL_STORABLE, CELL_COMPONENT_16K, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_CELL_64K = ITEMS.registerItem("armory_cell_64k", props -> new ItemTagBasedCell(props, 3.0, 64, 31, 64, SCTags.ARMORY_CELL_STORABLE, CELL_COMPONENT_64K, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_CELL_256K = ITEMS.registerItem("armory_cell_256k", props -> new ItemTagBasedCell(props, 3.5, 80, 31, 256, SCTags.ARMORY_CELL_STORABLE, CELL_COMPONENT_256K, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_CELL_1M = MEGA_ITEMS.registerItem("armory_cell_1m", props -> new ItemTagBasedCell(props, 3.0, 256, 31, 1024, SCTags.ARMORY_CELL_STORABLE, MEGA_COMPONENT_1M, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_CELL_4M = MEGA_ITEMS.registerItem("armory_cell_4m", props -> new ItemTagBasedCell(props, 3.5, 256, 31, 4096, SCTags.ARMORY_CELL_STORABLE, MEGA_COMPONENT_4M, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_CELL_16M = MEGA_ITEMS.registerItem("armory_cell_16m", props -> new ItemTagBasedCell(props, 4.0, 256, 31, 16384, SCTags.ARMORY_CELL_STORABLE, MEGA_COMPONENT_16M, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_CELL_64M = MEGA_ITEMS.registerItem("armory_cell_64m", props -> new ItemTagBasedCell(props, 4.5, 256, 31, 65536, SCTags.ARMORY_CELL_STORABLE, MEGA_COMPONENT_64M, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_CELL_256M = MEGA_ITEMS.registerItem("armory_cell_256m", props -> new ItemTagBasedCell(props, 5.0, 256, 31, 262144, SCTags.ARMORY_CELL_STORABLE, MEGA_COMPONENT_256M, ARMORY_CELL_HOUSING));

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
    public static final DeferredItem<Item> ENCHANTED_BOOK_CELL_1M = MEGA_ITEMS.registerItem("enchanted_book_cell_1m", props -> new ItemEnchantedBookCell(props, 3.0, 256, 63, 1024, MEGA_COMPONENT_1M, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_CELL_4M = MEGA_ITEMS.registerItem("enchanted_book_cell_4m", props -> new ItemEnchantedBookCell(props, 3.5, 256, 63, 4096, MEGA_COMPONENT_4M, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_CELL_16M = MEGA_ITEMS.registerItem("enchanted_book_cell_16m", props -> new ItemEnchantedBookCell(props, 4.0, 256, 63, 16384, MEGA_COMPONENT_16M, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_CELL_64M = MEGA_ITEMS.registerItem("enchanted_book_cell_64m", props -> new ItemEnchantedBookCell(props, 4.5, 256, 63, 65536, MEGA_COMPONENT_64M, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_CELL_256M = MEGA_ITEMS.registerItem("enchanted_book_cell_256m", props -> new ItemEnchantedBookCell(props, 5.0, 256, 63, 262144, MEGA_COMPONENT_256M, ENCHANTED_BOOK_CELL_HOUSING));

    public static final DeferredItem<Item> ORE_CELL_HOUSING = ITEMS.registerItem("ore_cell_housing", Item::new);
    public static final DeferredItem<Item> ORE_CELL_1K = ITEMS.registerItem("ore_cell_1k", props -> new ItemOreCell(props, 1, 8, 63, 1, SCTags.ORE_CELL_STORABLE, CELL_COMPONENT_1K, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_CELL_4K = ITEMS.registerItem("ore_cell_4k", props -> new ItemOreCell(props, 1.5, 32, 63, 4, SCTags.ORE_CELL_STORABLE, CELL_COMPONENT_4K, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_CELL_16K = ITEMS.registerItem("ore_cell_16k", props -> new ItemOreCell(props, 2, 64, 63, 16, SCTags.ORE_CELL_STORABLE, CELL_COMPONENT_16K, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_CELL_64K = ITEMS.registerItem("ore_cell_64k", props -> new ItemOreCell(props, 2.5, 128, 63, 64, SCTags.ORE_CELL_STORABLE, CELL_COMPONENT_64K, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_CELL_256K = ITEMS.registerItem("ore_cell_256k", props -> new ItemOreCell(props, 3.0, 256, 63, 256, SCTags.ORE_CELL_STORABLE, CELL_COMPONENT_256K, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_CELL_1M = MEGA_ITEMS.registerItem("ore_cell_1m", props -> new ItemOreCell(props, 3.0, 256, 63, 1024, SCTags.ORE_CELL_STORABLE, MEGA_COMPONENT_1M, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_CELL_4M = MEGA_ITEMS.registerItem("ore_cell_4m", props -> new ItemOreCell(props, 3.5, 256, 63, 4096, SCTags.ORE_CELL_STORABLE, MEGA_COMPONENT_4M, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_CELL_16M = MEGA_ITEMS.registerItem("ore_cell_16m", props -> new ItemOreCell(props, 4.0, 256, 63, 16384, SCTags.ORE_CELL_STORABLE, MEGA_COMPONENT_16M, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_CELL_64M = MEGA_ITEMS.registerItem("ore_cell_64m", props -> new ItemOreCell(props, 4.5, 256, 63, 65536, SCTags.ORE_CELL_STORABLE, MEGA_COMPONENT_64M, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_CELL_256M = MEGA_ITEMS.registerItem("ore_cell_256m", props -> new ItemOreCell(props, 5.0, 256, 63, 262144, SCTags.ORE_CELL_STORABLE, MEGA_COMPONENT_256M, ORE_CELL_HOUSING));


    public static final ItemLike AE2THINGS_DISK_1K = item(Identifier.fromNamespaceAndPath("ae2things", "disk_drive_1k"));
    public static final ItemLike AE2THINGS_DISK_4K = item(Identifier.fromNamespaceAndPath("ae2things", "disk_drive_4k"));
    public static final ItemLike AE2THINGS_DISK_16K = item(Identifier.fromNamespaceAndPath("ae2things", "disk_drive_16k"));
    public static final ItemLike AE2THINGS_DISK_64K = item(Identifier.fromNamespaceAndPath("ae2things", "disk_drive_64k"));
    public static final ItemLike AE2THINGS_DISK_256K = item(Identifier.fromNamespaceAndPath("ae2things", "disk_drive_256k"));
    public static final ItemLike AE2MEGA_DISK_1M = item(Identifier.fromNamespaceAndPath("ae2_mega_things", "item_disk_drive_1m"));
    public static final ItemLike AE2MEGA_DISK_4M = item(Identifier.fromNamespaceAndPath("ae2_mega_things", "item_disk_drive_4m"));
    public static final ItemLike AE2MEGA_DISK_16M = item(Identifier.fromNamespaceAndPath("ae2_mega_things", "item_disk_drive_16m"));
    public static final ItemLike AE2MEGA_DISK_64M = item(Identifier.fromNamespaceAndPath("ae2_mega_things", "item_disk_drive_64m"));
    public static final ItemLike AE2MEGA_DISK_256M = item(Identifier.fromNamespaceAndPath("ae2_mega_things", "item_disk_drive_256m"));

    public static final DeferredItem<Item> ARMORY_UNIVERSAL_DISK_1K = AE2THINGS_ITEMS.registerItem("armory_universal_disk_1k", props -> new ItemUniversalCell(props, 1.5, 1, key -> key.isTagged(SCTags.ARMORY_CELL_STORABLE), AE2THINGS_DISK_1K, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_UNIVERSAL_DISK_4K = AE2THINGS_ITEMS.registerItem("armory_universal_disk_4k", props -> new ItemUniversalCell(props, 2.0, 4, key -> key.isTagged(SCTags.ARMORY_CELL_STORABLE), AE2THINGS_DISK_4K, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_UNIVERSAL_DISK_16K = AE2THINGS_ITEMS.registerItem("armory_universal_disk_16k", props -> new ItemUniversalCell(props, 2.5, 16, key -> key.isTagged(SCTags.ARMORY_CELL_STORABLE), AE2THINGS_DISK_16K, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_UNIVERSAL_DISK_64K = AE2THINGS_ITEMS.registerItem("armory_universal_disk_64k", props -> new ItemUniversalCell(props, 3.0, 64, key -> key.isTagged(SCTags.ARMORY_CELL_STORABLE), AE2THINGS_DISK_64K, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_UNIVERSAL_DISK_256K = AE2THINGS_ITEMS.registerItem("armory_universal_disk_256k", props -> new ItemUniversalCell(props, 3.5, 256, key -> key.isTagged(SCTags.ARMORY_CELL_STORABLE), AE2THINGS_DISK_256K, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_UNIVERSAL_DISK_1M = AE2MEGATHINGS_ITEMS.registerItem("armory_universal_disk_1m", props -> new ItemUniversalCell(props, 3.0, 1024, key -> key.isTagged(SCTags.ARMORY_CELL_STORABLE), AE2MEGA_DISK_1M, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_UNIVERSAL_DISK_4M = AE2MEGATHINGS_ITEMS.registerItem("armory_universal_disk_4m", props -> new ItemUniversalCell(props, 3.5, 4096, key -> key.isTagged(SCTags.ARMORY_CELL_STORABLE), AE2MEGA_DISK_4M, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_UNIVERSAL_DISK_16M = AE2MEGATHINGS_ITEMS.registerItem("armory_universal_disk_16m", props -> new ItemUniversalCell(props, 4.0, 16384, key -> key.isTagged(SCTags.ARMORY_CELL_STORABLE), AE2MEGA_DISK_16M, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_UNIVERSAL_DISK_64M = AE2MEGATHINGS_ITEMS.registerItem("armory_universal_disk_64m", props -> new ItemUniversalCell(props, 4.5, 65536, key -> key.isTagged(SCTags.ARMORY_CELL_STORABLE), AE2MEGA_DISK_64M, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ARMORY_UNIVERSAL_DISK_256M = AE2MEGATHINGS_ITEMS.registerItem("armory_universal_disk_256m", props -> new ItemUniversalCell(props, 5.0, 262144, key -> key.isTagged(SCTags.ARMORY_CELL_STORABLE), AE2MEGA_DISK_256M, ARMORY_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_UNIVERSAL_DISK_1K = AE2THINGS_ITEMS.registerItem("ore_universal_disk_1k", props -> new ItemUniversalCell(props, 1.5, 1, key -> key.isTagged(SCTags.ORE_CELL_STORABLE), AE2THINGS_DISK_1K, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_UNIVERSAL_DISK_4K = AE2THINGS_ITEMS.registerItem("ore_universal_disk_4k", props -> new ItemUniversalCell(props, 2.0, 4, key -> key.isTagged(SCTags.ORE_CELL_STORABLE), AE2THINGS_DISK_4K, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_UNIVERSAL_DISK_16K = AE2THINGS_ITEMS.registerItem("ore_universal_disk_16k", props -> new ItemUniversalCell(props, 2.5, 16, key -> key.isTagged(SCTags.ORE_CELL_STORABLE), AE2THINGS_DISK_16K, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_UNIVERSAL_DISK_64K = AE2THINGS_ITEMS.registerItem("ore_universal_disk_64k", props -> new ItemUniversalCell(props, 3.0, 64, key -> key.isTagged(SCTags.ORE_CELL_STORABLE), AE2THINGS_DISK_64K, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_UNIVERSAL_DISK_256K = AE2THINGS_ITEMS.registerItem("ore_universal_disk_256k", props -> new ItemUniversalCell(props, 3.5, 256, key -> key.isTagged(SCTags.ORE_CELL_STORABLE), AE2THINGS_DISK_256K, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_UNIVERSAL_DISK_1M = AE2MEGATHINGS_ITEMS.registerItem("ore_universal_disk_1m", props -> new ItemUniversalCell(props, 3.0, 1024, key -> key.isTagged(SCTags.ORE_CELL_STORABLE), AE2MEGA_DISK_1M, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_UNIVERSAL_DISK_4M = AE2MEGATHINGS_ITEMS.registerItem("ore_universal_disk_4m", props -> new ItemUniversalCell(props, 3.5, 4096, key -> key.isTagged(SCTags.ORE_CELL_STORABLE), AE2MEGA_DISK_4M, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_UNIVERSAL_DISK_16M = AE2MEGATHINGS_ITEMS.registerItem("ore_universal_disk_16m", props -> new ItemUniversalCell(props, 4.0, 16384, key -> key.isTagged(SCTags.ORE_CELL_STORABLE), AE2MEGA_DISK_16M, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_UNIVERSAL_DISK_64M = AE2MEGATHINGS_ITEMS.registerItem("ore_universal_disk_64m", props -> new ItemUniversalCell(props, 4.5, 65536, key -> key.isTagged(SCTags.ORE_CELL_STORABLE), AE2MEGA_DISK_64M, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ORE_UNIVERSAL_DISK_256M = AE2MEGATHINGS_ITEMS.registerItem("ore_universal_disk_256m", props -> new ItemUniversalCell(props, 5.0, 262144, key -> key.isTagged(SCTags.ORE_CELL_STORABLE), AE2MEGA_DISK_256M, ORE_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_UNIVERSAL_DISK_1K = AE2THINGS_ITEMS.registerItem("enchanted_book_universal_disk_1k", props -> new ItemUniversalCell(props, 1.5, 1, key -> key.getItem() == Items.ENCHANTED_BOOK, AE2THINGS_DISK_1K, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_UNIVERSAL_DISK_4K = AE2THINGS_ITEMS.registerItem("enchanted_book_universal_disk_4k", props -> new ItemUniversalCell(props, 2.0, 4, key -> key.getItem() == Items.ENCHANTED_BOOK, AE2THINGS_DISK_4K, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_UNIVERSAL_DISK_16K = AE2THINGS_ITEMS.registerItem("enchanted_book_universal_disk_16k", props -> new ItemUniversalCell(props, 2.5, 16, key -> key.getItem() == Items.ENCHANTED_BOOK, AE2THINGS_DISK_16K, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_UNIVERSAL_DISK_64K = AE2THINGS_ITEMS.registerItem("enchanted_book_universal_disk_64k", props -> new ItemUniversalCell(props, 3.0, 64, key -> key.getItem() == Items.ENCHANTED_BOOK, AE2THINGS_DISK_64K, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_UNIVERSAL_DISK_256K = AE2THINGS_ITEMS.registerItem("enchanted_book_universal_disk_256k", props -> new ItemUniversalCell(props, 3.5, 256, key -> key.getItem() == Items.ENCHANTED_BOOK, AE2THINGS_DISK_256K, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_UNIVERSAL_DISK_1M = AE2MEGATHINGS_ITEMS.registerItem("enchanted_book_universal_disk_1m", props -> new ItemUniversalCell(props, 3.0, 1024, key -> key.getItem() == Items.ENCHANTED_BOOK, AE2MEGA_DISK_1M, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_UNIVERSAL_DISK_4M = AE2MEGATHINGS_ITEMS.registerItem("enchanted_book_universal_disk_4m", props -> new ItemUniversalCell(props, 3.5, 4096, key -> key.getItem() == Items.ENCHANTED_BOOK, AE2MEGA_DISK_4M, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_UNIVERSAL_DISK_16M = AE2MEGATHINGS_ITEMS.registerItem("enchanted_book_universal_disk_16m", props -> new ItemUniversalCell(props, 4.0, 16384, key -> key.getItem() == Items.ENCHANTED_BOOK, AE2MEGA_DISK_16M, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_UNIVERSAL_DISK_64M = AE2MEGATHINGS_ITEMS.registerItem("enchanted_book_universal_disk_64m", props -> new ItemUniversalCell(props, 4.5, 65536, key -> key.getItem() == Items.ENCHANTED_BOOK, AE2MEGA_DISK_64M, ENCHANTED_BOOK_CELL_HOUSING));
    public static final DeferredItem<Item> ENCHANTED_BOOK_UNIVERSAL_DISK_256M = AE2MEGATHINGS_ITEMS.registerItem("enchanted_book_universal_disk_256m", props -> new ItemUniversalCell(props, 5.0, 262144, key -> key.getItem() == Items.ENCHANTED_BOOK, AE2MEGA_DISK_256M, ENCHANTED_BOOK_CELL_HOUSING));

    public static final DeferredItem<ItemTagWrapper> TAG_WRAPPER = ITEMS.registerItem("tag_wrapper", ItemTagWrapper::new);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SPECIALISED_CELLS_TAB = SpecialisedCells.CREATIVE_MODE_TABS.register("specialised_cells", () -> CreativeModeTab.builder()
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> ARMORY_CELL_1K.get().getDefaultInstance())
            .title(Component.translatable("itemGroup.specialised_cells"))
            .displayItems((parameters, output) -> {
                for (var register : activeItemRegisters()) {
                    for (DeferredHolder<Item, ? extends Item> entry : register.getEntries()) {
                        if (entry == TAG_WRAPPER) {
                            continue;
                        }
                        output.accept(entry.get());
                    }
                }
            }).build());

    static void init(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        // 前置未安装时整组不注册，物品在游戏里根本不存在
        if (ModList.get().isLoaded("megacells")) {
            MEGA_ITEMS.register(modEventBus);
        }
        if (ModList.get().isLoaded("ae2things")) {
            AE2THINGS_ITEMS.register(modEventBus);
        }
        if (ModList.get().isLoaded("ae2_mega_things")) {
            AE2MEGATHINGS_ITEMS.register(modEventBus);
        }
    }

    /** 当前实际注册的物品注册表（供创造标签页与升级卡注册遍历） */
    public static List<DeferredRegister.Items> activeItemRegisters() {
        var result = new java.util.ArrayList<DeferredRegister.Items>();
        result.add(ITEMS);
        if (ModList.get().isLoaded("megacells")) {
            result.add(MEGA_ITEMS);
        }
        if (ModList.get().isLoaded("ae2things")) {
            result.add(AE2THINGS_ITEMS);
        }
        if (ModList.get().isLoaded("ae2_mega_things")) {
            result.add(AE2MEGATHINGS_ITEMS);
        }
        return result;
    }

    private static ItemLike item(Identifier location) {
        return DeferredItem.createItem(location);
    }
}
