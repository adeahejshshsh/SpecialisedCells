# 移植实现说明

两个移植目录的结构与上游保持一一对应（同样的类名、同样的职责），差异只在必要处。

```
port-1.21.1-neoforge/            port-26.1.2-neoforge/
  build.gradle                     build.gradle            (ModDevGradle + 版本属性)
  gradle.properties                gradle.properties
  libs/                            libs/                    (AE2 / GuideME 官方发布 jar)
  src/main/java/com/adeahejshshsh/specialisedcells/
    SpecialisedCells.java           主类：注册、升级卡、客户端模型注册
    SCItems.java                    物品与创造模式标签页
    SCTags.java                     物品标签（armory/ore 可存放 + c:storage_blocks/raw_materials）
    SCLang.java                     语言键枚举
    cells/ISpecialisedCellType.java 元件类型接口（容量/字节/主键）
    cells/SpecialisedCellHandler.java   ICellHandler 实现（对照 AE2 BasicCellHandler）
    cells/SpecialisedCellInventory.java StorageCell 实现（插入/取出/容量/分区）
    cells/TagConfigInventory.java    支持"标签"占位物的配置库存
    items/ItemSpecialisedCell.java   元件基类（提示、拆解、配置库存持久化）
    items/ItemTagBasedCell.java      按标签限制的元件
    items/ItemOreCell.java           矿物元件（标签→主键归并）
    items/ItemEnchantedBookCell.java 附魔书元件（附魔集合→主键）
    items/ItemTagWrapper.java        代表标签的隐藏占位物品
    storage/DataStorage.java         单个元件的内容数据
    storage/StorageManager.java      世界存档数据（UUID → 内容）
    datagen/…                        标签 / 配方 / 语言数据生成
    selftest/SelfTest.java           无头自检（不进发布 jar）
```

## 1. 与上游保持一致的逻辑

- 元件容量模型：`bytesPerType / totalItemTypes / totalKilobytes`，`getAmountPerByte()` 取
  `AEKeyType.items().getAmountPerByte() / 2`。
- 主键（`getPrimaryKey`）用于"类型"计数：
  - 军械元件：物品本身（忽略 NBT/组件差异）；
  - 矿物元件：物品所属的矿物标签（`c:ores/iron` → `c:ores` 子标签优先，否则物品 id）；
  - 附魔书元件：附魔 id 集合（单附魔 → 该 id，多附魔 → 组合记录）。
- 「均分卡 / 逆变卡 / 溢出销毁卡」的行为、`isPreferredStorageFor` 的优先级、空元件才能拆解等。
- 存档结构：物品栈只存 `drive_uuid` + 计数（`ic` / `prikeys`），真实内容放在世界 `SavedData`
  （`specialisedcells_manager`），由 UUID 关联。

## 2. 1.21.1 侧的改动

| 位置 | 改动 | 原因 |
|---|---|---|
| `ItemSpecialisedCell.ConfigHolder` | 配置改为 `AEComponents.STORAGE_CELL_CONFIG_INV` + `ConfigInventory#readFromList/toList` | 1.21 用数据组件保存配置（AE2 自己的 `CellConfig` 也这么做） |
| `SpecialisedCellInventory` | `drive_uuid` / 计数走 `DataComponents.CUSTOM_DATA`（`CustomData`），不再 `ItemStack#getOrCreateTag` | 1.20.5 起物品 NBT 由数据组件取代 |
| `SpecialisedCellInventory` | `AEKey#toTagGeneric(Provider)` / `AEKeyType#loadKeyFromTag(Provider, tag)` 需要注册表访问，统一走 `SpecialisedCells#registryAccess()`（优先服务器数据包注册表） | 1.21 的 key 序列化需要注册表 |
| `StorageManager` | `save(CompoundTag, HolderLookup.Provider)` + `SavedData.Factory` | 1.21 的 SavedData 签名 |
| `ItemEnchantedBookCell` | 读取 `DataComponents.STORED_ENCHANTMENTS`（`ItemEnchantments#keySet`） | 附魔不再是 NBT 列表 |
| `ItemTagWrapper` | 用 `CustomData` 存 `tag_name` | 同上 |
| `ItemOreCell` | `TagsUpdatedEvent` 里重建索引（不再需要 `getRegistryAccess().registry(...)`） | 1.21 事件 API |
| 数据生成 | `GatherDataEvent` + `gen.addProvider(include, …)`；`RecipeProvider(output, lookup)` | 1.21 的 datagen API |
| 标签 | `forge:` → `c:` 命名空间 | NeoForge 1.21 起使用 `c:` 公共标签 |

## 3. 26.1.2 侧的改动

在 1.21.1 版本基础上再叠加下面这些（详见 `03-neoforge-mc-api-diffs.md`）：

| 位置 | 改动 |
|---|---|
| 全部 | `ResourceLocation` → `Identifier`；`ResourceKey#location()` → `identifier()` |
| `SCItems` | `registerItem(name, props -> …)`，物品构造器改为第一个参数接收 `Item.Properties` |
| `ItemSpecialisedCell` | `appendHoverText(..., TooltipDisplay, Consumer<Component>, ...)`；`use()` 返回 `InteractionResult`；拆解时 `setItemInHand(hand, housing)`；提示消息用 `sendOverlayMessage` |
| `ItemSpecialisedCell` | 拆解判定改用 `getSelectedSlot()` + `getItem(slot)`（`getSelected()` 已移除） |
| `SpecialisedCellInventory` | `CompoundTag` 的 `getShortOr/getLongOr/getStringOr`；`drive_uuid` 改写为字符串（并兼容旧的 `int[4]`）；`BuiltInRegistries.ITEM.getTagOrEmpty(...)` |
| `SpecialisedCellInventory` / `DataStorage` / `StorageManager` | 存档数据 codec 化：`DataStorage` 直接保存 `List<GenericStack>` + 计数，`StorageManager` 用 `SavedDataType` + `Codec` |
| `ItemOreCell` | 用 `Registry#listTagIds()` 枚举标签，再用 `Holder#is(TagKey)` 建索引 |
| `SpecialisedCells.ClientModEvents` | 删除 `RegisterColorHandlersEvent` 染色注册（改为模型 tint source） |
| `assets/specialised_cells/items/*.json` | 新增 14 个 item model definition，元件带 `ae2:storage_cell_state` tint |
| `assets/.../models/block/drive/cells/*.json` | parent 改为 `ae2:block/drive_cell` |
| 数据生成 | `GatherDataEvent.Client` + `getVanillaPack(true).addProvider(...)`；`RecipeProvider(registries, output)` + `RecipeProvider.Runner`；`runClientData` |

## 4. 保留 / 放弃的上游行为

| 上游行为 | 处理 |
|---|---|
| 空手 Shift 右键拆解元件（返还核心、升级卡、外壳） | 保留（26.1 用 `setItemInHand` 替换手持物；1.21.1 用 `InteractionResultHolder.consume`） |
| `ItemSpecialisedCell#disassembleDrive` 空实现 | 删除（上游是死代码） |
| `Config.java`（示例配置，整个类被注释掉未启用） | 未移植（上游也从未调用，属于 MDK 模板残留） |
| `canFitInsideCell()` 覆写（被注释） | 未启用，保持 AE2 默认（可放入便携元件） |

## 5. 已知差异 / 后续可做

- 1.21.1 与 26.1.2 的世界存档**不通用**：前者把元件内容写成 `keys`/`amts` 标签，后者写成 `GenericStack` 列表。
  若需要跨版本迁移，可给 26.1 版加一个读取旧 `keys`/`amts` 的 `DataFixer`（当前未做，属于可选增强）。
- 上游 `ItemOreCell` 里对 `forge:storage_blocks/raw_*` 的可选标签引用已改为 `c:`，第三方模组若仍只提供
  `forge:` 标签，需要数据包自行桥接。
