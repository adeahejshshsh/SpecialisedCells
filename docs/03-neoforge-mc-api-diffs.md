# NeoForge / Minecraft API 差异（1.21.1 → 26.1.2）

本文记录移植时实际改动过的接口事实。1.21.1 一列以 NeoForge 21.1.267 + Minecraft 1.21.1 为准，
26.1.2 一列以 NeoForge 26.1.2.130 + Minecraft 26.1.2 为准。

获取方式（可复现）：

- NeoForge 源码：`https://maven.neoforged.net/releases/net/neoforged/neoforge/<ver>/neoforge-<ver>-sources.jar`
- Minecraft 类签名：ModDevGradle 生成的 `build/moddev/artifacts/minecraft-patched-<ver>-merged.jar`，
  用 `javap -cp <jar> <class>` 直接读（这是**反编译前的真实签名**，比查文档更可靠）
- 26.1 的许多差异同时能在 AE2 的 `26.1` 分支源码里看到同款写法

## 1. 注册与物品

| 主题 | 1.21.1 | 26.1.2 | 依据 |
|---|---|---|---|
| 物品注册 | `DeferredRegister.Items.register(String, Supplier<Item>)`，物品自己 `new Item.Properties()` | `registerItem(String, Function<Item.Properties, ? extends Item>)`，**id 由注册表注入** | `DeferredRegister.Items#register(String, Function<Identifier, ? extends I>)` / `registerItem`（NeoForge 26.1 源码 `registries/DeferredRegister.java:679-713`） |
| 物品构造器 | 无 id | `Item.Properties` 必须带 id，物品构造器应接收外部传入的 properties | 同上 |
| 物品提示 | `appendHoverText(ItemStack, Item.TooltipContext, List<Component>, TooltipFlag)` | `appendHoverText(ItemStack, Item.TooltipContext, TooltipDisplay, Consumer<Component>, TooltipFlag)` | `javap net.minecraft.world.item.Item` |
| 使用结果 | `InteractionResultHolder<ItemStack>`（`success/consume/fail/pass`） | `InteractionResult`（`SUCCESS`/`CONSUME`/`FAIL`/`PASS`，`SUCCESS.heldItemTransformedTo(...)`） | `javap net.minecraft.InteractionResult` |
| 选中槽位 | `Inventory#getSelected()` 返回 `ItemStack` | `Inventory#getSelectedSlot()` 返回 `int` | AE2 26.1 `BasicStorageCell.java:163` |
| 动作栏消息 | `Player#displayClientMessage(Component, boolean)` | `Player#sendOverlayMessage(Component)` / `sendSystemMessage(Component)` | `javap net.minecraft.world.entity.player.Player` |
| 附魔 | `EnchantmentHelper.getEnchantmentId(CompoundTag)` 读 `StoredEnchantments` 列表 | 读 `DataComponents.STORED_ENCHANTMENTS`（`ItemEnchantments`）的 `keySet()` | `javap`/AE2 26.1 用法 |

## 2. 资源标识符与注册表

| 主题 | 1.21.1 | 26.1.2 |
|---|---|---|
| 资源位置类型 | `net.minecraft.resources.ResourceLocation` | `net.minecraft.resources.Identifier`（`Identifier.parse/fromNamespaceAndPath`） |
| `ResourceKey` 取 id | `key.location()` | `key.identifier()` |
| 枚举标签 | `Registry#getTagNames()` → `Stream<TagKey<T>>` | `Registry#listTagIds()` → `Stream<TagKey<?>>`（AE2 `AEItemKeys.java:67`） |
| 标签内容 | `Registry#getTag(TagKey)` → `Optional<HolderSet.Named<T>>` | `Registry#getTagOrEmpty(TagKey)` → `Iterable<Holder<T>>`；`Registry#getTags()` → `Stream<HolderSet.Named<T>>` |
| 标签更新事件 | `TagsUpdatedEvent#getRegistryAccess()` → `RegistryAccess` | `TagsUpdatedEvent#getRegistries()` / `#getLookupProvider()`（sealed，含 `ServerDataLoad` / `ClientPacketReceived`） |

## 3. NBT 与存档数据

`CompoundTag` 在 26.1 变成「Optional 友好」的 API（`javap net.minecraft.nbt.CompoundTag`）：

| 1.21.1 | 26.1.2 |
|---|---|
| `getShort(name)` → `short` | `getShort(name)` → `Optional<Short>`；`getShortOr(name, def)` |
| `getLong(name)` → `long` | `getLong(name)` → `Optional<Long>`；`getLongOr(name, def)` |
| `getString(name)` → `String` | `getString(name)` → `Optional<String>`；`getStringOr(name, def)` |
| `contains(name, type)` | `contains(name)`（不再有类型参数重载） |
| `putUUID/getUUID` | 不存在；改用 `putString` + 自行解析（本移植同时兼容旧的 `int[4]` 形式） |

存档数据（`SavedData`）：

| 1.21.1 | 26.1.2 |
|---|---|
| `SavedData#save(CompoundTag, HolderLookup.Provider)` + `SavedData.Factory<>(ctor, (tag, regs) -> ...)` | `SavedDataType<T>(Identifier id, Supplier<T> ctor, Codec<T> codec)`（或带 `DataFixTypes` 的重载），用 `level.getDataStorage().computeIfAbsent(TYPE)` |
| 序列化靠 NBT 读写 | 序列化靠 `Codec`（`javap net.minecraft.world.level.saveddata.SavedDataType` 显示 3 参/4 参构造器） |

## 4. 客户端渲染

| 主题 | 1.21.1 | 26.1.2 |
|---|---|---|
| 物品染色 | `RegisterColorHandlersEvent.Item#register(ItemColor, ItemLike...)` | `RegisterColorHandlersEvent.ItemTintSources#register(Identifier, MapCodec<? extends ItemTintSource>)`；实际颜色写在物品模型定义里 |
| 物品模型 | `assets/<ns>/models/item/<id>.json` 即物品模型 | 需要 `assets/<ns>/items/<id>.json`（item model definition），其中可写 `tints` |
| 驱动器中元件模型 | `StorageCellModels.registerModel(item, ResourceLocation)`，parent `ae2:block/drive/drive_cell` | `StorageCellModels.registerModel(item, Identifier)`，模型由 AE2 作为 standalone model 注册，parent `ae2:block/drive_cell` |

## 5. 数据生成

| 主题 | 1.21.1 | 26.1.2 |
|---|---|---|
| 事件 | `GatherDataEvent`（`includeClient()/includeServer()`） | `GatherDataEvent.Client` / `GatherDataEvent.Server` |
| 注册 provider | `gen.addProvider(boolean, provider)` | `event.getGenerator().getVanillaPack(true).addProvider(output -> provider)` |
| 标签 provider | `BlockTagsProvider(output, lookup, modid, existingFileHelper)`、`ItemTagsProvider(output, lookup, blockTags, modid, existingFileHelper)` | `BlockTagsProvider(output, lookup, modid)`、`ItemTagsProvider(output, lookup, modid)`（不再需要 `ExistingFileHelper`） |
| 配方 provider | `RecipeProvider(output, lookup)` + `buildRecipes(RecipeOutput)` | `RecipeProvider(registries, output)` + `buildRecipes()`；注册用 `RecipeProvider.Runner`；`save(output, "mod:path")` 接受字符串 id |
| 运行名 | `runData`（`data()`） | `runClientData` / `runServerData`（MDG 2.0.141 已无 `data` 运行，错误信息会列出可用类型） |

## 6. 构建工具

| 项 | 1.21.1 | 26.1.2 |
|---|---|---|
| ModDevGradle | 2.0.148 | 2.0.141 |
| Gradle | 8.10.2 | 9.2.1 |
| Java toolchain | 21 | 25 |
| NeoForge 坐标 | `net.neoforged:neoforge:21.1.267` | `net.neoforged:neoforge:26.1.2.130` |
