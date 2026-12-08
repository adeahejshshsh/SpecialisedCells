package com.adeahejshshsh.specialisedcells;

import appeng.api.client.StorageCellModels;
import appeng.api.storage.StorageCells;
import appeng.api.upgrades.Upgrades;
import appeng.core.definitions.AEItems;
import appeng.core.localization.GuiText;
import com.mojang.logging.LogUtils;
import com.adeahejshshsh.specialisedcells.cells.SpecialisedCellHandler;
import com.adeahejshshsh.specialisedcells.items.ItemEnchantedBookCell;
import com.adeahejshshsh.specialisedcells.storage.StorageManager;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

import java.util.List;

@Mod(SpecialisedCells.MODID)
public class SpecialisedCells {
    public static final String MODID = "specialised_cells";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(BuiltInRegistries.BLOCK, MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static StorageManager STORAGE_MANAGER = new StorageManager();

    public SpecialisedCells(IEventBus modEventBus) {
        modEventBus.addListener(this::commonSetup);

        BLOCKS.register(modEventBus);
        SCItems.init(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            StorageCells.addCellHandler(SpecialisedCellHandler.INSTANCE);
        });
        String storageCellGroup = GuiText.StorageCells.getTranslationKey();
        var itemCells = List.of(
                SCItems.ARMORY_CELL_1K, SCItems.ARMORY_CELL_4K, SCItems.ARMORY_CELL_16K,
                SCItems.ARMORY_CELL_64K, SCItems.ARMORY_CELL_256K,
                SCItems.ORE_CELL_1K, SCItems.ORE_CELL_4K, SCItems.ORE_CELL_16K, SCItems.ORE_CELL_64K,
                SCItems.ORE_CELL_256K,
                SCItems.ENCHANTED_BOOK_CELL_1K, SCItems.ENCHANTED_BOOK_CELL_4K, SCItems.ENCHANTED_BOOK_CELL_16K,
                SCItems.ENCHANTED_BOOK_CELL_64K, SCItems.ENCHANTED_BOOK_CELL_256K,
                SCItems.UNLIMITED_DISK_1K, SCItems.UNLIMITED_DISK_4K, SCItems.UNLIMITED_DISK_16K,
                SCItems.UNLIMITED_DISK_64K, SCItems.UNLIMITED_DISK_256K
        );
        for (var itemCell : itemCells) {
            Item cellItem = itemCell.get();
            Upgrades.add(AEItems.EQUAL_DISTRIBUTION_CARD, cellItem, 1, storageCellGroup);
            Upgrades.add(AEItems.VOID_CARD, cellItem, 1, storageCellGroup);
            if (!(cellItem instanceof ItemEnchantedBookCell)) {
                Upgrades.add(AEItems.INVERTER_CARD, cellItem, 1, storageCellGroup);
            }
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        STORAGE_MANAGER = StorageManager.getInstance(event.getServer());
    }

    @SubscribeEvent
    public void onServerStopping(ServerStoppingEvent event) {
        STORAGE_MANAGER = new StorageManager();
    }

    @EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            // 26.1: 存储元件在驱动器中的模型仍需在客户端注册；染色改由物品模型定义里的 tint source 完成
            // （见 assets/specialised_cells/items/*.json）
            Identifier armoryCellModel = Identifier.fromNamespaceAndPath(MODID, "block/drive/cells/armory_cell");
            Identifier oreCellModel = Identifier.fromNamespaceAndPath(MODID, "block/drive/cells/ore_cell");
            Identifier ebCellModel = Identifier.fromNamespaceAndPath(MODID, "block/drive/cells/enchanted_cell");
            StorageCellModels.registerModel(SCItems.ARMORY_CELL_1K.get(), armoryCellModel);
            StorageCellModels.registerModel(SCItems.ARMORY_CELL_4K.get(), armoryCellModel);
            StorageCellModels.registerModel(SCItems.ARMORY_CELL_16K.get(), armoryCellModel);
            StorageCellModels.registerModel(SCItems.ENCHANTED_BOOK_CELL_1K.get(), ebCellModel);
            StorageCellModels.registerModel(SCItems.ENCHANTED_BOOK_CELL_4K.get(), ebCellModel);
            StorageCellModels.registerModel(SCItems.ENCHANTED_BOOK_CELL_16K.get(), ebCellModel);
            StorageCellModels.registerModel(SCItems.ORE_CELL_1K.get(), oreCellModel);
            StorageCellModels.registerModel(SCItems.ORE_CELL_4K.get(), oreCellModel);
            StorageCellModels.registerModel(SCItems.ORE_CELL_16K.get(), oreCellModel);
            StorageCellModels.registerModel(SCItems.ORE_CELL_64K.get(), oreCellModel);
        }
    }
}
