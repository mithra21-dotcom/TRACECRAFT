# TRACECRAFT

Native rainwater collection planner built with Kotlin, Jetpack Compose, and Material 3. It includes a harvest estimator, a saved estimate dashboard/history, and planning guidance.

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

## Project structure

```text
TRACECRAFT/
├── app/
│   └── src/main/
│       ├── java/com/tracecraft/app/
│       │   ├── data/repository/        # Local SharedPreferences-backed storage
│       │   ├── di/                     # App container and ViewModel factory
│       │   ├── domain/
│       │   │   ├── model/
│       │   │   ├── repository/         # Repository contracts
│       │   │   └── usecase/
│       │   ├── presentation/
│       │   │   ├── calculator/
│       │   │   ├── components/         # Reusable Compose UI
│       │   │   ├── dashboard/
│       │   │   ├── guide/
│       │   │   ├── history/
│       │   │   └── navigation/
│       │   ├── ui/theme/               # Material 3 palette and typography
│       │   ├── MainActivity.kt
│       │   └── TraceCraftApplication.kt
│       └── AndroidManifest.xml
├── build.gradle.kts
├── gradle/
│   └── wrapper/gradle-wrapper.properties
├── gradle.properties
└── settings.gradle.kts
```

The calculator estimates harvestable water as roof area × rainfall × 0.8. Estimates are saved locally on the device.
