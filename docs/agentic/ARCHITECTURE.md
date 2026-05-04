# Architecture Notes

## Product Shape

Anna's App is a private, full-screen storybook. The primary interaction is horizontal swiping through eight chapters. A mode toggle switches between Cornflower mode and Goth mode. Both modes are first-class: color, copy, image treatment, and ambient details are expected to feel intentional.

## Runtime Flow

```mermaid
flowchart TD
    A["MainActivity.onCreate"] --> B["setContent: MainScreen"]
    B --> C["AnnasAppTheme"]
    C --> D["AppBackground"]
    D --> E["Scaffold"]
    E --> F["HorizontalPager with 8 chapters"]
    E --> G["Top app bar with ModeTogglePill"]
    E --> H["Bottom page indicator and RadaCompanion"]
    E --> I["Snackbar host"]
    F --> J["Hero, photo, story, quiz, and letter chapters"]
```

## Main State

`MainScreen` owns app-level UI state:

- `isGothMode`: saved mode flag, passed into theme and chapters.
- `transitionActive`: whether the white/black transition overlay is visible.
- `transitionGoingDark`: controls overlay color during a mode switch.
- `pagerState`: current chapter page.
- `snackbarHostState`: themed feedback for Rada and quiz wrong answers.
- `radaScrollState`: scroll state passed to `RadaCompanion`.

Chapter state stays local where possible. For example, `QuizChapter` owns the current question, selected answer, completion flag, and confetti particle list.

## Chapter Order

1. `HeroChapter`: title, subtitle, live counter, mode-specific hero treatment.
2. `PhotoChapter` with `anna_slay`.
3. `PhotoChapter` with `anna_look` and minimal centered text.
4. `PhotoChapter` with `anna_laugh`.
5. `PhotoChapter` with `anna_knit`.
6. `OurStoryChapter`: story beats.
7. `QuizChapter`: two-question quiz and completion animation.
8. `LoveLetterChapter`: final scrollable letter.

When adding or removing a chapter, update `CHAPTER_COUNT`, pager routing, page indicator expectations, and any docs/tests that assume eight chapters.

## Design System

Use `AnnasAppTheme` and `AppPalette` for new UI. Avoid hard-coded colors unless a chapter intentionally needs a photo overlay or local effect. The app uses a custom palette layered on top of Material 3:

- Cornflower mode: soft blue, paper, cream, blush, gold, and deep ink.
- Goth mode: obsidian, velvet, ember, wine, candle, bone, and smoke rose.

Typography uses bundled Fraunces for display/romantic text and Inter for UI/body text. Shapes are deliberately soft and rounded. Shadows use `Modifier.softShadow`, not the default hard Compose shadow.

## Components

- `AppBackground` provides the full app background and should wrap the main scaffold.
- `GlassCard` is for framed content surfaces, not page-level layout.
- `ModeTogglePill` is the canonical mode-switch control.
- `PageIndicator` is tied to pager page count and current page.
- `RadaCompanion` is a decorative companion tied to scroll state and mode.
- `IconBadge` should be used for small circular icon treatments.

## Resources And Assets

Original private photos live in `photos/`; Android-ready copies live in `app/src/main/res/drawable/`. Add new image assets to drawable using lowercase underscore names. Keep original private image files local unless the user says otherwise.

Vector drawables are preferred for small icons that ship in the app. Keep tint behavior in Compose when the same asset should adapt between modes.

## Testing Implications

Most UI behavior is Compose state and resource wiring, so `assembleDebug` is the baseline verification. Pure logic should be extracted before testing. For example, counter calculations are easier to test if a function accepts `firstDate` and `now` rather than reading `LocalDateTime.now()` internally.

## Privacy And Tone

This app's core value is personal specificity. Keep jokes, pet references, relationship references, and mode-specific copy intentional. When unsure, preserve existing text and ask before rewriting the emotional content.
