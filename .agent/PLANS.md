# ExecPlan Standard

This file defines how agentic workers should plan and execute complex work in this repository. Use an ExecPlan for complex features, significant refactors, architecture changes, risky UI rewrites, dependency migrations, or work that may span multiple sessions.

## How To Use

When authoring an ExecPlan, read this entire file first. The plan must be self-contained enough that a capable engineer or coding agent can resume from the plan alone, with only the current working tree available.

When executing an ExecPlan, keep the plan current. Update progress, discoveries, decisions, validation evidence, and remaining work whenever the implementation changes direction or reaches a checkpoint. Continue through the next concrete milestone unless the user asks you to stop.

## Location

Prefer `docs/agentic/plans/YYYY-MM-DD-short-task-name.md` for new ExecPlans. If the task is continuing an existing superpowers plan, keep using the matching file under `docs/superpowers/plans/`.

## Requirements

Every ExecPlan must:

- Explain the user-visible purpose of the work.
- Define all project-specific terms it relies on.
- Name exact repository-relative files and functions.
- Describe the plan in independently verifiable milestones.
- Include exact commands, working directories, and expected results.
- Include validation for build, tests, and observable app behavior.
- Be safe to resume after context loss.
- Record decisions and surprises as they happen.
- Avoid external links as required context. Summarize required outside knowledge directly in the plan.

## Required Sections

Use these sections for every ExecPlan:

```md
# <Short task name>

This ExecPlan follows `.agent/PLANS.md`. Keep `Progress`, `Surprises and Discoveries`, `Decision Log`, and `Outcomes and Retrospective` current while work proceeds.

## Purpose

Describe what the user gains after this work and how they can observe it.

## Progress

- [ ] (YYYY-MM-DD HH:MM local) First concrete checkpoint.

## Surprises and Discoveries

- Observation: ...
  Evidence: ...

## Decision Log

- Decision: ...
  Rationale: ...
  Date/Author: ...

## Outcomes and Retrospective

Summarize results, gaps, and follow-up ideas after milestones or completion.

## Context and Orientation

Explain relevant current behavior. Name files, modules, functions, resources, tests, and docs.

## Plan of Work

Describe the sequence of edits in prose. Keep it concrete and minimal.

## Concrete Steps

List exact commands and file edits. Include expected output or observations.

## Validation and Acceptance

State build/test commands and what successful behavior looks like.

## Idempotence and Recovery

Explain what is safe to rerun and how to recover from partial work.

## Artifacts and Notes

Capture concise terminal output, screenshots, diffs, or important excerpts that prove progress.

## Interfaces and Dependencies

Name APIs, resources, Compose components, Gradle dependencies, or external tools the work depends on.
```

## Repo-Specific Plan Guidance

- For UI changes, include the affected chapter/component and the expected visual behavior in Cornflower and Goth modes.
- For resource changes, include the source asset path and Android resource name.
- For copy changes, include the intended tone and whether both modes need matching text.
- For tests, prefer small JVM tests for pure logic. Use instrumented tests only for behavior that needs Android runtime or device APIs.
- For verification, at minimum run `.\gradlew.bat assembleDebug` after Kotlin, Compose, Gradle, manifest, or resource changes.
