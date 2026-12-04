# CALYX for Android

CALYX is a Calyrox communication app project built with Kotlin, Jetpack Compose, and Material 3.

## Current stage

This is the first Android project scaffold and interface prototype.

- Native Android application
- Kotlin + Jetpack Compose + Material 3
- Minimum Android version: Android 5.0 (API 21)
- GitHub Actions workflow for cloud debug APK builds

## Important status notice

The current interface displays sample conversation data only. It does **not** send or receive messages. SMS/MMS, internet messaging, voice calls, accounts, encryption, and synchronization are future implementation stages and must be tested before being described as working.

Carrier SMS and ordinary carrier calls are handled by mobile networks and are not end-to-end encrypted by this app. End-to-end encryption can be provided only for supported CALYX internet communications after a secure protocol is implemented.

## Build an APK on GitHub

1. Upload this project to the repository's `main` branch, keeping the folder structure.
2. Open the repository's **Actions** tab.
3. Select **CALYX Android Build**.
4. Choose **Run workflow** if it has not started automatically.
5. Wait for the build to finish successfully.
6. Open the successful workflow run and download the `calyx-debug-apk` artifact.

The artifact contains a debug APK for testing. It is not a signed production release.

## Build configuration

- Android Gradle Plugin: 8.7.3
- Kotlin: 2.0.21
- Gradle: 8.9 (provided by GitHub Actions)
- JDK: 17
- Compile SDK: 35
- Minimum SDK: 21
- Target SDK: 35
