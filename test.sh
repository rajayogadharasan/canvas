#!/usr/bin/env bash
set -e
ROOT="$(cd "$(dirname "$0")" && pwd)"
BUILD="$ROOT/.test-build"
rm -rf "$BUILD"
mkdir -p "$BUILD"
javac -d "$BUILD" \
  "$ROOT"/src/main/java/com/example/canvas/*.java \
  "$ROOT"/src/test/java/com/example/canvas/*.java
java -ea -cp "$BUILD" com.example.canvas.CanvasTest
rm -rf "$BUILD"
