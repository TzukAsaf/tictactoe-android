# Tic Tac Toe (Assignment 1)

A two-player Tic Tac Toe game on one phone. `SPEC.md` says what it does. Read it before writing code.

## Stack

- Kotlin, Jetpack Compose, Material 3. One Activity, one screen, one module (`app`).
- Package `com.tzukasaf.tictactoe`. minSdk 33, targetSdk 37.
- Versions live in `gradle/libs.versions.toml` only.

## Layout

- `Game.kt`: the rules, as pure functions. No Android or Compose imports.
- `GameScreen.kt`: the state, the status and the Play again button. `Board.kt`: the grid and the marks.
- `ui/theme/`: colours, type and spacing. `ui/preview/`: the configurations every screen is checked in.

## Commands

- `./gradlew assembleDebug` builds the app.
- `./gradlew testDebugUnitTest` runs the tests.

## Code rules

- The board is the only state. Calculate the turn, the winner and the draw from it; never store them.
- The board is in `rememberSaveable`. Everything below `GameScreen` is stateless: values in, lambdas out.
- No `!!`. Short functions. A comment says why, not what.
- Every rule of the game has a unit test, written before the code.

## Design rules

- The board is the one bold thing on the screen. Everything around it stays quiet.
- The board does not move during a game, also when the Play again button appears.
- X is always `primary`, O is always `tertiary`. The main button also uses `primary`. No other accent colours.
- Colours and text styles come from `MaterialTheme`, gaps from `MaterialTheme.spacing`. `Color(0x...)` appears
  only in `ui/theme/Color.kt`.
- No gradients, shadows, emoji, decorative icons or all-caps labels. Nothing on screen without a job.
- Every string is in `values/strings.xml`, with its Hebrew in `values-iw/strings.xml`.
- Touch targets are at least 48 dp, and every cell has a description for screen readers.
- Check every change in light, dark, Hebrew, 200% font, 320 dp and landscape.

## Motion rules

- Motion shows what changed. Nothing moves on its own or only for decoration.
- UI feedback takes at most about 300 ms. Only a rare moment, like a win, may bounce.
- What people do often moves less than what they do rarely.
- An animation never plays again after a rotation: check it in both directions.
- Main buttons are at least 56 dp high.

## Never

- XML layouts, Fragments, Material 2, dynamic colour, a ViewModel or navigation.
- Libraries, permissions or features that are not in `SPEC.md`.
- Commit `local.properties`, keystores, `google-services.json` or API keys.

## Done means

- It builds, the tests pass, and it was run on an emulator and rotated.
- Mistakes the agent made are in `REVIEW_LOG.md`, each with the rule that prevents it.
