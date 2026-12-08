# Specialised Cells（NeoForge 26.1.2）

Applied Energistics 2 的专用存储元件附加模组：**军械**、**矿物**、**附魔书** 三类存储元件，
只允许存放对应类别的物品，从而把 ME 网络的存储按用途分开。

原版模组：[thiakil/SpecialisedCells](https://github.com/thiakil/SpecialisedCells)（MIT）。

## 环境要求

| 项 | 版本 |
|---|---|
| Minecraft | 26.1.2 |
| NeoForge | 26.1.2.x |
| Applied Energistics 2 | 26.1.x |
| GuideME（AE2 的前置） | 26.1.x |

## 安装

1. 从 [Releases](../../releases) 下载 `specialised_cells-26.1.2-1.1.0.jar`
2. 与 Applied Energistics 2（及它需要的 GuideME）一起放进 `mods/` 目录
3. 启动游戏

## 内容

| 元件 | 容量 | 可存放 |
|---|---|---|
| 军械元件 | 1k / 4k / 16k / 64k / 256k / 1M / 4M / 16M / 64M / 256M | `c:tools`、`c:armors`，以及马铠、鞘翅、打火石、胡萝卜钓竿、AE2 的熵变机械臂与充能杖等 |
| 矿物元件 | 1k / 4k / 16k / 64k / 256k / 1M / 4M / 16M / 64M / 256M | `c:ores`、`c:raw_materials`、`c:dusts`、`c:storage_blocks/raw_materials` |
| 附魔书元件 | 1k / 4k / 16k / 64k / 256k / 1M / 4M / 16M / 64M / 256M | 附魔书；同附魔不同等级算同一类型 |
| 军械通用磁盘 | 1k / 4k / 16k / 64k / 256k / 1M / 4M / 16M / 64M / 256M | 军械类物品，没有类型上限；代价是 1 个物品占 1 字节 |
| 矿物通用磁盘 | 1k / 4k / 16k / 64k / 256k / 1M / 4M / 16M / 64M / 256M | 矿物类物品，没有类型上限；同上 |
| 附魔书通用磁盘 | 1k / 4k / 16k / 64k / 256k / 1M / 4M / 16M / 64M / 256M | 附魔书，没有类型上限；同上 |

- 对应外壳（housing）在工作台合成，元件 = 外壳 + AE2 的存储元件核心
- **1M ~ 256M** 档位需要可选前置 [MEGA Cells](https://github.com/62832/MEGACells)：未安装时这 15 个元件**根本不会注册**（游戏里不存在），配方同时被条件屏蔽
- **通用磁盘**的 1k~256k 需可选前置 [AE2Things](https://github.com/Technici4n/AE2Things-Forge)，1M~256M 需可选前置 [AE2MEGAThings](https://github.com/Lapis256/AE2MEGAThings)：未安装对应前置时，那一档的磁盘**不会注册**（游戏里不存在）。两者目前都只发布到 1.21.1，所以在 26.1.2 上这三类通用磁盘整体不会出现
- 支持逆变卡、溢出销毁卡、均分卡；可在 AE2 的元件工作台里做分区过滤（含按标签过滤）
- 元件内容保存在世界存档中，物品本身只记录 UUID 与计数，不会撑爆物品数据

## 许可

MIT，见 [`LICENSE.txt`](LICENSE.txt)。
原模组 © 2023 Thiakil；NeoForge 26.1.2 移植 © 2026 adeahejshshsh。
