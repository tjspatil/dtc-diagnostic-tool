#!/bin/bash

# Script to create a macOS .app bundle for the Spring Framework JavaFX application

echo "Creating macOS .app bundle..."

# First, build the JAR
mvn clean package

# Remove existing dist directory if it exists
rm -rf dist

# Create the .app bundle using jpackage
jpackage \
  --input target \
  --name "SpringFrameworkDemo" \
  --main-jar "spring-framework-demo-1.0.0.jar" \
  --main-class "org.springframework.boot.loader.launch.JarLauncher" \
  --type app-image \
  --dest dist \
  --app-version "1.0.0" \
  --vendor "Your Company" \
  --description "Spring Framework JavaFX Demo Application" \
  --mac-package-identifier "com.example.springframeworkdemo"

echo "macOS .app bundle created in dist/ directory"
echo "You can now run: open dist/SpringFrameworkDemo.app"