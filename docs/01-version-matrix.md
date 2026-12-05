# 目标版本矩阵与事实来源

所有版本号都来自官方发布元数据（不是凭记忆猜测），命令与返回值记录在下面，便于复核。

## 1. 版本矩阵

| 目标 | Minecraft | NeoForge | AE2（appliedenergistics2-neoforge） | GuideME（AE2 前置） | Java | Gradle / 插件 |
|---|---|---|---|---|---|---|
| 1.21.1 分支 | 1.21.1 | **21.1.267** | **19.2.20** | 21.1.22 | 21 | Gradle 8.10.2 + ModDevGradle 2.0.148 |
| 26.1.2 分支 | 26.1.2 | **26.1.2.130** | **26.1.14-beta** | 26.1.17-beta | 25 | Gradle 9.2.1 + ModDevGradle 2.0.141 |

## 2. 证据

### 2.1 Minecraft 版本与 Java 要求

```bash
curl -sS https://piston-meta.mojang.com/mc/game/version_manifest_v2.json
# latest: {"release": "26.3", "snapshot": "26.4-rc-1"}
# 26.1 系列存在：26.1, 26.1.1, 26.1.2, 26.1.2-rc-1, ...
```

26.1.2 的版本清单（`https://piston-meta.mojang.com/v1/packages/2e24cd7bdce60b3877c9099e16bd1da74e5eb6b7/26.1.2.json`）：

```json
"javaVersion": {"component": "java-runtime-epsilon", "majorVersion": 25}
```

→ **26.1.2 需要 Java 25**；1.21.1 需要 Java 21（NeoForge 21.1 文档与 AE2 `1.21.1` 分支的 `java_version=21` 一致）。

### 2.2 NeoForge 版本

```bash
curl -sS https://maven.neoforged.net/releases/net/neoforged/neoforge/maven-metadata.xml
# 21.1 线： ... 21.1.266, 21.1.267, 21.1.268
# 26.1.2 线： ... 26.1.2.126, 26.1.2.127, 26.1.2.128, 26.1.2.129, 26.1.2.130
```

> 注意：NeoForge 版本号是 `<MC major>.<MC minor>.<neo patch>`，所以 **26.1.2 对应的 NeoForge 是 26.1.2.x**，
> 而 1.21.1 对应 21.1.x。1.21.1 侧使用 21.1.267（本机 Gradle 缓存里已有该版本，可离线复用）。

### 2.3 AE2 版本

```bash
# Modrinth 官方 API（AE2 官方发布渠道之一）
curl -sS "https://api.modrinth.com/v2/project/ae2/version?loaders=[\"neoforge\"]&game_versions=[\"1.21.1\"]"
# → 19.2.20, 19.2.19, ... （最新 19.2.20）

curl -sS "https://api.modrinth.com/v2/project/ae2/version?loaders=[\"neoforge\"]&game_versions=[\"26.1.2\"]"
# → 26.1.14-beta, 26.1.13-beta, ...
```

AE2 源码分支（用于核对 API 签名）：

- `https://github.com/AppliedEnergistics/Applied-Energistics-2/tree/1.21.1` — `gradle.properties`: `minecraft_version=1.21.1`, `neoforge_version=21.1.169`, `java_version=21`, `guideme_version=21.1.1`
- `https://github.com/AppliedEnergistics/Applied-Energistics-2/tree/26.1` — `gradle.properties`: `minecraft_version=26.1.2`, `neoforge_version=26.1.2.126`, `java_version=25`, `guideme_version=26.1.17-beta`

### 2.4 GuideME（AE2 的必需前置）

AE2 19.2.20 / 26.1.14-beta 的 `neoforge.mods.toml` 都声明了 `guideme` 依赖。开发环境启动时若缺少会直接报：

```
Missing or unsupported mandatory dependencies:
    Mod ID: 'guideme', Requested by: 'ae2', Expected range: '[21.1.1,)', Actual version: '[MISSING]'
```

```bash
curl -sS "https://api.modrinth.com/v2/project/guideme/version?loaders=[\"neoforge\"]&game_versions=[\"1.21.1\"]"   # 21.1.22
curl -sS "https://api.modrinth.com/v2/project/guideme/version?loaders=[\"neoforge\"]&game_versions=[\"26.1.2\"]"   # 26.1.17-beta
```

### 2.5 官方文档

- AE2 官方附加模组 API 文档：`API.md`（仓库根目录，线上版 <https://appliedenergistics.github.io/api.html>），
  Javadoc：<https://appliedenergistics.github.io/javadoc/>
- AE2 玩家/整合包文档：<https://guide.appliedenergistics.org/>
- NeoForge 官方文档：<https://docs.neoforged.net/>（本环境该域名不可达，改用 NeoForge 源码 jar
  `neoforge-<version>-sources.jar` 作为权威接口来源，见 `03-neoforge-mc-api-diffs.md`）
- ModDevGradle 文档：<https://github.com/neoforged/ModDevGradle>
