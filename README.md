# Specialised Cells — NeoForge 1.21.1 / 26.1.2 移植

上游模组：[**thiakil/SpecialisedCells**](https://github.com/thiakil/SpecialisedCells)（Applied Energistics 2 的专用存储元件附加模组）

本仓库把它移植到两个目标平台，两者都基于官方发布元数据与官方源码/文档核对接口，不是靠记忆猜 API。

| 目录 | Minecraft | NeoForge | AE2 | Java |
|---|---|---|---|---|
| [`port-1.21.1-neoforge/`](port-1.21.1-neoforge/) | 1.21.1 | 21.1.267 | 19.2.20 | 21 |
| [`port-26.1.2-neoforge/`](port-26.1.2-neoforge/) | 26.1.2 | 26.1.2.130 | 26.1.14-beta（+ GuideME 26.1.17-beta） | 25 |

当前版本 **1.0.0**（两个工程一致，jar 名带 MC 版本后缀：`specialised_cells-1.21.1-1.0.0.jar`、
`specialised_cells-26.1.2-1.0.0.jar`）。

- 上游快照：本地 `git clone https://github.com/thiakil/SpecialisedCells upstream`（NeoForge 1.20.4 / AE2 17.x，
  不随本仓库分发，仅用于逐文件对照）
- 移植文档：[`docs/`](docs/)
  - [01 版本矩阵与事实来源](docs/01-version-matrix.md)
  - [02 AE2 API 事实清单](docs/02-ae2-api-notes.md)
  - [03 NeoForge / Minecraft API 差异](docs/03-neoforge-mc-api-diffs.md)
  - [04 移植实现说明](docs/04-port-implementation.md)
  - [05 验证报告](docs/05-verification.md)

## 署名与许可证

- 原作者 **Thiakil**，原模组以 **MIT** 许可发布
- 本移植同样以 **MIT** 发布，`LICENSE.txt` 中保留原作者的版权声明；`neoforge.mods.toml` 的
  `authors` / `credits` 字段同时标注原作者与本移植者 **adeahejshshsh**
- Java 包名：`com.adeahejshshsh.specialisedcells`；模组 ID 保持 `specialised_cells` 不变
  （这样存档、配方、标签、升级卡组都保持兼容）

## 快速构建

```bash
# 0. 取第三方依赖（AE2 / GuideME 官方发布 jar，约 30 MB）
bash tools/fetch-deps.sh

# 1. 1.21.1
cd port-1.21.1-neoforge && bash gradlew build

# 2. 26.1.2
cd port-26.1.2-neoforge && bash gradlew build
```

产物在各自的 `build/libs/`。Android 共享存储是 `noexec`，所以用 `bash gradlew` 而不是 `./gradlew`；
Gradle 自身可用 JDK 21 启动，编译由 toolchain（21 / 25）负责。

## 目录说明

| 路径 | 内容 |
|---|---|
| `upstream/` | 上游仓库快照（本地 `git clone`，未纳入版本库，用于逐文件对照） |
| `port-1.21.1-neoforge/` | 1.21.1 移植工程（可直接 `bash gradlew build`） |
| `port-26.1.2-neoforge/` | 26.1.2 移植工程（可直接 `bash gradlew build`） |
| `docs/` | 版本矩阵、AE2 / NeoForge API 事实清单、实现说明、验证报告 |
| `docs/logs/` | 两个版本的构建、数据生成、服务器启动与自检日志 |
| `.tmp/` | 核验用的临时材料（未纳入版本库）：AE2 `1.21.1` / `26.1` 分支源码克隆、官方元数据 JSON |
| `tools/fetch-deps.sh` | 下载 AE2 / GuideME 到各工程的 `libs/`（二进制不进仓库，AE2 为 LGPL-3.0） |

`.tmp/` 与 `upstream/` 只用于「查证接口签名 / 对照上游」，不参与构建。
