#!/usr/bin/env bash
# 下载两个移植工程所需的第三方依赖（AE2 与它的前置 GuideME）到各自的 libs/ 目录。
# 依赖来自 Modrinth 上的官方发布件；仓库不直接提交这些二进制文件（AE2 为 LGPL-3.0，GuideME 为 MIT）。
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"

fetch() {
    local url="$1" dest="$2" name="$3"
    if [[ -f "$dest" ]]; then
        echo "已存在: ${dest#"$ROOT"/}"
        return
    fi
    mkdir -p "$(dirname "$dest")"
    echo "下载 $name ..."
    curl -fL --retry 3 --retry-delay 2 -o "$dest" "$url"
    echo "  -> ${dest#"$ROOT"/} ($(wc -c < "$dest") bytes)"
}

# 1.21.1：AE2 19.2.20（MC 1.21.1 / NeoForge 21.1）
fetch "https://cdn.modrinth.com/data/XxWD5pD3/versions/7Ac6mXbf/appliedenergistics2-19.2.20.jar" \
      "$ROOT/port-1.21.1-neoforge/libs/appliedenergistics2-19.2.20.jar" "AE2 19.2.20"
fetch "https://cdn.modrinth.com/data/Ck4E7v7R/versions/QeYKsstN/guideme-21.1.22.jar" \
      "$ROOT/port-1.21.1-neoforge/libs/guideme-21.1.22.jar" "GuideME 21.1.22"

# 26.1.2：AE2 26.1.14-beta（MC 26.1.2 / NeoForge 26.1.2）+ GuideME 26.1.17-beta
fetch "https://cdn.modrinth.com/data/XxWD5pD3/versions/mpyl4AMr/appliedenergistics2-26.1.14-beta.jar" \
      "$ROOT/port-26.1.2-neoforge/libs/appliedenergistics2-26.1.14-beta.jar" "AE2 26.1.14-beta"
fetch "https://cdn.modrinth.com/data/Ck4E7v7R/versions/OTeLaTlN/guideme-26.1.17-beta.jar" \
      "$ROOT/port-26.1.2-neoforge/libs/guideme-26.1.17-beta.jar" "GuideME 26.1.17-beta"

echo
echo "完成。开发环境运行前把 jar 复制到 run/mods/："
echo "  mkdir -p port-1.21.1-neoforge/run/mods && cp port-1.21.1-neoforge/libs/*.jar port-1.21.1-neoforge/run/mods/"
echo "  mkdir -p port-26.1.2-neoforge/run/mods && cp port-26.1.2-neoforge/libs/*.jar port-26.1.2-neoforge/run/mods/"
