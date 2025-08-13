#!/bin/bash

set -e

echo "🔧 Setting up QR Product Scanner build environment..."

# Check for Android SDK
if [ -z "$ANDROID_HOME" ]; then
    echo "⚠️  ANDROID_HOME not set. Checking common locations..."
    
    # Common Android SDK locations
    POSSIBLE_SDK_PATHS=(
        "$HOME/Android/Sdk"
        "$HOME/Library/Android/sdk"
        "/opt/android-sdk"
        "/usr/local/android-sdk"
    )
    
    for path in "${POSSIBLE_SDK_PATHS[@]}"; do
        if [ -d "$path" ]; then
            echo "📱 Found Android SDK at: $path"
            echo "sdk.dir=$path" > local.properties
            echo "✅ Created local.properties with SDK path"
            break
        fi
    done
    
    if [ ! -f "local.properties" ]; then
        echo "❌ Android SDK not found in common locations."
        echo "Please install Android SDK and set ANDROID_HOME environment variable or"
        echo "create local.properties file with: sdk.dir=/path/to/android/sdk"
        echo ""
        echo "To install Android SDK:"
        echo "1. Download Android Studio from https://developer.android.com/studio"
        echo "2. Or use command line tools: https://developer.android.com/studio/command-line"
        exit 1
    fi
else
    echo "📱 Using Android SDK from ANDROID_HOME: $ANDROID_HOME"
    echo "sdk.dir=$ANDROID_HOME" > local.properties
    echo "✅ Created local.properties with SDK path"
fi

echo "🎉 Setup completed! You can now run ./build.sh to build the project."