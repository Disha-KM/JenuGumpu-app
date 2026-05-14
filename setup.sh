#!/bin/bash
# Run this once to download the Gradle wrapper JAR (required for first build)
echo "Downloading Gradle wrapper JAR..."
curl -sL "https://github.com/gradle/gradle/raw/v8.9.0/gradle/wrapper/gradle-wrapper.jar" \
  -o gradle/wrapper/gradle-wrapper.jar
echo "Done! You can now open the project in Android Studio."
