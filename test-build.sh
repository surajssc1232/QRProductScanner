#!/bin/bash

set -e

echo "🧪 Testing QR Product Scanner build configuration..."

# Test compilation only (no APK generation)
echo "🔍 Testing Kotlin compilation..."
./gradlew compileDebugKotlin

echo "🔍 Testing resource compilation..."
./gradlew generateDebugResources

echo "✅ Build configuration test completed successfully!"
echo "📋 To build APK, run: ./build.sh"
echo "📋 To build release APK, run: ./build-release.sh"