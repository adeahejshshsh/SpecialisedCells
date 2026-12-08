package com.adeahejshshsh.specialisedcells;

import appeng.api.client.StorageCellModels;
import appeng.api.storage.StorageCells;
import appeng.api.upgrades.Upgrades;
import appeng.core.definitions.AEItems;
import appeng.core.localization.GuiText;
import appeng.items.storage.BasicStorageCell;
import com.mojang.logging.LogUtils;
import com.adeahejshshsh.specialisedcells.cells.SpecialisedCellHandler;
import com.adeahejshshsh.specialisedcells.items.ItemEnchantedBookCell;
import com.adeahejshshsh.specialisedcells.storage.StorageManager;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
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
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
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

    /**
     * 1.21 起 AE2 的 {@code AEKey} 序列化需要注册表访问（{@code AEKey#toTagGeneric(HolderLookup.Provider)}）。
     * 优先使用当前服务器的数据包注册表，退回到内置注册表（数据生成 / 客户端单机早期阶段）。
     */
    public static HolderLookup.Provider registryAccess() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server != null) {
            return server.registryAccess();
        }
        return RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY);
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
            ResourceLocation ARMORY_CELL_MODEL = ResourceLocation.fromNamespaceAndPath(MODID, "block/drive/cells/armory_cell");
            ResourceLocation ORE_CELL_MODEL = ResourceLocation.fromNamespaceAndPath(MODID, "block/drive/cells/ore_cell");
            ResourceLocation EB_CELL_MODEL = ResourceLocation.fromNamespaceAndPath(MODID, "block/drive/cells/enchanted_cell");
            StorageCellModels.registerModel(SCItems.ARMORY_CELL_1K.get(), ARMORY_CELL_MODEL);
            StorageCellModels.registerModel(SCItems.ARMORY_CELL_4K.get(), ARMORY_CELL_MODEL);
            StorageCellModels.registerModel(SCItems.ARMORY_CELL_16K.get(), ARMORY_CELL_MODEL);
            StorageCellModels.registerModel(SCItems.ENCHANTED_BOOK_CELL_1K.get(), EB_CELL_MODEL);
            StorageCellModels.registerModel(SCItems.ENCHANTED_BOOK_CELL_4K.get(), EB_CELL_MODEL);
            StorageCellModels.registerModel(SCItems.ENCHANTED_BOOK_CELL_16K.get(), EB_CELL_MODEL);
            StorageCellModels.registerModel(SCItems.ORE_CELL_1K.get(), ORE_CELL_MODEL);
            StorageCellModels.registerModel(SCItems.ORE_CELL_4K.get(), ORE_CELL_MODEL);
            StorageCellModels.registerModel(SCItems.ORE_CELL_16K.get(), ORE_CELL_MODEL);
            StorageCellModels.registerModel(SCItems.ORE_CELL_64K.get(), ORE_CELL_MODEL);
        }

        @SubscribeEvent
        public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
            event.register(BasicStorageCell::getColor,
                    SCItems.ARMORY_CELL_1K.get(),
                    SCItems.ARMORY_CELL_4K.get(),
                    SCItems.ARMORY_CELL_16K.get(),
                    SCItems.ENCHANTED_BOOK_CELL_1K.get(),
                    SCItems.ENCHANTED_BOOK_CELL_4K.get(),
                    SCItems.ENCHANTED_BOOK_CELL_16K.get(),
                    SCItems.ORE_CELL_1K.get(),
                    SCItems.ORE_CELL_4K.get(),
                    SCItems.ORE_CELL_16K.get(),
                    SCItems.ORE_CELL_64K.get()
            );
        }
    }
}
