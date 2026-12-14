# TemplateApp KMP

The Kotlin Multiplatform version of TemplateApp: a list of GitHub repositories and a detail screen. Everything below the UI is shared; the UI is native on each platform.

- **Android** is complete, with Jetpack Compose.
- **iOS** is wired but has no screens yet. The shared code compiles for iOS, and `iosApp/` holds a minimal SwiftUI app. 

## Stack
- Shared: Kotlin, coroutines, kotlinx.serialization, Ktor, Room 3, AndroidX ViewModel, Koin, Kermit
- Android: Jetpack Compose with Material3, Navigation 3, Coil
- Tests: kotlin.test, kotlinx-coroutines-test, Turbine, Ktor MockEngine, hand-written fakes

## Commands

| Task                                                 | Command                                        |
|------------------------------------------------------|------------------------------------------------|
| Build the debug app                                  | `./gradlew assembleDebug`                      |
| Install on a connected device                        | `./gradlew :androidApp:installDebug`           |
| Unit tests, all modules                              | `./gradlew testAndroidHostTest`                |
| Compose UI tests (device or emulator)                | `./gradlew connectedDebugAndroidTest`          |
| Check that the shared code compiles for iOS (any OS) | `./gradlew compileKotlinIosArm64`              |
| Same, including the shared tests                     | `./gradlew compileTestKotlinIosSimulatorArm64` |
| Run the shared tests on an iOS simulator (Mac only)  | `./gradlew iosSimulatorArm64Test`              |

## Module layout

```
androidApp                  Application, MainActivity, back stack and NavDisplay        Android
iosApp                      Xcode project description and SwiftUI entry point           iOS
shared                      initKoin, and the framework the iOS app links               KMP
build-logic                 Convention plugins shared by every module

core/common                 AppConfig, coroutine dispatchers, logging                   KMP
core/network                Ktor client, one engine per platform                        KMP
core/database               Room database, entities, DAOs                               KMP
core/testing                runMainTest and the unit-test toolkit                       KMP
core/designsystem           Theme, shared composables                                   Android

feature/<name>/api          Navigation route key                                        Android
feature/<name>/logic        Data, domain, ViewModel and UI state                        KMP
feature/<name>/ui           Compose screen, strings, navigation entry                   Android
```

Rules:
- Core modules never depend on features.
- `logic` never depends on `ui`, on `api`, or on anything from Compose.
- A feature never depends on another feature's `logic` or `ui`. Features meet only in `:androidApp`.
- In shared modules, everything is `internal` unless a screen needs it. Public classes become part of the iOS framework.

## Adding a feature
1. Create `feature/<name>/logic` with `libs.plugins.templateapp.feature.logic`, `feature/<name>/api`
   with `…feature.api`, and `feature/<name>/ui` with `…feature.ui`. Set a `namespace` in each.
2. Add all three to `settings.gradle.kts`.
3. In `logic`, write the data, domain and ViewModel code, and a public Koin `module`.
4. In `shared`, add the module to `exportedModules` in `build.gradle.kts`, the Koin module to
   `sharedModules` in `InitKoin.kt`, a function to `ScreenViewModels` in `IosApi.kt`, and the
   ViewModel to `SharedModulesTest`.
5. In `androidApp`, depend on `api` and `ui`, and call the entry function in `TemplateAppNavigation.kt`.
