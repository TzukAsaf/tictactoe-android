# Tic Tac Toe: implementation plan

**Goal:** the game described in [SPEC.md](../../SPEC.md), small enough to explain line by line.

**Architecture:** one Activity and one screen. The screen owns one piece of state, the board, in
`rememberSaveable`. Whose turn it is and who won are calculated from the board by pure functions.
The components below the screen are stateless: values in, lambdas out.

**Stack:** Kotlin, Jetpack Compose, Material 3, JUnit. minSdk 33, as in the course project.

## Rules for every task

- Compose and Material 3 only. No XML layouts, ViewModel, navigation or extra libraries.
- Colours and text styles from `MaterialTheme`. No dynamic colour.
- Every string is in `values/strings.xml` and in Hebrew in `values-iw/strings.xml`.
- One commit per step that works. Real agent mistakes go into `REVIEW_LOG.md` when they happen.

## Files

Kotlin files are in the package `com.tzukasaf.tictactoe`.

| File | Responsibility |
|---|---|
| `Game.kt` | The rules. No Compose imports |
| `GameScreen.kt` | The screen, its state, the status and the Play again button |
| `Board.kt` | The grid, the cells and the marks |
| `ui/preview/` | The configurations every screen is checked in |
| `MainActivity.kt` | Opens the screen inside the theme |
| `ui/theme/` | Light and dark colours, typography |
| `GameTest.kt` (unit tests) | Tests for the rules |

## Task 1: a project that builds

- [x] Create an Empty Activity (Compose) project in this repo, keeping `SPEC.md`.
- [x] Write `CLAUDE.md` from the rules above, with the build and test commands.
- [x] Check: `./gradlew assembleDebug` passes and the empty app opens on the emulator.

## Task 2: the rules of the game (SPEC 2-6)

The board is a `String` of 9 characters: `X`, `O`, or a space for an empty cell.
A `String` cannot be changed in place, and it can be saved when the phone rotates.

- `currentPlayer(board: String): Char` returns X when both players have the same number of marks.
- `winner(board: String): Char?` is the mark on the winning line.
- `winningLine(board: String): List<Int>?` returns the three winning cells, so the board can show them.
- `isDraw(board: String): Boolean` is true for a full board with no winner.
- `play(board: String, index: Int): String` returns the new board, or the same one for an illegal move.

- [x] Write these tests first and see them fail:
  - X starts, and O is next
  - each of the 8 lines wins, for X and for O
  - a win on the ninth move is not a draw
  - a full board with no line is a draw
  - a taken cell changes nothing
  - a move after a win changes nothing
- [x] Write the four functions until `./gradlew testDebugUnitTest` passes.
- [x] Break one winning line on purpose and check that a test fails. Restore it.

## Task 3: the screen (SPEC 1-7)

- `GameScreen()` owns the board and passes it down.
- `GameContent(board: String, onCellClick: (Int) -> Unit, onPlayAgain: () -> Unit)` is stateless.
- `Board` and `Cell` draw the grid. `Cell` has a screen reader description with its row, column and mark.

- [x] Add the strings in English and Hebrew.
- [x] Build `Cell`, `Board` and `GameContent`, with previews: light, dark, Hebrew, 200% font, landscape.
- [x] Connect `GameScreen` to `MainActivity`.
- [x] Check on the emulator: play one win for X, one for O and one draw.

## Task 4: rotation and edge cases (SPEC 8)

- [x] Rotate in the middle of a game and after it ends. Nothing changes.
- [x] Put the app in the background, kill its process, reopen it. The board is still there.
- [x] In landscape and at 200% font, the board, status and button are all reachable.
- [x] In Hebrew, the board keeps its marks in the same cells after a language change and rotation.
- [x] Tap two cells quickly. Each tap is one legal move.

## Task 5: review and submit

- [x] Review the code against the lecture 4 UI checklist and the lecture 5 state checklist.
- [x] Run all 7 acceptance checks in `SPEC.md`.
- [x] Finish `REVIEW_LOG.md` with at least 3 real findings: what was wrong, how it was noticed, the fix.
- [x] Write `README.md`: how to run, how AI was used, and a link to a 1-3 minute screen recording.
- [ ] Both partners explain every file without the agent.
- [ ] Fill in the course AI declaration form.
- [x] Clone the repo to a new folder and run `./gradlew assembleDebug`.
- [x] Tag the commit `a1` and push the tag.
- [ ] Submit the link on Moodle.
