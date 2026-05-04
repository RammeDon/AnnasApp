# GitHub Copilot Instructions

Use `AGENTS.md` as the primary project guidance. This is a private Kotlin/Android Jetpack Compose app, so preserve the personal tone and avoid changing photos, love-letter text, or themed jokes unless the user asks.

Key paths:

- `app/src/main/java/com/example/annasapp/MainActivity.kt`
- `app/src/main/java/com/example/annasapp/ui/chapters/`
- `app/src/main/java/com/example/annasapp/ui/components/`
- `app/src/main/java/com/example/annasapp/ui/theme/`
- `app/src/test/java/com/example/annasapp/`

Use existing Compose components, palette tokens, typography, shapes, spacing, and motion helpers before adding new patterns. Build with `.\gradlew.bat assembleDebug`; run unit tests with `.\gradlew.bat test`.
