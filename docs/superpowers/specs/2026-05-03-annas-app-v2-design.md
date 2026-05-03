# Design Specification: Anna's App v2 — The Storybook

**Date:** 2026-05-03
**Topic:** Full redesign of AnnasApp into a chapter-based pager experience
**Status:** Approved

---

## 1. Vision & Goals

Transform the existing single-scroll tribute app into a full-screen horizontal chapter pager — a private storybook written entirely for Anna. Each swipe reveals a new chapter dedicated to her. Both Cornflower (sweet/romantic) and Goth (dark/humorous) modes receive equal design attention.

### Success Criteria
- Every chapter feels fully designed, not like a text dump
- Anna's photos are the visual centerpiece
- The Goth mode is a complete dark reimagining, not just a color swap
- The quiz and love letter create a memorable emotional arc
- The live counter makes the app feel alive every time she opens it
- Rada feels like a real companion, not a walking emoji

---

## 2. Architecture

### Navigation
`HorizontalPager` (Compose Pager — already in the BOM) replaces the vertical scroll. 8 full-screen chapters. Swipe left/right to navigate. Page indicator dots at the bottom of every chapter.

### State
- `currentPage: Int` — pager position
- `isGothMode: Boolean` (rememberSaveable — persists across restarts)
- `quizAnswers: Map<Int, Boolean>` — tracks correct answers per question
- `quizComplete: Boolean` — unlocks love letter chapter indicator
- `counterTick: Long` — updated every second via LaunchedEffect

### Goth Toggle Transition
When toggled, a `AnimatedVisibility` dark/light sweep overlay animates across the full screen (300ms) before the theme flips. Uses `scaleX` + `alpha` animation on a full-screen Box.

---

## 3. Assets

### Photos (from `photos/` folder → `app/src/main/res/drawable/`)
| File | Resource name | Usage |
|------|--------------|-------|
| `Anna slay.jpg` | `anna_slay` | Chapter 1 — full-screen |
| `Anna look.jpg` | `anna_look` | Chapter 2 — full-screen |
| `Anna Laugh.jpg` | `anna_laugh` | Chapter 3 — full-screen |
| `Anna Knit.jpg` | `anna_knit` | Chapter 4 — full-screen |
| `rada 1.jpg` | `rada_1` | Rada flipbook frame 1 |
| `rada 2.jpg` | `rada_2` | Rada flipbook frame 2 |

### Fonts (Google Fonts via `androidx.compose.ui:ui-text-google-fonts`)
- **Playfair Display** — display/headline text (romantic serif)
- **Cormorant Garamond** — body text in love letter (handwritten feel)
- System default sans-serif — UI chrome (labels, buttons)

---

## 4. Visual Design System

### Cornflower Mode
| Token | Value |
|-------|-------|
| Background | `#FAFAF7` (warm off-white) |
| Primary | `#6495ED` (Cornflower Blue) |
| Surface | `#FFFFFF` |
| On-photo overlay | `rgba(0,0,0,0.35)` gradient from bottom |
| Accent | `#F7C5C5` (blush pink) |
| Text on dark | `#FFFFFF` |
| Text on light | `#1A1A2E` |

### Goth Mode
| Token | Value |
|-------|-------|
| Background | `#0A0A0A` |
| Primary | `#880808` (blood red) |
| Surface | `#141414` |
| On-photo overlay | `rgba(0,0,0,0.55)` + red vignette |
| Accent | `#C0C0C0` (silver) |
| Text on dark | `#E8E8E8` |
| Text on light | `#E8E8E8` |

---

## 5. Chapters — Detailed Design

### Chapter 0 — Hero

**Cornflower:**
- Full-screen gradient background (light blue → warm white)
- Animated cornflower SVG (gentle pulse/scale animation on loop)
- Title: `"For Anna"` in Playfair Display, displayLarge
- Subtitle: `"Mrs. Knowledge"` in italic, headlineSmall
- Counter block (see §6)
- Rada walking at the bottom (photo flipbook)

**Goth:**
- Full-screen black background
- Title: `"Annasferatu"` in Playfair Display, blood red
- Subtitle: `"Mrs. Knowledge of Darkness"` in silver italic
- Counter block (dark version, see §6)
- Rada at bottom with small bat overlay `🦇`

---

### Chapter 1 — Anna Slay

**Cornflower:**
- `anna_slay.jpg` fills the entire screen (`ContentScale.Crop`)
- Bottom gradient overlay (transparent → black/40%)
- Quote overlay (bottom): `"Mrs. Knowledge"` (large, Playfair)
- Body: `"The way you carry yourself — effortlessly, unapologetically you. There's nobody like you."`
- Small cornflower icon top-right

**Goth:**
- Same photo, higher contrast (use `ColorFilter` to slightly desaturate + darken)
- Overlay: blood red vignette on edges
- Quote: `"The Scholar of Shadows"`
- Body: `"You walk into a room and the whole vibe shifts. Dark academia could never."`

---

### Chapter 2 — The Look (Death Stare)

**Cornflower:**
- `anna_look.jpg` fills entire screen
- Minimal text — the photo does the work
- Single centered line: `"I love the way you look at me."` (Playfair Display, large, white)
- Subtle gradient overlay only — no distractions

**Goth:**
- Same photo, red-tinted vignette
- Chapter title: `"The Death Gaze"`
- Single line: `"I love the way you look at me."` (same — this line works in both modes)
- Faint blood-red glow behind the text

---

### Chapter 3 — That Laugh

**Cornflower:**
- `anna_laugh.jpg` fills screen
- Bottom overlay text:
  - Title: `"That Laugh"`
  - Body: `"Your smile is to die for. But your laugh? Your laugh is the best sound in the world."`

**Goth:**
- Same photo, dark treatment
- Title: `"A Laugh That Wakes The Dead"`
- Body: `"Your laugh echoes. It haunts me. In the best way possible."`

---

### Chapter 4 — Mrs. Knowledge, Now Knitting

**Cornflower:**
- `anna_knit.jpg` fills screen
- Title: `"Mrs. Knowledge"`
- Body: `"Strong. Independent. Ukrainian. And now — apparently — a knitter. There's nothing you can't do."`
- Small Ukrainian flag emoji accent 🇺🇦

**Goth:**
- Dark treatment
- Title: `"The Shadow Artisan"`
- Body: `"She studies. She creates. She knits in the dark. Terrifying. Impressive. Perfect."`

---

### Chapter 5 — Our Story

**Cornflower:**
- No photo — rich text chapter with cornflower blue accents
- Background: warm off-white with subtle cornflower petal watermark (SVG, low opacity)
- Title: `"Our Story"`
- Content (styled as short paragraphs with icon accents):
  - 🏠 `"It started with a neighbour. Julia. Or Olivia. We still don't know."`
  - 🎵 `"Our first date had Sabrina Carpenter energy and you know it."`
  - 🫑 `"You once described your ideal meal and red bell pepper was in there. I remember everything."`
  - 🧛 `"You have opinions about Twilight. Strong ones. I love that about you."`
  - 💬 `"C'mon." — Us, constantly, since Day 1."`
  - ❤️ `"Your favorite place is in my arms. Mine is anywhere you are."`

**Goth:**
- Black background, silver text, blood red icon accents
- Title: `"The Dark Origin Story"`
- Same bullet points rewritten with dark humor:
  - 🏠 `"It began with a chaotic neighbour of disputed name. Classic villain origin story."`
  - 🎵 `"Sabrina Carpenter played. You pretended you weren't vibing. You were vibing."`
  - 🫑 `"You love red bell pepper. I love that you're unashamed about it."`
  - 🧛 `"Your Twilight takes are controversial and I'm here for all of them."`
  - 💬 `"C'mon." — Our first language."`
  - ❤️ `"You say your favorite place is in my arms. I say that's the best curse I've ever had."`

---

### Chapter 6 — The Quiz

**Cornflower:**
- Soft background, playful design
- Title: `"How Well Do You Know Us?"`
- Subtitle: `"(Hint: very well. You're Mrs. Knowledge.)"`
- Q1: `"Finish the sentence: Don't be so shy, ____"`
  - A) `"Come on over"` B) `"Take off your clothes"` C) `"It's just a phase"` D) `"We're running late"`
  - Correct: B
- Q2: `"Who did I look like on our first date?"`
  - A) `"A lost tourist"` B) `"Zelensky"` C) `"A philosophy professor"` D) `"Edward Cullen"`
  - Correct: B
- Wrong answer snackbar: `"That's not it, Mrs. Knowledge 🙄 Try again."`
- Both correct → animated confetti burst + message: `"You know us. Swipe for your letter. →"`

**Goth:**
- Dark background
- Title: `"The Dark Inquisition"`
- Subtitle: `"Answer correctly or face consequences. (There are no consequences. But still.)"`
- Same questions, same answers, dark styling
- Wrong answer: `"Incorrect. Shameful. Try again. 🦇"`
- Both correct → dark sparkle effect + `"You pass. The letter awaits. →"`

---

### Chapter 7 — Love Letter

**Cornflower — Letter content:**

> *For Anna,*
>
> *I don't have a reason for this app. That's the point.*
>
> *You were introduced to me by a neighbour who couldn't decide on a name — Julia, Olivia, whoever she is — and somehow that chaos brought me the least chaotic person I know. You.*
>
> *I notice things. I notice the way you look at me — that look, the one on the previous page — and I don't think you know what it does. I notice your laugh, how it's completely uncontrollable and absolutely contagious, and how it makes everything better. I notice that you love red bell pepper, and that you have strong Twilight opinions, and that Sabrina Carpenter exists in a special part of your world.*
>
> *You're learning to knit now. Mrs. Knowledge, adding another skill like it's nothing. A strong, independent, remarkable Ukrainian woman who somehow decided I was worth her time.*
>
> *I'm not going to pretend I have the words for what this is. I'll just say: your favorite place is in my arms, and I hope it stays that way for a long time.*
>
> *C'mon.*
>
> *— Me (and Rada 🐾)*

**Goth — Dark Letter content:**

> *For Annasferatu,*
>
> *I made you an app. Don't read into it. (Read into it.)*
>
> *A neighbour with a dual identity brought us together. Chaotic beginning. Cinematic, honestly. Very Twilight of us.*
>
> *I've been cataloguing evidence of your perfection like a villain building a case. That look you give me. The laugh that genuinely haunts me. The fact that you're out here learning to knit like some kind of gothic domestic goddess. The red bell pepper thing. All of it.*
>
> *You're Mrs. Knowledge. A Ukrainian shadow scholar with an iron character and a Sabrina Carpenter playlist. You walked into my life and made it significantly better and slightly more dangerous.*
>
> *Your favorite place is in my arms. Mine is wherever you decide to haunt next.*
>
> *C'mon.*
>
> *— Me (and Rada 🦇)*

---

## 6. Live Counter (Chapter 0)

Start date: `2026-03-10T00:00:00` (March 10, 2026 — first date)
Updates every second via `LaunchedEffect`.

**Cornflower display:**
```
54 days
13 hours · 27 minutes · 08 seconds
and I'd do it all again.
```

**Goth display:**
```
54 days
13 hours · 27 minutes · 08 seconds
since you cursed me. still not complaining.
```

---

## 7. Rada Companion

Displayed in a bottom bar on every chapter. Two photos (`rada_1`, `rada_2`) alternate every 400ms to simulate walking. Tapping Rada triggers the themed "Woof" snackbar message.

**Cornflower Woof messages (random from list):**
- `"Woof! (I think you're pretty too!) 🐾"`
- `"Woof! (C'mon let's go for a walk!) 🐾"`
- `"Woof! (You smell nice.) 🐾"`

**Goth Woof messages (random from list):**
- `"Woof! (You're my favorite dark soul.) 🦇"`
- `"Woof! (C'mon, feed me.) 🦇"`
- `"Woof! (I too stare into the void.) 🦇"`

---

## 8. File Structure

```
app/src/main/
├── java/com/example/annasapp/
│   ├── MainActivity.kt                  (entry point, pager setup)
│   └── ui/
│       ├── theme/
│       │   ├── Color.kt                 (expanded palette)
│       │   ├── Theme.kt                 (both modes, Google Fonts)
│       │   └── Type.kt                  (Playfair Display + Cormorant)
│       ├── chapters/
│       │   ├── HeroChapter.kt
│       │   ├── PhotoChapter.kt          (reusable for ch 1–4)
│       │   ├── OurStoryChapter.kt
│       │   ├── QuizChapter.kt
│       │   └── LoveLetterChapter.kt
│       └── components/
│           ├── RadaCompanion.kt         (photo flipbook)
│           ├── PageIndicator.kt
│           └── GothToggleTransition.kt
└── res/
    └── drawable/
        ├── anna_slay.jpg
        ├── anna_look.jpg
        ├── anna_laugh.jpg
        ├── anna_knit.jpg
        ├── rada_1.jpg
        ├── rada_2.jpg
        └── ic_cornflower.xml            (existing)
```

---

## 9. Dependencies to Add

```kotlin
// build.gradle.kts (app)
implementation("androidx.compose.foundation:foundation")           // HorizontalPager (already in BOM)
implementation("androidx.compose.ui:ui-text-google-fonts")        // Google Fonts
// Note: no accompanist needed — enableEdgeToEdge() already handles status bar
```

## 9b. Implementation Notes

**Confetti burst (Quiz chapter):** Implemented as a Canvas-based particle system inside Compose. A list of `ConfettiParticle(x, y, color, rotation, velocity)` objects is updated each frame via `LaunchedEffect` + `invalidate`. No external library. Particles spawn from the top of the screen and fall with gravity + rotation. Runs for ~2 seconds then stops.

**Goth photo treatment:** Wrap photo `Image` in a `Box`. Apply `ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0.6f) })` on the image, then layer a `Box` with `background(Brush.radialGradient(colors = [Color(0x44880808), Color.Transparent]))` for the red vignette. Net effect: slightly desaturated photo with a blood-red glow around edges.

**Goth toggle transition:** On toggle, a full-screen `Box` with `background(if going dark → Color.Black else Color.White)` animates from `alpha = 0f` to `alpha = 1f` then back to `0f` over 400ms total (200ms fade in, 200ms fade out). The theme state flips at the 200ms midpoint (peak opacity). Uses `animateFloatAsState` with `tween(200)`.

---

## 10. Out of Scope

- Audio/music playback
- Network requests
- Push notifications
- Share functionality
- Photo editing/filters (color filter adjustments only via Compose `ColorFilter`)
