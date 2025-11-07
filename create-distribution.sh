#!/bin/bash

# Script to create a distributable package of SpringFrameworkDemo

echo "📦 Creating distribution package for SpringFrameworkDemo..."

# Check if the app exists
if [ ! -d "dist/SpringFrameworkDemo.app" ]; then
    echo "❌ Error: SpringFrameworkDemo.app not found in dist/ directory"
    echo "Please run ./create-macos-app.sh first"
    exit 1
fi

# Create distribution directory
mkdir -p distribution

# Method 1: Create ZIP file
echo "🗜️  Creating ZIP file..."
cd dist
zip -r ../distribution/SpringFrameworkDemo-macOS.zip SpringFrameworkDemo.app -q
cd ..
echo "✅ Created: distribution/SpringFrameworkDemo-macOS.zip"

# Method 2: Create DMG file (professional installer)
echo "💿 Creating DMG installer..."
hdiutil create -srcfolder dist/SpringFrameworkDemo.app \
  -volname "SpringFrameworkDemo" \
  -fs HFS+ -format UDZO \
  distribution/SpringFrameworkDemo-Installer.dmg -quiet

if [ $? -eq 0 ]; then
    echo "✅ Created: distribution/SpringFrameworkDemo-Installer.dmg"
else
    echo "⚠️  DMG creation failed (but ZIP is available)"
fi

# Show distribution info
echo ""
echo "📊 Distribution Summary:"
echo "========================================"
ls -lh distribution/
echo ""
echo "🌍 Ready for Distribution:"
echo "• ZIP file: For simple sharing via email/cloud"
echo "• DMG file: For professional macOS installation"
echo ""
echo "🎯 Recipients need:"
echo "• macOS 10.14 or later"
echo "• ~200MB free disk space"
echo "• No Java installation required"
echo ""
echo "📋 Instructions for recipients:"
echo "1. Download either ZIP or DMG file"
echo "2. Extract/mount and copy SpringFrameworkDemo.app to Applications"
echo "3. Double-click to launch"
echo "4. If security warning appears: System Preferences → Security → Open Anyway"
echo ""
echo "🎉 Your app is ready for independent distribution!"