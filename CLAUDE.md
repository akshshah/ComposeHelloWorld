# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Kotlin Multiplatform project targeting Android, iOS, and Desktop (JVM). It uses Compose Multiplatform for shared UI, Koin for dependency injection, Ktor for networking, and DataStore for preferences.

## Build Commands

**Android:**
```bash
./gradlew :composeApp:assembleDebug
```

**Desktop:**
```bash
./gradlew :composeApp:run
```

**iOS:**
- Open the `iosApp` directory in Xcode and run from there
- The iOS project references the Kotlin framework which is compiled via the "Compile Kotlin Framework" build phase

**Multiplatform framework (for iOS):**
```bash
./gradlew :composeApp:linkReleaseFrameworkIosArm64
./gradlew :composeApp:linkReleaseFrameworkIosSimulatorArm64
```

## Architecture

**Modules:**
- `composeApp` - Contains all shared Kotlin code organized by target platform
  - `commonMain/kotlin` - Shared code for all platforms
  - `androidMain/kotlin` - Android-specific code (Activity, etc.)
  - `iosMain/kotlin` - iOS-specific code (MainViewController entry point)
  - `jvmMain/kotlin` - Desktop-specific code
  - `nativeMain` - Native-specific code (uses Darwin Ktor client)

- `iosApp` - Native iOS application with SwiftUI entry point

**iOS Integration:**
- `composeApp/src/iosMain/kotlin/org/example/composehelloworld/MainViewController.kt` defines `MainViewController()` which returns a `ComposeUIViewController`
- `iosApp/iosApp/ContentView.swift` wraps this in `ComposeView: UIViewControllerRepresentable`
- `iosApp/iosApp/iOSApp.swift` is the SwiftUI App entry point
- The iOS build depends on the static "ComposeApp" framework (configured in composeApp/build.gradle.kts)

**Frameworks:**
- DI: Koin 4.2.1 with BOM-based dependencies
- Networking: Ktor 3.4.2 with different engines per platform (OkHttp for Android/JVM, Darwin for iOS)
- Persistence: DataStore 1.1.1
- Navigation: Compose Navigation 2.9.2
- Serialization: Kotlinx Serialization 1.11.0

**Key Entry Points:**
- Android: `composeApp/src/androidMain/kotlin/org/example/composehelloworld/MainActivity.kt`
- iOS: `composeApp/src/iosMain/kotlin/org/example/composehelloworld/MainViewController.kt`
- Desktop: `composeApp/src/jvmMain/kotlin/org/example/composehelloworld/Main.kt`

**Platform-Specific Dependencies:**
- Android uses Ktor OkHttp client
- iOS uses Ktor Darwin client (Darwin.create())
- Desktop uses Ktor OkHttp client and OSHI for system info