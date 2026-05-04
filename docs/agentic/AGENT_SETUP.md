# Agent Setup Rationale

Research date: 2026-05-04.

This repo uses a layered documentation setup so agents start with concise durable rules and load deeper context only when the task needs it.

## Research Summary

Current Codex guidance emphasizes:

- `AGENTS.md` is the durable project instruction file Codex reads before work.
- Keep `AGENTS.md` small and focused on recurring repo rules, commands, conventions, and review expectations.
- Put deeper guidance in focused docs or nested instruction files when context would otherwise get too large.
- Use `PLANS.md`/ExecPlans for complex, long-running work where the plan must be self-contained and resumable.
- Use review guidance referenced from `AGENTS.md` so code-review behavior is consistent.
- Use skills, MCP, and subagents only when they unlock repeatable workflows or external context; do not wire in tools for their own sake.

## Files Created

- `AGENTS.md`: primary cross-agent instruction file and Codex entry point.
- `.agent/PLANS.md`: ExecPlan standard for complex features, refactors, and multi-session work.
- `CLAUDE.md`: Claude Code bridge that points back to `AGENTS.md`.
- `GEMINI.md`: Gemini bridge that points back to `AGENTS.md`.
- `.github/copilot-instructions.md`: GitHub Copilot custom instructions.
- `README.md`: human and agent quick orientation.
- `docs/agentic/PROJECT_INDEX.md`: indexed map of source files, resources, tests, docs, and reading routes.
- `docs/agentic/ARCHITECTURE.md`: app architecture, state, chapter order, design system, and privacy notes.
- `docs/agentic/DEVELOPMENT.md`: commands, build/test workflow, dependency policy, asset workflow, and completion criteria.
- `code_review.md`: consistent review checklist referenced from `AGENTS.md`.

## Why Not Put Everything In AGENTS.md

Codex instruction discovery has a size budget, and large instruction files make every task more expensive. This repo keeps the high-frequency rules in `AGENTS.md` and routes agents to deeper docs by task type.

## Maintenance Rules

- Update `AGENTS.md` only for rules every agent should see every time.
- Update `PROJECT_INDEX.md` when files, modules, resources, or tests move.
- Update `ARCHITECTURE.md` when chapter order, state ownership, theme behavior, or major component boundaries change.
- Update `DEVELOPMENT.md` when commands, dependency policy, Android setup, or verification expectations change.
- Update `.agent/PLANS.md` only when changing the planning standard itself.
- Keep bridge files (`CLAUDE.md`, `GEMINI.md`, Copilot instructions) short and pointed at `AGENTS.md`.

## Source Links

- [OpenAI Codex AGENTS.md guidance](https://developers.openai.com/codex/guides/agents-md)
- [OpenAI Codex customization](https://developers.openai.com/codex/concepts/customization)
- [OpenAI Codex best practices](https://developers.openai.com/codex/learn/best-practices)
- [OpenAI Codex prompting guide](https://developers.openai.com/cookbook/examples/gpt-5/codex_prompting_guide)
- [OpenAI cookbook: Using PLANS.md for multi-hour problem solving](https://developers.openai.com/cookbook/articles/codex_exec_plans)
- [AGENTS.md open format](https://agents.md/)
