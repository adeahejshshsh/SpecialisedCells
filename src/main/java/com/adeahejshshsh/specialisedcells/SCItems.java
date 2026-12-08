package com.adeahejshshsh.specialisedcells;

import appeng.api.stacks.AEItemKey;
import com.adeahejshshsh.specialisedcells.items.ItemEnchantedBookCell;
import com.adeahejshshsh.specialisedcells.items.ItemOreCell;
import com.adeahejshshsh.specialisedcells.items.ItemSpecialisedCell;
import com.adeahejshshsh.specialisedcells.items.ItemTagBasedCell;
import com.adeahejshshsh.specialisedcells.items.ItemTagWrapper;
import com.adeahejshshsh.specialisedcells.items.ItemUniversalCell;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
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

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * 物品注册。档位由下面的表格驱动：加档位只改表，不用再堆重复的注册语句。
 * 三个可选前置（MEGA Cells / AE2Things / AE2MEGAThings）的物品放在独立注册表里，前置没装时整组不注册。
 */
public final class SCItems {
    private SCItems() {
    }

    // ------------------------------------------------------------------ 注册表

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SpecialisedCells.MODID);
    /** 1M~256M 专用元件：需要 MEGA Cells */
    public static final DeferredRegister.Items MEGA_ITEMS = DeferredRegister.createItems(SpecialisedCells.MODID);
    /** 1k~256k 通用磁盘：需要 AE2Things */
    public static final DeferredRegister.Items AE2THINGS_ITEMS = DeferredRegister.createItems(SpecialisedCells.MODID);
    /** 1M~256M 通用磁盘：需要 AE2MEGAThings */
    public static final DeferredRegister.Items AE2MEGATHINGS_ITEMS = DeferredRegister
            .createItems(SpecialisedCells.MODID);

    // ------------------------------------------------------------------ 档位表

    /** 基础档位（1k ~ 256k）：核心来自 AE2 */
    public static final String[] BASE_TIERS = { "1k", "4k", "16k", "64k", "256k" };
    public static final int[] BASE_KILOBYTES = { 1, 4, 16, 64, 256 };
    private static final double[] BASE_DRAIN = { 1.5, 2.0, 2.5, 3.0, 3.5 };
    /** 矿物元件的基础档位耗电比其他大类略低 */
    private static final double[] ORE_BASE_DRAIN = { 1.0, 1.5, 2.0, 2.5, 3.0 };

    /** 每个新物品类型占用的字节数（基础档位，随档位递增） */
    private static final int[] ARMORY_BYTES_PER_TYPE = { 16, 32, 48, 64, 80 };
    private static final int[] ORE_BYTES_PER_TYPE = { 8, 32, 64, 128, 256 };
    private static final int[] BOOK_BYTES_PER_TYPE = { 16, 32, 48, 64, 80 };

    /** MEGA 档位（1M ~ 256M）：核心来自 MEGA Cells */
    public static final String[] MEGA_TIERS = { "1m", "4m", "16m", "64m", "256m" };
    public static final int[] MEGA_KILOBYTES = { 1024, 4096, 16384, 65536, 262144 };
    private static final double[] MEGA_DRAIN = { 3.0, 3.5, 4.0, 4.5, 5.0 };
    /** MEGA 档位容量足够大，每类型的字节开销统一取 256 */
    private static final int MEGA_BYTES_PER_TYPE = 256;

    // ------------------------------------------------------------------ 外壳与占位物品

    public static final DeferredItem<Item> ARMORY_CELL_HOUSING = ITEMS.register("armory_cell_housing",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ORE_CELL_HOUSING = ITEMS.register("ore_cell_housing",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ENCHANTED_BOOK_CELL_HOUSING = ITEMS.register("enchanted_book_cell_housing",
            () -> new Item(new Item.Properties()) {
                @Override
                public boolean isFoil(@NotNull ItemStack stack) {
                    return true;
                }
            });
    /** 内部占位物：表示一个物品标签，不出现在创造标签页里 */
    public static final DeferredItem<ItemTagWrapper> TAG_WRAPPER = ITEMS.register("tag_wrapper", ItemTagWrapper::new);

    static {
        registerCells();
    }

    // ------------------------------------------------------------------ 注册

    private static void registerCells() {
        for (int i = 0; i < BASE_TIERS.length; i++) {
            String tier = BASE_TIERS[i];
            int kb = BASE_KILOBYTES[i];

            registerArmory(ITEMS, tier, BASE_DRAIN[i], kb, ARMORY_BYTES_PER_TYPE[i], ae2Component(tier));
            registerOre(ITEMS, tier, ORE_BASE_DRAIN[i], kb, ORE_BYTES_PER_TYPE[i], ae2Component(tier));
            registerBook(ITEMS, tier, BASE_DRAIN[i], kb, BOOK_BYTES_PER_TYPE[i], ae2Component(tier));

            registerUniversal(AE2THINGS_ITEMS, "armory_universal_disk_" + tier, BASE_DRAIN[i], kb,
                    key -> key.isTagged(SCTags.ARMORY_CELL_STORABLE), ae2thingsDisk(tier), ARMORY_CELL_HOUSING);
            registerUniversal(AE2THINGS_ITEMS, "ore_universal_disk_" + tier, ORE_BASE_DRAIN[i], kb,
                    key -> key.isTagged(SCTags.ORE_CELL_STORABLE), ae2thingsDisk(tier), ORE_CELL_HOUSING);
            registerUniversal(AE2THINGS_ITEMS, "enchanted_book_universal_disk_" + tier, BASE_DRAIN[i], kb,
                    key -> key.getItem() == Items.ENCHANTED_BOOK, ae2thingsDisk(tier), ENCHANTED_BOOK_CELL_HOUSING);
        }

        for (int i = 0; i < MEGA_TIERS.length; i++) {
            String tier = MEGA_TIERS[i];
            int kb = MEGA_KILOBYTES[i];

            registerArmory(MEGA_ITEMS, tier, MEGA_DRAIN[i], kb, MEGA_BYTES_PER_TYPE, megaComponent(tier));
            registerOre(MEGA_ITEMS, tier, MEGA_DRAIN[i], kb, MEGA_BYTES_PER_TYPE, megaComponent(tier));
            registerBook(MEGA_ITEMS, tier, MEGA_DRAIN[i], kb, MEGA_BYTES_PER_TYPE, megaComponent(tier));

            registerUniversal(AE2MEGATHINGS_ITEMS, "armory_universal_disk_" + tier, MEGA_DRAIN[i], kb,
                    key -> key.isTagged(SCTags.ARMORY_CELL_STORABLE), ae2megaDisk(tier), ARMORY_CELL_HOUSING);
            registerUniversal(AE2MEGATHINGS_ITEMS, "ore_universal_disk_" + tier, MEGA_DRAIN[i], kb,
                    key -> key.isTagged(SCTags.ORE_CELL_STORABLE), ae2megaDisk(tier), ORE_CELL_HOUSING);
            registerUniversal(AE2MEGATHINGS_ITEMS, "enchanted_book_universal_disk_" + tier, MEGA_DRAIN[i], kb,
                    key -> key.getItem() == Items.ENCHANTED_BOOK, ae2megaDisk(tier), ENCHANTED_BOOK_CELL_HOUSING);
        }
    }

    private static void registerArmory(DeferredRegister.Items reg, String tier, double drain, int kb, int bytes,
            ItemLike core) {
        reg.register("armory_cell_" + tier, () -> new ItemTagBasedCell(drain, bytes, 31, kb,
                SCTags.ARMORY_CELL_STORABLE, core, ARMORY_CELL_HOUSING));
    }

    private static void registerOre(DeferredRegister.Items reg, String tier, double drain, int kb, int bytes,
            ItemLike core) {
        reg.register("ore_cell_" + tier, () -> new ItemOreCell(drain, bytes, 63, kb,
                SCTags.ORE_CELL_STORABLE, core, ORE_CELL_HOUSING));
    }

    private static void registerBook(DeferredRegister.Items reg, String tier, double drain, int kb, int bytes,
            ItemLike core) {
        reg.register("enchanted_book_cell_" + tier, () -> new ItemEnchantedBookCell(drain, bytes, 63, kb, core, ENCHANTED_BOOK_CELL_HOUSING));
    }

    private static void registerUniversal(DeferredRegister.Items reg, String id, double drain, int kb,
            Predicate<AEItemKey> allowed, ItemLike core, ItemLike housing) {
        reg.register(id, () -> new ItemUniversalCell(drain, kb, allowed, core, housing));
    }

    // ------------------------------------------------------------------ 前置物品引用

    private static ItemLike ae2Component(String tier) {
        return item("ae2", "cell_component_" + tier);
    }

    private static ItemLike megaComponent(String tier) {
        return item("megacells", "cell_component_" + tier);
    }

    private static ItemLike ae2thingsDisk(String tier) {
        return item("ae2things", "disk_drive_" + tier);
    }

    private static ItemLike ae2megaDisk(String tier) {
        return item("ae2_mega_things", "item_disk_drive_" + tier);
    }

    /** 引用其他模组的物品（未安装时只在真正取用时才会失败） */
    private static ItemLike item(String namespace, String path) {
        return DeferredItem.createItem(ResourceLocation.fromNamespaceAndPath(namespace, path));
    }

    // ------------------------------------------------------------------ 查询与注册入口

    /** 按 id 取本模组的物品，不存在时返回空 */
    public static java.util.Optional<Item> find(String path) {
        return BuiltInRegistries.ITEM.getOptional(ResourceLocation.fromNamespaceAndPath(SpecialisedCells.MODID, path));
    }

    /** 按 id 取物品栈，不存在时返回 {@link ItemStack#EMPTY} */
    public static ItemStack stack(String path) {
        return find(path).map(ItemStack::new).orElse(ItemStack.EMPTY);
    }

    /** 当前实际注册的物品注册表（创造标签页、升级卡、客户端模型都遍历它） */
    public static List<DeferredRegister.Items> activeItemRegisters() {
        List<DeferredRegister.Items> registers = new ArrayList<>(4);
        registers.add(ITEMS);
        if (ModList.get().isLoaded("megacells")) {
            registers.add(MEGA_ITEMS);
        }
        if (ModList.get().isLoaded("ae2things")) {
            registers.add(AE2THINGS_ITEMS);
        }
        if (ModList.get().isLoaded("ae2_mega_things")) {
            registers.add(AE2MEGATHINGS_ITEMS);
        }
        return registers;
    }

    static void init(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        // 前置未安装时整组不注册：物品在游戏里不存在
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

    // ------------------------------------------------------------------ 创造标签页

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SPECIALISED_CELLS_TAB = SpecialisedCells.CREATIVE_MODE_TABS
            .register("specialised_cells", () -> CreativeModeTab.builder()
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> stack("armory_cell_1k"))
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
}
