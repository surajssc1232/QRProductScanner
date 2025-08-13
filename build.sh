#!/bin/bash

set -e

echo "🔨 Building QR Product Scanner..."

# Clean previous builds
echo "🧹 Cleaning previous builds..."
./gradlew clean

# Build debug APK
echo "📱 Building debug APK..."
./gradlew assembleDebug

# Check if APK was created
if [ -f "app/build/outputs/apk/debug/app-debug.apk" ]; then
    echo "✅ Debug APK built successfully!"
    echo "📍 Location: app/build/outputs/apk/debug/app-debug.apk"
else
    echo "❌ Failed to build debug APK"
    exit 1
fi

echo "🎉 Build completed successfully!"