# Specialised Cells — NeoForge 1.21.1 移植版

上游工程：[thiakil/SpecialisedCells](https://github.com/thiakil/SpecialisedCells)（NeoForge 1.20.4 / AE2 17.x，MIT）

本分支是该模组移植到 **Minecraft 1.21.1 / NeoForge 21.1.267 / AE2 19.2.20** 的工程。

仓库按分支区分版本：[`1.21.1`](../../tree/1.21.1)（本分支）、[`26.1.2`](../../tree/26.1.2)；
版本矩阵、AE2/NeoForge 接口核对、实现说明与验证报告在 [`main` 分支的 docs/](../../tree/main/docs)。

## 署名与许可

- 原作者：**Thiakil**（原模组代码与美术资源，MIT License，见 `LICENSE.txt`）
- 本项目是 [thiakil/SpecialisedCells](https://github.com/thiakil/SpecialisedCells) 的**衍生作品**（MIT），原始版权归 **Thiakil**；改动部分版权归 adeahejshshsh
- 1.21.1 移植：**adeahejshshsh**
- 许可证：**MIT**，完整文本见 `LICENSE.txt`（同时打包在 jar 的 `META-INF/LICENSE.txt`），其中保留原作者版权声明
- Java 包名：`com.adeahejshshsh.specialisedcells`（模组 ID 仍为 `specialised_cells`，以保持存档 / 配方 / 标签兼容）

## 目标环境

| 项 | 值 |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.267 |
| AE2（appliedenergistics2-neoforge） | 19.2.20 |
| Java | 21 |
| 构建插件 | ModDevGradle 2.0.148（Gradle 8.10.2） |

## 构建

```bash
bash fetch-deps.sh          # 下载 AE2 19.2.20 与 GuideME 21.1.22 到 libs/
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-arm64
bash gradlew build          # 产物: build/libs/specialised_cells-1.21.1-<version>.jar
bash gradlew runData        # 生成 src/generated/resources（配方 / 标签 / 语言文件）
bash gradlew runServer      # 开发服务器冒烟测试（需 run/mods 内有 AE2）
```

> Android 共享存储（`/storage/emulated/0`）是 `noexec` 挂载，因此用 `bash gradlew` 而不是 `./gradlew`。

AE2 / GuideME 依赖由 `fetch-deps.sh` 下载到 `libs/`（Modrinth 官方发布件，二进制不进仓库）。
开发环境运行时把同一批 jar 放进 `run/mods/` 即可被 FML 作为模组加载。

## 内容

与原模组一致：

- 3 类专用存储元件：**军械（Armory）**、**矿物（Ore）**、**附魔书（Enchanted Book）**，各 1k/4k/16k（矿物另有 64k）
- 对应外壳（housing）、`tag_wrapper` 内部物品、创造模式物品栏
- 分区过滤（含按标签过滤）、逆变卡 / 溢出销毁卡 / 均分卡支持
- 存储内容存放于世界存档数据（`SavedData`），物品栈只保存 UUID 与计数
