# Anna's App

Anna's App is a private Android tribute app built in Kotlin and Jetpack Compose. It presents an eight-chapter horizontal storybook with photo chapters, a live relationship counter, a quiz, themed copy, a love letter, and a Cornflower/Goth mode toggle.

## Stack

- Kotlin 2.0.0
- Android Gradle Plugin 8.8.0
- Jetpack Compose with Material 3
- Gradle wrapper project with one Android app module, `:app`
- Package namespace: `com.example.annasapp`
- Min SDK 26, target/compile SDK 35

## Common Commands

Run these from the repository root on Windows PowerShell:

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat test
.\gradlew.bat connectedDebugAndroidTest
```

`connectedDebugAndroidTest` requires a running emulator or connected Android device.

## Project Map

- `app/src/main/java/com/example/annasapp/MainActivity.kt` wires the app shell, pager, top bar, theme toggle, snackbars, and chapter routing.
- `app/src/main/java/com/example/annasapp/ui/chapters/` contains the full-screen story chapters.
- `app/src/main/java/com/example/annasapp/ui/components/` contains reusable Compose UI pieces such as the background, cards, page indicator, theme toggle, and Rada companion.
- `app/src/main/java/com/example/annasapp/ui/theme/` contains the app palette, typography, shapes, spacing, and soft shadows.
- `app/src/main/res/drawable/` contains vector art and private photo assets used by the app.
- `app/src/test/java/com/example/annasapp/` contains local JVM tests.
- `docs/agentic/` contains the project index and agentic development guidance.

## Agentic Development

Coding agents should start with `AGENTS.md`, then read the focused docs in `docs/agentic/` that match the task. For larger work, use the ExecPlan standard in `.agent/PLANS.md`.
