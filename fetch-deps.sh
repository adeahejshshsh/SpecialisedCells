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

# Minecraft 26.1.2 / NeoForge 26.1.2
fetch "https://cdn.modrinth.com/data/XxWD5pD3/versions/mpyl4AMr/appliedenergistics2-26.1.14-beta.jar" \
      "libs/appliedenergistics2-26.1.14-beta.jar"
fetch "https://cdn.modrinth.com/data/Ck4E7v7R/versions/OTeLaTlN/guideme-26.1.17-beta.jar" \
      "libs/guideme-26.1.17-beta.jar"

echo
echo "完成。开发环境运行前把 jar 放进 run/mods/："
echo "  mkdir -p run/mods && cp libs/*.jar run/mods/"
