package com.adeahejshshsh.specialisedcells.storage;

import appeng.api.stacks.GenericStack;
import com.adeahejshshsh.specialisedcells.SpecialisedCells;
import com.mojang.serialization.Codec;
import net.minecraft.core.UUIDUtil;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * 把存储单元的真实内容保存在世界存档数据里，物品栈只保留 {@code drive_uuid} 与计数，
 * 这样大量物品不会撑爆物品数据组件。
 * <p>
 * 26.1 的 {@link SavedData} 改为 codec 驱动：用 {@link SavedDataType} 描述 id / 构造器 / 编解码器。
 */
public class StorageManager extends SavedData {
    public static final String DISKUUID = "drive_uuid";

    private static final Identifier DATA_ID = Identifier.fromNamespaceAndPath(SpecialisedCells.MODID,
            "specialisedcells_manager");

    private static final Codec<Map<UUID, DataStorage>> DISKS_CODEC = Codec.unboundedMap(UUIDUtil.STRING_CODEC,
            DataStorage.CODEC);

    private static final SavedDataType<StorageManager> TYPE = new SavedDataType<>(
            DATA_ID,
            StorageManager::new,
            DISKS_CODEC.xmap(StorageManager::new, StorageManager::asMap));

    private final Map<UUID, DataStorage> disks;

    public StorageManager() {
        this.disks = new HashMap<>();
        this.setDirty();
    }

    private StorageManager(Map<UUID, DataStorage> disks) {
        this.disks = new HashMap<>(disks);
        this.setDirty();
    }

    private Map<UUID, DataStorage> asMap() {
        return disks;
    }

    public void updateDisk(UUID uuid, DataStorage dataStorage) {
        disks.put(uuid, dataStorage);
        setDirty();
    }

    public void removeDisk(UUID uuid) {
        disks.remove(uuid);
        setDirty();
    }

    public boolean hasUUID(UUID uuid) {
        return disks.containsKey(uuid);
    }

    public DataStorage getOrCreateDisk(UUID uuid) {
        if (!disks.containsKey(uuid)) {
            updateDisk(uuid, new DataStorage());
        }
        return disks.get(uuid);
    }

    public void modifyDisk(UUID diskID, List<GenericStack> stacks, long itemCount) {
        DataStorage diskToModify = getOrCreateDisk(diskID);
        if (stacks != null) {
            diskToModify.setStacks(stacks);
        }
        diskToModify.setItemCount(itemCount);

        updateDisk(diskID, diskToModify);
    }

    public static StorageManager getInstance(MinecraftServer server) {
        ServerLevel world = server.overworld();
        return world.getDataStorage().computeIfAbsent(TYPE);
    }
}
