#!/usr/bin/env bash
set -e
ROOT="$(cd "$(dirname "$0")" && pwd)"
BUILD="$ROOT/.build"
rm -rf "$BUILD"
mkdir -p "$BUILD"
javac -d "$BUILD" "$ROOT"/src/main/java/com/example/canvas/*.java
exec java -cp "$BUILD" com.example.canvas.Main
