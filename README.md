# Specialised Cells — NeoForge 26.1.2 移植版

上游工程：[thiakil/SpecialisedCells](https://github.com/thiakil/SpecialisedCells)（NeoForge 1.20.4 / AE2 17.x，MIT）

本分支是该模组移植到 **Minecraft 26.1.2 / NeoForge 26.1.2.130 / AE2 26.1.14-beta** 的工程。

仓库按分支区分版本：[`1.21.1`](../../tree/1.21.1)、[`26.1.2`](../../tree/26.1.2)（本分支）；
版本矩阵、AE2/NeoForge 接口核对、实现说明与验证报告在 [`main` 分支的 docs/](../../tree/main/docs)。

## 署名与许可

- 原作者：**Thiakil**（原模组代码与美术资源，MIT License，见 `LICENSE.txt`）
- 本项目是 [thiakil/SpecialisedCells](https://github.com/thiakil/SpecialisedCells) 的**衍生作品**（MIT），原始版权归 **Thiakil**；改动部分版权归 adeahejshshsh
- 26.1.2 移植：**adeahejshshsh**
- 许可证：**MIT**，完整文本见 `LICENSE.txt`（同时打包在 jar 的 `META-INF/LICENSE.txt`），其中保留原作者版权声明
- Java 包名：`com.adeahejshshsh.specialisedcells`（模组 ID 仍为 `specialised_cells`）

## 目标环境

| 项 | 值 |
|---|---|
| Minecraft | 26.1.2（year.release.patch 版本号体系） |
| NeoForge | 26.1.2.130 |
| AE2（appliedenergistics2-neoforge） | 26.1.14-beta |
| GuideME（AE2 前置） | 26.1.17-beta |
| Java | 25 |
| 构建插件 | ModDevGradle 2.0.141（Gradle 9.2.1） |

## 构建

```bash
bash fetch-deps.sh          # 下载 AE2 26.1.14-beta 与 GuideME 26.1.17-beta 到 libs/
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-arm64   # Gradle 自身用 21；编译用 toolchain 25
bash gradlew build          # 产物: build/libs/specialised_cells-26.1.2-<version>.jar
bash gradlew runClientData  # 生成 src/generated/resources（26.1 的 MDG 用 clientData/serverData）
bash gradlew runServer -Pselftest=true   # 启动服务器并跑无头自检后自动停服
```

> Android 共享存储（`/storage/emulated/0`）是 `noexec` 挂载，因此用 `bash gradlew` 而不是 `./gradlew`。

AE2 与 GuideME 依赖由 `fetch-deps.sh` 下载到 `libs/`（Modrinth 官方发布件，二进制不进仓库）。
开发环境运行时把它们放进 `run/mods/`。

## 与 1.21.1 版本的主要差异（MC 26.1 API）

| 主题 | 1.21.1 | 26.1.2 |
|---|---|---|
| 资源标识符 | `ResourceLocation` | `Identifier`（`net.minecraft.resources`） |
| 物品注册 | `ITEMS.register(name, supplier)` | `ITEMS.registerItem(name, props -> ...)`，`Item.Properties` 由注册表注入 id |
| 物品提示 | `appendHoverText(stack, ctx, List<Component>, flag)` | `appendHoverText(stack, ctx, TooltipDisplay, Consumer<Component>, flag)` |
| 使用结果 | `InteractionResultHolder<ItemStack>` | `InteractionResult`（`SUCCESS` / `FAIL` / `PASS`） |
| 选中槽位 | `Inventory#getSelected()` 返回 `ItemStack` | `Inventory#getSelectedSlot()` 返回 `int` |
| 物品染色 | `RegisterColorHandlersEvent.Item` + `ItemColor` | 物品模型定义 `assets/<ns>/items/<id>.json` 里的 tint source（`ae2:storage_cell_state`） |
| 元件模型 | `StorageCellModels.registerModel(item, ResourceLocation)` | 同名方法但参数为 `Identifier`，模型需为 standalone model（AE2 统一注册） |
| 存档数据 | `SavedData#save(CompoundTag, Provider)` | `SavedDataType` + `Codec`（`SavedData` 由 codec 驱动） |
| 标签枚举 | `Registry#getTagNames()` | `Registry#listTagIds()` |
| 标签更新事件 | `TagsUpdatedEvent#getRegistryAccess()` | `TagsUpdatedEvent#getRegistries()` / `getLookupProvider()` |
| 数据生成 | `GatherDataEvent` + `gen.addProvider(include, provider)` | `GatherDataEvent.Client` + `generator.getVanillaPack(true).addProvider(...)`；`RecipeProvider(registries, output)` |
| 世界模型基准 | `ae2:block/drive/drive_cell` | `ae2:block/drive_cell` |

## 内容

与原模组一致：军械 / 矿物 / 附魔书三类专用存储元件（1k/4k/16k，矿物另有 64k）、对应外壳、`tag_wrapper`
内部物品、创造模式物品栏、分区过滤（含按标签过滤）、逆变卡 / 溢出销毁卡 / 均分卡支持；
真实内容保存在世界存档数据（`SavedData`），物品栈只保存 UUID 与计数。
