#!/usr/bin/env bash
# 下载本工程所需的第三方依赖（AE2 与它的前置 GuideME）到 libs/。
# 依赖来自 Modrinth 上的官方发布件；仓库不提交这些二进制（AE2 为 LGPL-3.0，GuideME 为 MIT）。
set -euo pipefail

cd "$(dirname "${BASH_SOURCE[0]}")"

fetch() {
    local url="$1" dest="$2"
    if [[ -f "$dest" ]]; then
        echo "已存在: $dest"
        return
    fi
    mkdir -p "$(dirname "$dest")"
    echo "下载 $dest ..."
    curl -fL --retry 3 --retry-delay 2 -o "$dest" "$url"
    echo "  -> $dest ($(wc -c < "$dest") bytes)"
}

# Minecraft 1.21.1 / NeoForge 21.1
fetch "https://cdn.modrinth.com/data/XxWD5pD3/versions/7Ac6mXbf/appliedenergistics2-19.2.20.jar" \
      "libs/appliedenergistics2-19.2.20.jar"
fetch "https://cdn.modrinth.com/data/Ck4E7v7R/versions/QeYKsstN/guideme-21.1.22.jar" \
      "libs/guideme-21.1.22.jar"

echo
echo "完成。开发环境运行前把 jar 放进 run/mods/："
echo "  mkdir -p run/mods && cp libs/*.jar run/mods/"
