# Review log

What the agent (Claude Code) got wrong in this project, how it was noticed and how it was fixed.
Findings 1-3 come from a code review by a second agent and from rereading the code, before the first commit
of the screens. Finding 4 comes from running the app.

## 1. Empty cells still reacted after a win

- **Generated:** `clickable(enabled = mark == ' ')` in `Board.kt`.
- **Why wrong:** after a win the empty cells still rippled, and a screen reader offered them as buttons, although
  `play` ignored the tap.
- **Found by:** reading `Cell` against SPEC requirement 4.
- **Fix:** `Board` passes `canPlay`, which is false once there is a winning line.
- **Rule:** SPEC 4. A cell that cannot be played is disabled, not only ignored.

## 2. The grid was too faint

- **Generated:** the grid lines used `outlineVariant`.
- **Why wrong:** the contrast with the background was 1.57:1 in light and 2.01:1 in dark. On an empty board the
  lines are the only sign of the cells, and the accessibility target is 3:1.
- **Found by:** the code review, which calculated the contrast.
- **Fix:** `outline`: 3.88:1 in light and 5.63:1 in dark.
- **Rule:** `CLAUDE.md`, Design rules: check every change in light and dark.

## 3. The status was squeezed out in a nearly square window

- **Generated:** `if (maxWidth > maxHeight)` chose the side by side layout in `GameScreen.kt`.
- **Why wrong:** the board takes the full height first. In split screen or on a foldable almost no width is left
  for the status and the button.
- **Found by:** the code review.
- **Fix:** side by side only when the width is more than 1.5 times the height. Checked in a square window.
- **Rule:** `CLAUDE.md`, Design rules: check more than one normal phone.

## 4. The board jumped when the game ended

- **Generated:** the status, the button and the board were centred together in one `Column`.
- **Why wrong:** the Play again button appears only at the end, so it pushed the whole board down at the moment
  the players look at the result.
- **Found by:** comparing screenshots from before and after the last move.
- **Fix:** the panel above the board always has a third of the height. The first cell is at y = 892 before and after.
- **Rule:** `CLAUDE.md`, Design rules: the board does not move during a game.
