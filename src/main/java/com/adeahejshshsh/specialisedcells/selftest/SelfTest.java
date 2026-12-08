package com.adeahejshshsh.specialisedcells.selftest;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.storage.StorageCells;
import com.adeahejshshsh.specialisedcells.cells.SpecialisedCellInventory;
import com.adeahejshshsh.specialisedcells.SCItems;
import com.adeahejshshsh.specialisedcells.SpecialisedCells;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

import java.util.ArrayList;
import java.util.List;

/**
 * 无头自检：只在使用 {@code -Dspecialisedcells.selftest=true} 启动专用服务器时运行，
 * 跑完核心存储逻辑后停服。用于移植验证（正常游玩/发布 jar 里不包含本包，见 build.gradle 的 jar 排除规则）。
 */
@EventBusSubscriber(modid = SpecialisedCells.MODID)
public final class SelfTest {
    private static final boolean ENABLED = Boolean.getBoolean("specialisedcells.selftest");

    private SelfTest() {
    }

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        if (!ENABLED) {
            return;
        }
        MinecraftServer server = event.getServer();
        List<String> failures = new ArrayList<>();

        try {
            HolderLookup.Provider registries = server.registryAccess();
            Holder.Reference<Enchantment> sharpness = registries.lookupOrThrow(Registries.ENCHANTMENT)
                    .getOrThrow(Enchantments.SHARPNESS);
            Holder.Reference<Enchantment> unbreaking = registries.lookupOrThrow(Registries.ENCHANTMENT)
                    .getOrThrow(Enchantments.UNBREAKING);

            // ---- 1. 矿物元件按标签过滤 ----
            ItemStack oreCell = new ItemStack(SCItems.ORE_CELL_1K.get());
            SpecialisedCellInventory oreInv = requireCell(oreCell);
            long rejectedDirt = oreInv.insert(AEItemKey.of(Items.DIRT), 10, Actionable.MODULATE, IActionSource.empty());
            check("ore_cell_rejects_non_ore", rejectedDirt == 0, "inserted=" + rejectedDirt, failures);

            long accepted = oreInv.insert(AEItemKey.of(Items.DIAMOND_ORE), 64, Actionable.MODULATE,
                    IActionSource.empty());
            check("ore_cell_accepts_ore", accepted == 64, "inserted=" + accepted, failures);

            long storedOre = oreInv.getAvailableStacks().get(AEItemKey.of(Items.DIAMOND_ORE));
            check("ore_cell_counts_insert", storedOre == 64, "stored=" + storedOre, failures);

            // ---- 2. 重新创建库存实例后内容仍然存在（保存到 SavedData） ----
            SpecialisedCellInventory oreInv2 = requireCell(oreCell);
            long storedAfterReload = oreInv2.getAvailableStacks().get(AEItemKey.of(Items.DIAMOND_ORE));
            check("ore_cell_persists", storedAfterReload == 64, "stored=" + storedAfterReload, failures);

            long extracted = oreInv2.extract(AEItemKey.of(Items.DIAMOND_ORE), 64, Actionable.MODULATE,
                    IActionSource.empty());
            check("ore_cell_extract", extracted == 64, "extracted=" + extracted, failures);
            check("ore_cell_empty_after_extract", oreInv2.getStatus() == appeng.api.storage.cells.CellState.EMPTY,
                    "status=" + oreInv2.getStatus(), failures);

            // ---- 3. 军械元件只收工具/护甲 ----
            ItemStack armoryCell = new ItemStack(SCItems.ARMORY_CELL_1K.get());
            SpecialisedCellInventory armoryInv = requireCell(armoryCell);
            long sword = armoryInv.insert(AEItemKey.of(Items.DIAMOND_SWORD), 1, Actionable.MODULATE,
                    IActionSource.empty());
            check("armory_cell_accepts_sword", sword == 1, "inserted=" + sword, failures);
            long stone = armoryInv.insert(AEItemKey.of(Items.DIAMOND_ORE), 1, Actionable.MODULATE,
                    IActionSource.empty());
            check("armory_cell_rejects_ore", stone == 0, "inserted=" + stone, failures);

            // ---- 4. 附魔书元件按附魔去重（同附魔不同等级算同一类型） ----
            ItemStack bookCell = new ItemStack(SCItems.ENCHANTED_BOOK_CELL_1K.get());
            SpecialisedCellInventory bookInv = requireCell(bookCell);
            bookInv.insert(AEItemKey.of(book(sharpness, 1)), 1, Actionable.MODULATE, IActionSource.empty());
            bookInv.insert(AEItemKey.of(book(sharpness, 2)), 1, Actionable.MODULATE, IActionSource.empty());
            long typesAfterSameEnchant = bookInv.getStoredItemTypes();
            check("book_cell_dedupes_same_enchantment", typesAfterSameEnchant == 1, "types=" + typesAfterSameEnchant,
                    failures);
            bookInv.insert(AEItemKey.of(book(unbreaking, 1)), 1, Actionable.MODULATE, IActionSource.empty());
            long typesAfterSecond = bookInv.getStoredItemTypes();
            check("book_cell_counts_new_enchantment", typesAfterSecond == 2, "types=" + typesAfterSecond, failures);

            // 普通物品不能进入附魔书元件
            long dirtInBook = bookInv.insert(AEItemKey.of(Items.DIRT), 1, Actionable.MODULATE, IActionSource.empty());
            check("book_cell_rejects_non_book", dirtInBook == 0, "inserted=" + dirtInBook, failures);

            // ---- 5. 分区过滤（配置组）持久化 ----
            ItemStack configCell = new ItemStack(SCItems.ORE_CELL_1K.get());
            var configInv = ((com.adeahejshshsh.specialisedcells.cells.ISpecialisedCellType) configCell.getItem())
                    .getConfigInventory(configCell);
            configInv.setStack(0, new appeng.api.stacks.GenericStack(AEItemKey.of(Items.IRON_ORE), 1));
            SpecialisedCellInventory configuredInv = requireCell(configCell);
            long ironAccepted = configuredInv.insert(AEItemKey.of(Items.IRON_ORE), 8, Actionable.MODULATE,
                    IActionSource.empty());
            long goldRejected = configuredInv.insert(AEItemKey.of(Items.GOLD_ORE), 8, Actionable.MODULATE,
                    IActionSource.empty());
            check("config_accepts_whitelisted", ironAccepted == 8, "inserted=" + ironAccepted, failures);
            check("config_rejects_others", goldRejected == 0, "inserted=" + goldRejected, failures);

            // ---- 6. 新档位 64k / 256k：容量与写入 ----
            SpecialisedCellInventory ore256 = requireCell(new ItemStack(SCItems.ORE_CELL_256K.get()));
            check("ore_cell_256k_capacity", ore256.getTotalBytes() == 256 * 1024,
                    "bytes=" + ore256.getTotalBytes(), failures);
            long bigInsert = ore256.insert(AEItemKey.of(Items.DIAMOND_ORE), 10_000, Actionable.MODULATE,
                    IActionSource.empty());
            check("ore_cell_256k_insert", bigInsert == 10_000, "inserted=" + bigInsert, failures);

            SpecialisedCellInventory armory64 = requireCell(new ItemStack(SCItems.ARMORY_CELL_64K.get()));
            check("armory_cell_64k_capacity", armory64.getTotalBytes() == 64 * 1024,
                    "bytes=" + armory64.getTotalBytes(), failures);
            SpecialisedCellInventory armory256 = requireCell(new ItemStack(SCItems.ARMORY_CELL_256K.get()));
            check("armory_cell_256k_capacity", armory256.getTotalBytes() == 256 * 1024,
                    "bytes=" + armory256.getTotalBytes(), failures);
            long swordIn256 = armory256.insert(AEItemKey.of(Items.DIAMOND_SWORD), 5, Actionable.MODULATE,
                    IActionSource.empty());
            check("armory_cell_256k_insert", swordIn256 == 5, "inserted=" + swordIn256, failures);

            SpecialisedCellInventory book64 = requireCell(new ItemStack(SCItems.ENCHANTED_BOOK_CELL_64K.get()));
            check("book_cell_64k_capacity", book64.getTotalBytes() == 64 * 1024,
                    "bytes=" + book64.getTotalBytes(), failures);
            SpecialisedCellInventory book256 = requireCell(new ItemStack(SCItems.ENCHANTED_BOOK_CELL_256K.get()));
            check("book_cell_256k_capacity", book256.getTotalBytes() == 256 * 1024,
                    "bytes=" + book256.getTotalBytes(), failures);

            // ---- 7. 前置相关物品：装了才注册，没装就完全不存在 ----
            boolean megaLoaded = ModList.get().isLoaded("megacells");
            boolean thingsLoaded = ModList.get().isLoaded("ae2things");
            boolean megaThingsLoaded = ModList.get().isLoaded("ae2_mega_things");
            check("mega_items_follow_prerequisite", megaLoaded == isItemRegistered("armory_cell_1m"),
                    "megacells=" + megaLoaded, failures);
            check("ae2things_items_follow_prerequisite", thingsLoaded == isItemRegistered("ore_universal_disk_1k"),
                    "ae2things=" + thingsLoaded, failures);
            check("ae2megathings_items_follow_prerequisite",
                    megaThingsLoaded == isItemRegistered("enchanted_book_universal_disk_256m"),
                    "ae2_mega_things=" + megaThingsLoaded, failures);
            check("unconditional_items_always_present", isItemRegistered("ore_cell_64k"),
                    "ore_cell_64k missing", failures);

            if (thingsLoaded) {
                // 大类通用磁盘：本类物品不限种类，1 物品 = 1 字节
                SpecialisedCellInventory armoryUni = requireCell(new ItemStack(SCItems.ARMORY_UNIVERSAL_DISK_1K.get()));
                check("universal_no_type_cap", armoryUni.getTotalItemTypes() > 1000,
                        "types=" + armoryUni.getTotalItemTypes(), failures);
                long swordFirst = armoryUni.insert(AEItemKey.of(Items.DIAMOND_SWORD), 1000, Actionable.MODULATE,
                        IActionSource.empty());
                check("universal_accepts_category", swordFirst == 1000, "inserted=" + swordFirst, failures);
                long oreRejectedByArmory = armoryUni.insert(AEItemKey.of(Items.DIAMOND_ORE), 10, Actionable.MODULATE,
                        IActionSource.empty());
                check("universal_rejects_other_category", oreRejectedByArmory == 0,
                        "inserted=" + oreRejectedByArmory, failures);
                // 1024 字节 − 1000 把剑 − 2 个类型（每种 1 字节）= 22
                long axeSecond = armoryUni.insert(AEItemKey.of(Items.DIAMOND_AXE), 1000, Actionable.MODULATE,
                        IActionSource.empty());
                check("universal_one_byte_per_item", axeSecond == 22, "inserted=" + axeSecond, failures);
                check("universal_multi_types", armoryUni.getStoredItemTypes() == 2,
                        "types=" + armoryUni.getStoredItemTypes(), failures);
            }

            if (megaLoaded) {
                SpecialisedCellInventory megaOre = requireCell(new ItemStack(SCItems.ORE_CELL_256M.get()));
                check("ore_cell_256m_capacity", megaOre.getTotalBytes() == 256L * 1024 * 1024,
                        "bytes=" + megaOre.getTotalBytes(), failures);
                long megaInsert = megaOre.insert(AEItemKey.of(Items.DIAMOND_ORE), 1_000_000, Actionable.MODULATE,
                        IActionSource.empty());
                check("ore_cell_256m_insert", megaInsert == 1_000_000, "inserted=" + megaInsert, failures);
            }

        } catch (Throwable t) {
            failures.add("exception: " + t);
            SpecialisedCells.LOGGER.error("SELFTEST exception", t);
        } finally {
            SpecialisedCells.LOGGER.info("SELFTEST SUMMARY passed={} failed={}", passed, failures.size());
            for (String failure : failures) {
                SpecialisedCells.LOGGER.error("SELFTEST FAIL {}", failure);
            }
            if (failures.isEmpty()) {
                SpecialisedCells.LOGGER.info("SELFTEST RESULT PASS");
            } else {
                SpecialisedCells.LOGGER.error("SELFTEST RESULT FAIL");
            }
            server.halt(false);
        }
    }

    private static ItemStack book(Holder<Enchantment> enchantment, int level) {
        ItemStack stack = new ItemStack(Items.ENCHANTED_BOOK);
        ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
        mutable.set(enchantment, level);
        stack.set(net.minecraft.core.component.DataComponents.STORED_ENCHANTMENTS, mutable.toImmutable());
        return stack;
    }


    private static boolean isItemRegistered(String path) {
        return net.minecraft.core.registries.BuiltInRegistries.ITEM
                .getOptional(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(SpecialisedCells.MODID, path))
                .isPresent();
    }

    private static SpecialisedCellInventory requireCell(ItemStack stack) {
        var cell = StorageCells.getCellInventory(stack, null);
        if (cell == null) {
            throw new IllegalStateException("No cell inventory for " + stack);
        }
        if (!(cell instanceof SpecialisedCellInventory specialised)) {
            throw new IllegalStateException("Unexpected cell inventory " + cell);
        }
        return specialised;
    }

    private static int passed = 0;

    private static void check(String name, boolean condition, String detail, List<String> failures) {
        if (condition) {
            passed++;
            SpecialisedCells.LOGGER.info("SELFTEST PASS {}", name);
        } else {
            failures.add(name + " (" + detail + ")");
        }
    }
}
