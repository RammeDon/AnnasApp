# Code Review Checklist

Use this checklist for reviews of Anna's App. Findings should focus on bugs, regressions, privacy risks, broken builds, missing tests, and visual behavior that can be verified.

## Privacy And Product Intent

- Private photos and personal copy are not exposed outside the app.
- Personal text has not been rewritten into generic or public-facing language without user request.
- Cornflower and Goth copy remain intentional and aligned with the app's tone.

## Android And Compose

- Compose state is remembered at the right scope and uses `rememberSaveable` when it should survive configuration changes.
- Long-running effects are inside `LaunchedEffect` with stable keys and do not leak loops after leaving composition.
- UI changes work in both Cornflower and Goth modes.
- Text remains readable over photos and backgrounds.
- Touch targets are reasonable for controls such as mode toggle and Rada/FAB actions.
- New resources use valid Android names and are referenced through `R.drawable`.

## Architecture

- `MainActivity.kt` does not accumulate unrelated business logic when a focused chapter/component file would be clearer.
- Shared styling uses `AppPalette`, `Typography`, `Spacing`, `AppShapes`, and `softShadow`.
- New components are small and reusable only when reuse is real.
- Chapter count, page indicator, and pager routing stay in sync.

## Testing And Verification

- Logic changes include or update JVM tests when practical.
- Kotlin, Compose, Gradle, manifest, and resource changes pass `.\gradlew.bat assembleDebug`.
- Unit-testable logic is not hidden inside composables when the behavior is important.
- Instrumented tests are used only where Android runtime/device behavior matters.

## Build And Dependency Risk

- Dependencies are added only with clear justification.
- `gradle/libs.versions.toml` and Gradle build files stay consistent.
- Generated files and IDE-local state are not committed as part of feature work.
- Existing unrelated dirty files are not reverted or mixed into the change.
