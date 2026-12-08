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
| 军械元件 | 1k / 4k / 16k / 64k / 256k | `c:tools`、`c:armors`，以及马铠、鞘翅、打火石、胡萝卜钓竿、AE2 的熵变机械臂与充能杖等 |
| 矿物元件 | 1k / 4k / 16k / 64k / 256k | `c:ores`、`c:raw_materials`、`c:dusts`、`c:storage_blocks/raw_materials` |
| 附魔书元件 | 1k / 4k / 16k / 64k / 256k | 附魔书；同附魔不同等级算同一类型 |

- 对应外壳（housing）在工作台合成，元件 = 外壳 + AE2 的存储元件核心
- 支持逆变卡、溢出销毁卡、均分卡；可在 AE2 的元件工作台里做分区过滤（含按标签过滤）
- 元件内容保存在世界存档中，物品本身只记录 UUID 与计数，不会撑爆物品数据

## 许可

MIT，见 [`LICENSE.txt`](LICENSE.txt)。
原模组 © 2023 Thiakil；NeoForge 26.1.2 移植 © 2026 adeahejshshsh。
