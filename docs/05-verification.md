# 验证报告

环境：Android/Termux 宿主机上的 Debian（aarch64，8 核），工作区在 `/storage/emulated/0`（`noexec` 挂载，
因此所有 Gradle 调用都是 `bash gradlew ...`）。日志见 [`docs/logs/`](logs/)。

## 1. 构建结果

| 目标 | 命令 | 结果 | 产物 |
|---|---|---|---|
| 1.21.1 | `bash gradlew clean build` | **BUILD SUCCESSFUL**（20s，从零开始） | `port-1.21.1-neoforge/build/libs/specialised_cells-1.21.1-1.0.0.jar`（81,085 B） |
| 26.1.2 | `bash gradlew clean build` | **BUILD SUCCESSFUL**（21s，从零开始） | `port-26.1.2-neoforge/build/libs/specialised_cells-26.1.2-1.0.0.jar`（85,150 B） |

> `clean build` 的耗时不含 Minecraft 反编译/重映射（ModDevGradle 已把 NeoForm 产物缓存在
> `~/.gradle/caches/neoformruntime` 与项目 `build/moddev/artifacts`；首次从零构建 26.1.2 时该步骤约 5 分钟）。

编译期零 error；1.21.1 侧曾有 4 条 `EventBusSubscriber.Bus` 弃用告警，已改为「按事件类型自动判定总线」的写法。

## 2. 数据生成

| 目标 | 命令 | 结果 |
|---|---|---|
| 1.21.1 | `bash gradlew runData` | BUILD SUCCESSFUL，产出 13 个配方 + 对应进度、2 个物品标签、`en_us.json` |
| 26.1.2 | `bash gradlew runClientData` | BUILD SUCCESSFUL，同上（26.1 的 MDG 已无 `data` 运行，改名为 `clientData`/`serverData`） |

生成物关键点（与上游一致，但换用 1.21 起的 `c:` 公共标签）：

```json
// data/specialised_cells/tags/item/ore_cell_storable.json
{"values": ["#c:ores", "#c:raw_materials", "#c:storage_blocks/raw_materials", "#c:dusts"]}
```

```json
// data/specialised_cells/recipe/armory_cell_housing.json (26.1 格式：ingredients 直接是 id 字符串)
{"type": "minecraft:crafting_shaped", "pattern": [" T ", "LHR", " B "], ...}
```

## 3. 专用服务器冒烟测试 + 无头自检

两个版本都启动真实专用服务器，并在 `ServerStartedEvent` 运行 `SelfTest`（`-Dspecialisedcells.selftest=true`），
跑完 13 项断言后自动 `halt`。

| 目标 | 启动 | 自检 |
|---|---|---|
| 1.21.1 | `Done (2.542s)!`（复用已有测试世界） | **passed=13 failed=0 → SELFTEST RESULT PASS** |
| 26.1.2 | `Done (1.328s)!`（复用已有测试世界） | **passed=13 failed=0 → SELFTEST RESULT PASS** |

（首次启动分别耗时 15.567s / 5.201s，差别主要是世界生成。完整日志见 `docs/logs/*-server.log`，
自检部分单列在 `docs/logs/*-server.log.selftest`。）

断言覆盖（两个版本的用例完全相同）：

| 断言 | 验证的行为 |
|---|---|
| `ore_cell_rejects_non_ore` | 标签过滤：泥土进不了矿物元件 |
| `ore_cell_accepts_ore` / `ore_cell_counts_insert` | 钻石矿可写入，`getAvailableStacks()` 计数正确 |
| `ore_cell_persists` | **销毁并重建元件库存实例后内容仍在**（说明 `drive_uuid` + 世界 `SavedData` 链路工作） |
| `ore_cell_extract` / `ore_cell_empty_after_extract` | 取出后计数归零、状态回到 `EMPTY` |
| `armory_cell_accepts_sword` / `armory_cell_rejects_ore` | 军械元件只收 `c:tools`/`c:armors` 类物品 |
| `book_cell_dedupes_same_enchantment` | 同附魔不同等级 = 同一类型（主键是附魔集合） |
| `book_cell_counts_new_enchantment` | 另一个附魔 = 新类型 |
| `book_cell_rejects_non_book` | 附魔书元件拒绝普通物品 |
| `config_accepts_whitelisted` / `config_rejects_others` | **分区过滤（配置槽）持久化**：写入配置后重建库存，白名单外物品被拒 |

自检代码位于 `selftest/SelfTest.java`，并且 `build.gradle` 里 `jar { exclude '**/selftest/**' }`，
**不会进入发布 jar**（两个 jar 内 `selftest` 条目数均为 0，已验证）。

### 服务器日志中的告警

除环境噪声（首次生成 `server.properties`、离线模式提示、`/proc/stat` 不可读、传送到参数歧义）外，没有本模组
相关的 ERROR/WARN。26.1.2 侧仅有 AE2 / GuideME 自身关于 `logoFile` 弃用的告警：

```
[modloading-worker-0/WARN] [ne.ne.ne.in.LogoFileWarningsHandler/]: Mod ae2 uses the deprecated `logoFile` property
```

## 4. 资源静态校验（弥补无法启动图形客户端）

本机没有显示输出，无法启动 MC 客户端，因此对客户端资源做了两项静态校验（脚本即席执行）：

| 校验 | 1.21.1 | 26.1.2 |
|---|---|---|
| 每个注册物品都有 `models/item/<id>.json` | ✅ 14/14 | ✅ 14/14 |
| 每个物品都有 `assets/<ns>/items/<id>.json`（26.1 的物品模型定义） | 不适用 | ✅ 14/14 |
| 驱动器内元件模型的 parent 正确 | ✅ `ae2:block/drive/drive_cell` | ✅ `ae2:block/drive_cell` |
| 所有 `parent` / `textures` / `model` 引用都能在自身资源或 AE2 jar 中解析 | ✅ 0 个未解析 | ✅ 0 个未解析 |
| 生成数据（配方/标签/语言）JSON 合法、语言键齐全 | ✅ | ✅ |

> 说明：物品染色在 26.1 由物品模型定义里的 `ae2:storage_cell_state` tint source 完成（与 AE2 自己的
> 存储元件 JSON 完全同构），因此「颜色是否显示正确」只能用真实客户端确认，本报告只保证数据格式与 AE2
> 自身一致、引用可解析。

## 5. 已知未验证项

1. **客户端渲染**：模型加载、tint 颜色、驱动器内 3D 元件外观需要带图形界面的客户端（本环境不可用）。
2. **多人联机 / AE2 网络实机行为**：只验证了元件库存 API 层的插入/取出/持久化，没有在真实 ME 网络里跑
   「存储总线 → 驱动器中元件」的完整链路（需要客户端或脚本化玩家）。
3. **跨版本存档迁移**：1.21.1 与 26.1.2 的存档格式不同（见 `04-port-implementation.md`），未提供 DataFixer。
