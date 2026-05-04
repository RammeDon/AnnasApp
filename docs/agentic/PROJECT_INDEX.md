# Project Index For Agentic Development

Generated from the working tree on 2026-05-04. Update this file when the project structure, build commands, or major architecture changes.

## Source Of Truth

Use the repository root as source of truth. Ignore nested copies under `.claude/worktrees/` unless the user explicitly asks to work in that worktree. Ignore build and IDE generated output such as `.gradle/`, `.kotlin/`, `.idea/workspace.xml`, and `app/build/`.

## Top-Level Files

- `settings.gradle.kts`: declares the root project name `Anna's App` and includes `:app`.
- `build.gradle.kts`: top-level plugin aliases for Android, Kotlin Android, and Kotlin Compose.
- `gradle/libs.versions.toml`: central versions and dependency aliases.
- `app/build.gradle.kts`: Android app module config, SDK levels, Compose enablement, dependencies, and test runner.
- `gradle.properties`: Gradle and Android configuration.
- `local.properties`: local Android SDK path; do not commit secrets or machine-specific changes.
- `photos/`: original private source photos.
- `docs/superpowers/`: existing historical design specs and implementation plans.
- `docs/agentic/`: current agentic index, architecture, development, and workflow guidance.

## Module Map

```text
app/
  src/main/
    AndroidManifest.xml
    java/com/example/annasapp/
      MainActivity.kt
      ui/chapters/
      ui/components/
      ui/motion/
      ui/theme/
    res/drawable/
    res/font/
    res/mipmap-anydpi/
    res/values/
    res/xml/
  src/test/java/com/example/annasapp/
  src/androidTest/java/com/example/annasapp/
```

## Main App Files

- `app/src/main/java/com/example/annasapp/MainActivity.kt`: `ComponentActivity`, `MainScreen`, app theme state, `HorizontalPager`, top app bar, page indicator, Rada bottom companion, snackbar host, theme transition overlay, and chapter routing. `CHAPTER_COUNT` is currently 8.
- `ui/chapters/HeroChapter.kt`: first chapter with live counter from March 10, 2026, animated cornflower treatment, and mode-specific hero text.
- `ui/chapters/PhotoChapter.kt`: reusable full-screen photo chapter with mode-specific copy, image treatment, overlays, and optional centered minimal text.
- `ui/chapters/OurStoryChapter.kt`: text-based story beats with mode-specific copy.
- `ui/chapters/QuizChapter.kt`: two-question quiz, answer state, wrong-answer callback, completion state, and Canvas-based confetti.
- `ui/chapters/LoveLetterChapter.kt`: scrollable final letter with Cornflower and Goth copy.

## Shared UI Components

- `ui/components/AppBackground.kt`: full-screen animated gradient/radial background using `AppPalette`.
- `ui/components/GlassCard.kt`: frosted card surface with shadow, border, sheen, and padding.
- `ui/components/IconBadge.kt`: circular icon surface for vector drawables.
- `ui/components/ModeTogglePill.kt`: circular animated theme toggle using sun/moon vector resources.
- `ui/components/PageIndicator.kt`: pager dot indicator.
- `ui/components/RadaCompanion.kt`: animated Rada companion that moves based on a `ScrollState` and adds a small bat in Goth mode.

## Theme And Motion

- `ui/theme/Color.kt`: named color constants for Cornflower and Goth palettes.
- `ui/theme/AppColors.kt`: `AppColors`, `LocalAppColors`, `AppPalette`, and mode-specific palette objects.
- `ui/theme/Theme.kt`: Material 3 light/dark color schemes and `AnnasAppTheme`.
- `ui/theme/Type.kt`: Fraunces and Inter font families plus Material typography scale.
- `ui/theme/Shape.kt`: rounded shape tokens and Material shape mapping.
- `ui/theme/Spacing.kt`: spacing tokens.
- `ui/theme/Elevation.kt`: soft shadow levels.
- `ui/theme/SoftShadow.kt`: custom `Modifier.softShadow` using Android blur masks.
- `ui/motion/Springs.kt`: shared spring specs.
- `ui/motion/Reveal.kt`: stagger reveal modifier.

## Resources

- `res/drawable/anna_slay.jpg`, `anna_look.jpg`, `anna_laugh.jpg`, `anna_knit.jpg`: private Anna photo chapters.
- `res/drawable/rada_1.jpg`, `rada_2.jpg`: private Rada photos.
- `res/drawable/ic_*.xml`: vector art for cornflower, Rada, paw, bat, moon, sun, sparkle, heart, and Ukraine emblem.
- `res/font/fraunces.ttf`, `fraunces_italic.ttf`, `inter.ttf`: bundled fonts used by `Type.kt`.
- `res/values/strings.xml`: app name.
- `res/values/themes.xml`: Android host theme.
- `res/xml/backup_rules.xml`, `data_extraction_rules.xml`: Android backup/data extraction config.

## Tests

- `app/src/test/java/com/example/annasapp/CounterTest.kt`: local JVM checks for relationship-counter math.
- `app/src/test/java/com/example/annasapp/QuizTest.kt`: local JVM checks for quiz answer expectations.
- `app/src/test/java/com/example/annasapp/ExampleUnitTest.kt`: generated sample arithmetic test.
- `app/src/androidTest/java/com/example/annasapp/ExampleInstrumentedTest.kt`: generated package-name instrumentation test.

## Reading Routes

- App shell or navigation: read `MainActivity.kt`, then affected files under `ui/chapters/`.
- Theme/color changes: read `Theme.kt`, `AppColors.kt`, `Color.kt`, `Type.kt`, `Shape.kt`, and `Spacing.kt`.
- Visual components: read the component file plus `AppPalette` and `softShadow`.
- Chapter content changes: read the target chapter and `MainActivity.kt` page routing.
- Asset changes: read `app/build.gradle.kts`, inspect `res/drawable/`, and keep resource names Android-safe.
- Test changes: read existing tests and prefer testing extracted pure logic rather than duplicating private constants.

## Known Caveats

- Some source files contain emoji and personal copy. Preserve UTF-8 and avoid broad encoding rewrites.
- `QuizQuestion` and the question list are private inside `QuizChapter.kt`; tests currently duplicate expected quiz data.
- `computeCounter()` depends on the current clock, so direct deterministic testing would require extracting a pure function that accepts `now`.
- Git may report dubious ownership in this environment. Use per-command `git -c safe.directory=C:/dev/AnnasApp ...` rather than changing global config unless the user asks.
