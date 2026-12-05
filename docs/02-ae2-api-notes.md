# AE2 API 事实清单（按版本核对）

上游模组只用到 AE2 的一小部分 API。下面所有签名都来自 AE2 官方源码分支（`1.21.1` / `26.1`）与 AE2 官方
`API.md`，而不是凭记忆推测；行号为阅读时所在提交的实际位置。

官方文档入口：

- API.md（线上版 <https://appliedenergistics.github.io/api.html>）：<https://github.com/AppliedEnergistics/Applied-Energistics-2/blob/1.21.1/API.md>
- Javadoc：<https://appliedenergistics.github.io/javadoc/>
- 存储单元相关章节（API.md → "Storage Cells"）：说明 `ICellHandler` / `StorageCell` / `ISaveProvider` 的职责，
  以及「注册 handler 必须在 `FMLCommonSetupEvent` 之类的初始化阶段完成」。

## 1. 核心接口（两个版本完全一致）

| 类型 | 1.21.1 | 26.1.2 |
|---|---|---|
| `appeng.api.storage.cells.ICellHandler` | `boolean isCell(ItemStack)`；`@Nullable StorageCell getCellInventory(ItemStack, @Nullable ISaveProvider)` | 同左（文件逐字节一致） |
| `appeng.api.storage.cells.StorageCell` | `extends MEStorage`；`CellState getStatus()`、`double getIdleDrain()`、`void persist()`、`default boolean canFitInsideCell()` | 同左（一致） |
| `appeng.api.storage.cells.ISaveProvider` | `@FunctionalInterface void saveChanges()` | 同左 |
| `appeng.api.storage.cells.ICellWorkbenchItem` | `extends IUpgradeableItem`；`getConfigInventory(ItemStack)`、`getFuzzyMode/setFuzzyMode` | 同左 |
| `appeng.api.storage.cells.CellState` | `ABSENT/EMPTY/NOT_EMPTY/TYPES_FULL/FULL` + `getStateColor()` | 同左 |
| `appeng.api.storage.StorageCells` | `addCellHandler(ICellHandler)`、`getCellInventory(...)`、`isCellHandled(...)` | 同左 |
| `appeng.api.storage.AEKeySlotFilter` | `boolean isAllowed(int slot, AEKey what)` | 同左 |
| `appeng.api.upgrades.Upgrades` | `add(ItemLike card, ItemLike item, int max, String group)` | 同左 |
| `appeng.api.upgrades.UpgradeInventories` | `forItem(ItemStack, int maxUpgrades)` | 同左 |
| `appeng.util.prioritylist.IPartitionList` | `builder()`；`Builder.add/addAll/fuzzyMode/build`；`matchesFilter(key, IncludeExclude)`（空列表恒为 true） | 同左 |
| `appeng.util.ConfigInventory` | `configTypes(int)` builder（`supportedType/slotFilter/changeListener/allowOverstacking`）；`protected ConfigInventory(Set<AEKeyType>, AEKeySlotFilter, Mode, int, Runnable, boolean)` | 同左（子类 `TagConfigInventory` 的 6 参 super 调用在两个版本都成立） |
| `appeng.api.stacks.AEItemKey` | `of(ItemLike)`、`isTagged(TagKey<?>)`、`getPrimaryKey()`、`get(DataComponentType<T>)` | 同左 |
| `appeng.core.localization.Tooltips` | `bytesUsed(long,long)`、`typesUsed(long,long)` | 同左（行号 429/440） |
| `appeng.core.localization.GuiText` | `StorageCells`、`Included`、`Excluded`、`Partitioned` | 同左 |
| `appeng.api.ids.AEItemIds` | `CELL_COMPONENT_1K/4K/16K/64K`、`ITEM_CELL_HOUSING`、`ENTROPY_MANIPULATOR`、`CHARGED_STAFF` | 同左（但类型由 `ResourceLocation` 变为 `Identifier`） |

## 2. 版本之间真正变化的点

### 2.1 物品数据：NBT → 数据组件

| 用途 | 1.21.1 | 26.1.2 |
|---|---|---|
| 单元配置槽 | `AEComponents.STORAGE_CELL_CONFIG_INV`（`DataComponentType<List<GenericStack>>`）+ `ConfigInventory.readFromList/toList` | 同左（组件仍在，`appeng/api/ids/AEComponents.java:258`） |
| 单元缓存/升级 | `AEComponents.STORAGE_CELL_INV`、`AEComponents.UPGRADES` | 同左 |
| 自定义数据 | `DataComponents.CUSTOM_DATA` + `CustomData.update/of/copyTag` | 同左 |

### 2.2 AEKey 的序列化

- 1.21.1：`AEKey.fromTagGeneric(HolderLookup.Provider, CompoundTag)` / `toTagGeneric(HolderLookup.Provider)`；
  `AEKeyType.loadKeyFromTag(HolderLookup.Provider, CompoundTag)`。
- 26.1.2：改用 `ValueInput` / `ValueOutput`：
  `AEKey.fromTagGeneric(ValueInput)`、`toTagGeneric(ValueOutput)`、`AEKeyType.loadKeyFromTag(ValueInput)`。

本移植因此改变策略：**存档数据不再自己拼 NBT 标签**，而是直接用 AE2 的 codec
（`GenericStack.CODEC`）放进 `SavedData` 的 codec 里（26.1 的 `SavedData` 本身已 codec 化），
1.21.1 则保留「key 标签 + 数量数组」但通过 `toTagGeneric(Provider)` 生成。

### 2.3 存储元件在驱动器中的模型

- 1.21.1：`StorageCellModels.registerModel(ItemLike, ResourceLocation)`，模型 JSON 的 parent 是
  `ae2:block/drive/drive_cell`。
- 26.1.2：`StorageCellModels.registerModel(ItemLike, Identifier)`，并且模型要作为 **standalone model** 载入：
  AE2 自己在 `AppEngClient#registerStandaloneModels(ModelEvent.RegisterStandalone)` 里遍历
  `StorageCellModels.standaloneModels()` 统一注册（`ae2-26.1/src/client/java/appeng/client/AppEngClient.java:613`），
  因此附加模组只需在 `FMLClientSetupEvent` 里调用 `registerModel` 就能被自动接管。
  模型 JSON 的 parent 变为 `ae2:block/drive_cell`（`ae2-26.1/src/main/resources/assets/ae2/models/block/drive_cell.json`）。

### 2.4 物品染色（LED 颜色）

- 1.21.1：`RegisterColorHandlersEvent.Item#register(ItemColor, ItemLike...)`，
  复用 `appeng.items.storage.BasicStorageCell::getColor`。
- 26.1.2：NeoForge 用 **item tint source** 取代了 `ItemColor`：`RegisterColorHandlersEvent.ItemTintSources`
  只注册 tint source 类型，真正生效要写进物品模型定义 JSON。
  AE2 提供 `ae2:storage_cell_state`（`appeng/client/item/StorageCellStateTintSource.java`），
  它在 `calculate()` 里读 `StorageCells.getCellInventory(stack, null).getStatus()` 的颜色，
  所以本移植在 `assets/specialised_cells/items/<id>.json` 里声明：

  ```json
  {"model": {"type": "minecraft:model", "model": "specialised_cells:item/ore_cell_1k",
             "tints": [{"type": "minecraft:constant", "value": -1},
                       {"type": "ae2:storage_cell_state"}]}}
  ```

  这与 AE2 自己的 `item_storage_cell_16k.json` 完全同构。

## 3. 参考文件位置

| 内容 | 路径（克隆的 AE2 源码内） |
|---|---|
| 单元 handler 参考实现 | `src/main/java/appeng/me/cells/BasicCellHandler.java` |
| 单元库存参考实现 | `src/main/java/appeng/me/cells/BasicCellInventory.java` |
| 单元物品参考实现 | `src/main/java/appeng/items/storage/BasicStorageCell.java` |
| 配置库存持久化参考 | `src/main/java/appeng/items/contents/CellConfig.java` |
| 模型注册 API | `src/main/java/appeng/api/client/StorageCellModels.java` |
| 26.1 客户端模型/tint 注册 | `src/client/java/appeng/client/AppEngClient.java`、`src/client/java/appeng/client/item/StorageCellStateTintSource.java` |
