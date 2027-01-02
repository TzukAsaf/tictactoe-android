# AI declaration

**Assignment:** 1, Tic Tac Toe
**Repository:** https://github.com/TzukAsaf/tictactoe-android
**Authors:** צוק אסף, רות בורשטיין

## Tool

Claude Code (Anthropic). A second agent in Claude Code did the code review.

## What the AI did

| Part | Written by |
|---|---|
| `SPEC.md`, `CLAUDE.md`, the plan | Claude Code, from the assignment brief and lectures 1-5 |
| The Kotlin code, the resources and the Hebrew and English text | Claude Code |
| The launcher icon | Claude Code |
| The unit tests | Claude Code, before the code they test |
| `REVIEW_LOG.md`, `README.md`, this file | Claude Code |
| The four fixes after the first version (panel scrolling, faded marks, two document corrections) | Claude Code |
| The screen recording | Recorded by a script that Claude Code ran on an emulator |

The authors chose the assignment, approved the approach and asked for the design changes.

## How it was verified

- `./gradlew testDebugUnitTest` and `./gradlew assembleDebug` pass on a clean clone.
- The app was run on an Android 13 emulator: rotation, a killed process, dark mode, Hebrew and 200% font.
- The mistakes that were found are in `REVIEW_LOG.md`.

## Statement by the authors

Both of us ran the app, read the code and can explain it without the agent.
