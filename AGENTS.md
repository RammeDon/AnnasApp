# AGENTS.md

## Purpose

This repository is a private Android app built as a personal gift. Treat the code, photos, and romantic copy as sensitive. Do not publish, upload, summarize private text externally, or replace the personal tone unless the user explicitly asks.

## Start Here

- Read this file first for durable repo rules.
- Read `docs/agentic/PROJECT_INDEX.md` before broad codebase work.
- Read `docs/agentic/ARCHITECTURE.md` before changing app flow, chapters, theme, motion, or visual behavior.
- Read `docs/agentic/DEVELOPMENT.md` before running builds, tests, asset changes, or Android tooling.
- Read `docs/agentic/AGENT_SETUP.md` when changing agent instructions or adding support for another coding agent.
- Read `code_review.md` before review work.
- For complex features, significant refactors, or multi-hour tasks, create and maintain an ExecPlan using `.agent/PLANS.md`.

## Project Snapshot

- App type: single-module native Android app.
- Language: Kotlin.
- UI: Jetpack Compose, Material 3, Compose Pager.
- Build: Gradle wrapper with Kotlin DSL.
- Module: `:app`.
- Namespace: `com.example.annasapp`.
- Min SDK: 26.
- Main entry point: `app/src/main/java/com/example/annasapp/MainActivity.kt`.

## Commands

Run from the repository root in PowerShell:

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat test
.\gradlew.bat connectedDebugAndroidTest
```

Use `connectedDebugAndroidTest` only when an emulator or Android device is available. If a command fails because dependencies need network access, report that clearly and ask before changing dependency versions.

## Working Rules

- Preserve the app's intimate, hand-made feel. This is not a generic portfolio app.
- Keep personal copy intentional. Do not sanitize, rewrite, or "professionalize" jokes and love-letter text without being asked.
- Keep `AGENTS.md` concise. Put deeper maps, workflows, and review checklists under `docs/agentic/`.
- Prefer small, focused Compose functions and existing local components over new abstractions.
- Use the existing palette, typography, spacing, shapes, and `softShadow` utilities for UI changes.
- Do not add production dependencies unless the user asks or the benefit is clear and documented.
- Keep assets in Android-safe resource names: lowercase letters, numbers, and underscores.
- Do not edit generated/build output: `.gradle/`, `.kotlin/`, `app/build/`, `.idea/workspace.xml`, or `.claude/worktrees/`.
- Treat `.claude/worktrees/` as a separate scratch/worktree area, not the source of truth for this repo.
- Use `rg`/`rg --files` for search when available.
- Use the Gradle wrapper rather than a system Gradle install.

## Test Expectations

- Run `.\gradlew.bat test` for logic or unit-test changes.
- Run `.\gradlew.bat assembleDebug` for Kotlin, Compose, resource, Gradle, or manifest changes.
- Run `.\gradlew.bat connectedDebugAndroidTest` for instrumentation changes when a device/emulator is available.
- For visual Compose changes, build successfully and, when possible, inspect on an emulator/device before claiming visual completion.

## Long Running Work

Use an ExecPlan for complex features, significant refactors, architecture changes, or work that spans multiple sessions. Store plan files in `docs/agentic/plans/` or, when continuing the existing superpowers flow, in `docs/superpowers/plans/`. Keep the plan current as work proceeds.

## Git Safety

- Do not revert user changes.
- Do not run destructive Git commands unless the user explicitly requests them.
- Stage files intentionally; avoid `git add .`.
- Existing dirty files under `.claude/` and `.idea/` may be unrelated. Inspect before touching.
