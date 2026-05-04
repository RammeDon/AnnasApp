# Development Workflow For Agents

## Environment

This is a Windows-friendly Android Gradle project. Prefer PowerShell commands from `C:\dev\AnnasApp`.

Use the checked-in Gradle wrapper:

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat test
.\gradlew.bat connectedDebugAndroidTest
```

For Git commands in this environment, the repo may need a per-command safe-directory flag:

```powershell
git -c safe.directory=C:/dev/AnnasApp status --short
```

## Build And Test Matrix

- Kotlin, Compose, manifest, Gradle, or resource changes: run `.\gradlew.bat assembleDebug`.
- Unit logic changes: run `.\gradlew.bat test`.
- Android runtime or instrumentation changes: run `.\gradlew.bat connectedDebugAndroidTest` with a device/emulator.
- Broad changes before handoff: run both `.\gradlew.bat test` and `.\gradlew.bat assembleDebug`.

If Gradle needs to download dependencies and network is blocked, report the blocker and do not fake verification.

## Dependency Policy

Use existing dependencies unless there is a clear reason to add one. Current dependency families are AndroidX Core, Lifecycle Runtime, Activity Compose, Compose BOM, Compose UI, Compose Material 3, Material Icons Extended, JUnit, AndroidX JUnit, Espresso, and Compose UI test artifacts.

Before adding a dependency:

1. Check whether Compose, Kotlin stdlib, or AndroidX already provides the needed primitive.
2. Explain why the dependency is worth it.
3. Update `gradle/libs.versions.toml` and `app/build.gradle.kts` together.
4. Run `.\gradlew.bat assembleDebug`.

## UI Change Workflow

1. Read `docs/agentic/ARCHITECTURE.md`.
2. Read the exact chapter/component/theme files involved.
3. Preserve both Cornflower and Goth behavior unless the request is mode-specific.
4. Use `AppPalette`, `Typography`, `AppShapes`, `Spacing`, and `softShadow`.
5. Keep text readable over photos. Use gradients or scrims when needed.
6. Run `.\gradlew.bat assembleDebug`.
7. If an emulator/device is available, visually inspect the affected chapter in both modes.

## Asset Workflow

- Source/private originals are in `photos/`.
- Android resources belong in `app/src/main/res/drawable/`.
- Resource names must be lowercase with underscores, for example `anna_laugh.jpg`.
- Do not delete or overwrite original photo files unless the user explicitly asks.
- Update code references through `R.drawable.<name>`.
- Run `.\gradlew.bat assembleDebug` after resource changes.

## Copy Workflow

This app's text is personal. When editing copy:

- Preserve the romantic and playful tone.
- Keep Cornflower and Goth variants aligned in intent.
- Avoid generic app-marketing language.
- Do not remove private references unless requested.
- Keep long letter text scrollable and readable.

## Testing Workflow

Prefer testing pure logic. Existing tests currently cover counter math and quiz answer expectations, but some app constants are private inside composables. If a change needs stronger tests, extract logic into a small pure function or data provider that can be unit tested without Compose runtime.

Useful candidates for extraction:

- Counter math from `HeroChapter.kt`.
- Quiz question data from `QuizChapter.kt`.
- Page metadata from `MainActivity.kt` if chapter routing grows.

## Files To Avoid

Do not edit generated or machine-local files unless the user asks:

- `.gradle/`
- `.kotlin/`
- `app/build/`
- `.idea/workspace.xml`
- `.idea/deploymentTargetSelector.xml`
- `.claude/worktrees/`
- `local.properties`

## Completing Work

Before final handoff:

- Summarize files changed.
- State which Gradle commands passed.
- State any commands not run and why.
- Mention privacy-sensitive files only by path and purpose, not by exposing photo content.
