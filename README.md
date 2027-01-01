# Tic Tac Toe

A Tic Tac Toe game for two players on one phone, in Jetpack Compose. In English and Hebrew, light and dark.

Assignment 1 in Mobile Application Development (681180), Colman College.

**Screen recording:** [a 1.5 minute demo](https://github.com/TzukAsaf/tictactoe-android/releases/download/a1/tic-tac-toe-demo.mp4)

## Run it

1. Open the project in a current version of Android Studio. It needs Android SDK 37.
2. Start an emulator or connect a phone with Android 13 (API 33) or newer.
3. Press Run, or use the command line:

```
./gradlew installDebug
./gradlew testDebugUnitTest
```

## Where things are

- `Game.kt`: the rules of the game, as pure functions with unit tests.
- `GameScreen.kt`: the state, the status and the Play again button.
- `Board.kt`: the grid and the marks.

- `SPEC.md`: what the app does, and how to check it.
- `CLAUDE.md`: the rules the agent worked by.
- `REVIEW_LOG.md`: what the agent got wrong.
- `AI_DECLARATION.md`: what was done with AI.
- `docs/plans/`: the implementation plan.

## Use of AI

The specification, the code, the tests, the icon, and these documents were written with Claude Code,
directed by the authors. A second agent reviewed the code, and the app was checked on an Android 13 emulator.

The Rubik typeface is under the SIL Open Font License, in `docs/licenses/`.
