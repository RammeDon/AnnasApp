# Design Specification: Anna's App - The Living Storybook

**Date:** 2026-05-02
**Topic:** Personalized Tribute App for Anna
**Status:** Approved

## 1. Vision & Goals
The goal is to create a simple, beautiful, and highly personalized Android application for Anna. It should make her feel appreciated by showcasing her favorite things, her traits, and a playful inside joke about her being "goth."

### Success Criteria
- The app feels modern, "alive," and polished.
- The "Goth Mode" toggle is a surprising and funny interactive element.
- Rada (the Beagle) is present as a constant, cute companion.
- The visual style is dominated by Cornflower Blue.

## 2. Visual Design

### 2.1 Themes
The app will support two distinct visual modes:

#### **Cornflower Mode (Default)**
- **Primary Color:** Cornflower Blue (`#6495ED`)
- **Background:** White or very light blue gradient.
- **Typography:** Soft, elegant sans-serif (e.g., Inter or Roboto).
- **Vibe:** Warm, bright, and loving.

#### **Goth Mode (The Tease)**
- **Primary Color:** Blood Red (`#880808`)
- **Background:** Deep Black (`#0a0a0a`).
- **Typography:** Serif or "Spooky" fonts (e.g., Georgia or custom display font).
- **Vibe:** Playfully dark, mysterious, and humorous.
- **Content Change:** Compliments are rephrased with a "dark" twist (e.g., "Contagious laugh" becomes "A cackle that wakes the dead").

### 2.2 Key Assets
- **Cornflower:** A stylized vector illustration of a Cornflower.
- **Rada:** A stylized vector illustration of a Beagle (Rada).
- **Ukrainian Flag:** Subtle blue and yellow accents in the "Strong Independent Woman" section.

## 3. Features & Interactions

### 3.1 The Tribute Scroll
A single, continuous scrolling screen divided into meaningful sections:
1.  **Hero Section:** A large Cornflower illustration with "For Anna" in elegant script.
2.  **The Pretty Eyes:** A poetic tribute to her eyes.
3.  **The Smile & Laugh:** Focus on her "to die for" smile and contagious laugh.
4.  **The Look:** Description of her "drunkening" look.
5.  **The Strong Woman:** Honoring her character and Ukrainian roots (using blue/yellow highlights).

### 3.2 Rada the Beagle
- **Walking Animation:** A small animated Rada walks horizontally at the bottom of the screen. Her walking speed/frame matches the user's scroll speed.
- **The "Woof" Button:** A floating action button (FAB) with a paw icon. Tapping it triggers a "Woof!" speech bubble from Rada with a sweet text (e.g., "I love you too!").

### 3.3 The Goth Toggle
- A small "Mysterious Mirror" or "Bat" icon in the Top Bar.
- Tapping it triggers a screen-wide transition effect (e.g., a shadow sweep) to switch between Cornflower and Goth modes.

## 4. Technical Architecture

### 4.1 Framework
- **Language:** Kotlin
- **UI Framework:** Jetpack Compose (using Material 3)
- **State Management:** `remember` and `mutableStateOf` for local UI states (Theme, Rada's animation frame).

### 4.2 Components
- `MainScreen`: The root composable managing the scroll state and theme.
- `TributeSection`: A reusable component for each section of the scroll.
- `RadaCompanion`: A component for the walking animation at the bottom.
- `WoofButton`: The floating action button.

### 4.3 Assets
- XML Vector Drawables for all illustrations to ensure sharpness on all screen sizes.

## 5. Implementation Plan (Summary)
1.  Setup custom Material3 Themes (Cornflower & Goth).
2.  Implement the Scrollable Tribute Content.
3.  Create the Rada walking animation logic.
4.  Implement the Goth Mode toggle and theme switching logic.
5.  Add the "Woof" interaction.
6.  Final polish (animations, spacing, font selection).
