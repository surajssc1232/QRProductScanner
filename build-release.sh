#!/bin/bash

set -e

echo "🚀 Building QR Product Scanner (Release)..."

# Clean previous builds
echo "🧹 Cleaning previous builds..."
./gradlew clean

# Build release APK
echo "📱 Building release APK..."
./gradlew assembleRelease

# Check if APK was created
if [ -f "app/build/outputs/apk/release/app-release-unsigned.apk" ]; then
    echo "✅ Release APK built successfully!"
    echo "📍 Location: app/build/outputs/apk/release/app-release-unsigned.apk"
    echo "⚠️  Note: APK is unsigned. Sign it before distribution."
else
    echo "❌ Failed to build release APK"
    exit 1
fi

echo "🎉 Release build completed successfully!"