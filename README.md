# ai_training

A sandbox project for exploring **Claude Code** and learning how to use AI in day-to-day software development.

## Purpose (For training )

This repo is a personal training ground to get hands-on with Claude Code — an AI coding agent that runs in the terminal, IDE, and desktop app. The goal is to build intuition for using AI in the everyday development loop: exploring code, writing features, debugging, refactoring, and managing git.

## What is Claude Code?

Unlike a chat window, Claude Code can **act** on your machine (with your permission): read and edit files, run commands, search the codebase, run tests, and use git.

### The core loop for daily dev work

1. **Ask in plain language** — e.g. "fix the failing test in auth.py", "add a dark mode toggle", "why is this function slow?"
2. **Explore & plan** — Claude reads the relevant code first, then proposes changes.
3. **Edit & verify** — applies changes, runs tests/build, reports results honestly.
4. **Review** — every file change and command is visible to you.

## Things to try

| Task | Example prompt |
|------|----------------|
| Understand a codebase | "Explain the architecture of this project" |
| Write code | "Add a function that validates email addresses, with tests" |
| Debug | "This throws a NullReferenceException — find and fix it" |
| Git workflow | "Create a branch, commit these changes, open a PR" |
| Refactor | "Simplify this file without changing behavior" |
| Learn | "What does this regex do?" / "Compare REST vs GraphQL for my case" |

## Handy built-in features

- **Slash commands** like `/init` (document a codebase), `/review` (review a PR), `/security-review`.
- **Skills** — specialized helpers (create Word/Excel/PDF files, deep research, scheduled tasks).
- **Plan mode** — Claude designs an approach and you approve before any code changes.
- **Memory** — Claude can remember your preferences across sessions.
