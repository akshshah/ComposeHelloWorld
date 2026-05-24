# ComposeHelloWorld

This is a Kotlin Multiplatform project targeting Android, iOS, and Desktop (JVM). It uses Compose Multiplatform for shared UI, Koin for dependency injection, Ktor for networking, and DataStore for preferences.

## Build and Run

### Android

To build and run the development version of the Android app, use the run configuration from the run widget in your IDE's toolbar or build it directly from the terminal:

- on macOS/Linux
  ```shell
  ./gradlew :composeApp:assembleDebug
  ```
- on Windows
  ```shell
  .\gradlew.bat :composeApp:assembleDebug
  ```

### Desktop

To build and run the development version of the desktop app, use the run configuration from the run widget in your IDE's toolbar or run it directly from the terminal:

- on macOS/Linux
  ```shell
  ./gradlew :composeApp:run
  ```
- on Windows
  ```shell
  .\gradlew.bat :composeApp:run
  ```

### iOS

To build and run the development version of the iOS app, use the run configuration from the run widget in your IDE's toolbar or open the `/iosApp` directory in Xcode and run it from there.

---

## Project Structure

This project uses Kotlin Multiplatform with Compose Multiplatform for shared UI across platforms. The key components are:

- `composeApp` - Contains all shared Kotlin code organized by target platform
  - `commonMain/kotlin` - Shared code for all platforms
  - `androidMain/kotlin` - Android-specific code (Activity, etc.)
  - `iosMain/kotlin` - iOS-specific code (MainViewController entry point)
  - `jvmMain/kotlin` - Desktop-specific code
  - `nativeMain` - Native-specific code (uses Darwin Ktor client)

- `iosApp` - Native iOS application with SwiftUI entry point

## Key Entry Points

- Android: `composeApp/src/androidMain/kotlin/org/example/composehelloworld/MainActivity.kt`
- iOS: `composeApp/src/iosMain/kotlin/org/example/composehelloworld/MainViewController.kt`
- Desktop: `composeApp/src/jvmMain/kotlin/org/example/composehelloworld/Main.kt`

## Frameworks and Dependencies

- DI: Koin 4.2.1 with BOM-based dependencies
- Networking: Ktor 3.4.2 with different engines per platform (OkHttp for Android/JVM, Darwin for iOS)
- Persistence: DataStore 1.1.1
- Navigation: Compose Navigation 2.9.2
- Serialization: Kotlinx Serialization 1.11.0

## iOS Integration

The iOS integration works through a combination of Kotlin and Swift code:

- `composeApp/src/iosMain/kotlin/org/example/composehelloworld/MainViewController.kt` defines `MainViewController()` which returns a `ComposeUIViewController`
- `iosApp/iosApp/ContentView.swift` wraps this in `ComposeView: UIViewControllerRepresentable`
- `iosApp/iosApp/iOSApp.swift` is the SwiftUI App entry point
- The iOS build depends on the static "ComposeApp" framework (configured in composeApp/build.gradle.kts)

## Platform-Specific Dependencies

- Android uses Ktor OkHttp client
- iOS uses Ktor Darwin client (Darwin.create())
- Desktop uses Ktor OkHttp client and OSHI for system info

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…