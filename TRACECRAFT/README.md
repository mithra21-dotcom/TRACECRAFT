# TRACECRAFT

Native lost-and-found and missing-pet community app built with Kotlin, Jetpack Compose, and Material 3. A custom animated splash leads into a first-run introduction for lost items, found items, and missing pets. Onboarding completion is stored on-device.

## Requirements

- JDK 17
- Android SDK with Android 15 (API 35) and Android SDK Build-Tools 35.0.0

Set `ANDROID_HOME` or `ANDROID_SDK_ROOT` to your Android SDK location. Alternatively, create a local `local.properties` file containing `sdk.dir=<your Android SDK path>`; this machine-specific file is ignored by Git.

## Build

On Windows:

```powershell
.\gradlew.bat assembleDebug
```

On macOS or Linux:

```sh
./gradlew assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Architecture and project structure

```text
TRACECRAFT/
├── app/
│   └── src/main/
│       ├── java/com/tracecraft/app/
│       │   │   ├── data/repository/    # Local onboarding preferences
│       │   │   ├── di/                 # App container and ViewModel factory
│       │   │   ├── domain/repository/  # Onboarding persistence contract
│       │   │   ├── presentation/
│       │   │   │   ├── components/     # Shared logo and responsive layout
│       │   │   │   ├── home/
│       │   │   │   ├── navigation/
│       │   │   │   ├── onboarding/    # First-run flow and UI state
│       │   │   │   └── splash/        # Animated brand introduction
│       │   │   └── ui/theme/           # Material 3 palette and typography
│       │   ├── MainActivity.kt
│       │   └── TraceCraftApplication.kt
│       └── AndroidManifest.xml
├── build.gradle.kts
├── gradle/
│   └── wrapper/gradle-wrapper.properties
├── gradle.properties
└── settings.gradle.kts
```
