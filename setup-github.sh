#!/bin/bash
# GitHub Repository Setup Script
# For Tejas Patil - Vehicle Diagnostics Software Engineer

echo "🚗 DTC Diagnostic Tool - Repository Setup"
echo "=========================================="
echo ""
echo "This script will help you push this automotive diagnostic tool to GitHub"
echo ""

# Check if GitHub CLI is installed
if command -v gh &> /dev/null; then
    echo "✅ GitHub CLI detected"
    echo ""
    echo "Would you like to create a new repository automatically? (y/n)"
    read -r response
    if [[ "$response" == "y" || "$response" == "Y" ]]; then
        gh repo create dtc-diagnostic-tool --public --description "Professional JavaFX application for automotive diagnostic trouble code management - by Vehicle Diagnostics Software Engineer Tejas Patil" --clone=false
        git remote add origin https://github.com/$(gh api user --jq .login)/dtc-diagnostic-tool.git
    fi
else
    echo "ℹ️  GitHub CLI not found. Manual setup required."
    echo ""
    echo "Please create a new repository on GitHub:"
    echo "1. Go to https://github.com/new"
    echo "2. Repository name: dtc-diagnostic-tool"
    echo "3. Description: Professional JavaFX application for automotive diagnostic trouble code management"
    echo "4. Make it public (to showcase your work)"
    echo "5. Don't initialize with README (we already have one)"
    echo ""
    echo "Then run these commands:"
    echo "git remote add origin https://github.com/YOUR_USERNAME/dtc-diagnostic-tool.git"
fi

echo ""
echo "Final steps:"
echo "git branch -M main"
echo "git push -u origin main"
echo ""
echo "🎯 Your automotive software engineering portfolio is ready!"
echo "🚗 Perfect for Vehicle Diagnostics and Automotive Software Engineering positions"