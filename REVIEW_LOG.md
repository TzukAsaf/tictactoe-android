# Review log

What the agent (Claude Code) got wrong in this project, how it was noticed and how it was fixed.
Findings 1-3 come from a code review by a second agent and from rereading the code, before the first commit
of the screens. Findings 4-5 come from running the app.
Findings 6-7 come from a code review after the first version.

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

## 5. Marks were drawn again after a rotation, and Play again flashed grey

- **Generated:** each mark kept an "already drawn" flag in `rememberSaveable`, and a winning cell animated its colour
  to `Color.Transparent`.
- **Why wrong:** portrait and landscape are different branches of the layout, so a flag saved in one was not found in
  the other, and a mark played in landscape was drawn again in portrait. `Color.Transparent` is transparent black,
  so the colour passed through grey on its way.
- **Found by:** going over a screen recording frame by frame.
- **Fix:** no flag. `animateFloatAsState` in `Cell` starts at its target, so only a real change moves. The fill
  animates its opacity and keeps its own colour.
- **Rule:** `CLAUDE.md`, Motion rules: an animation never plays again after a rotation, in both directions.

## 6. Play again could be cut off in portrait

- **Generated:** the panel above the board got a third of the height, but only the landscape panel could scroll.
- **Why wrong:** on a small phone or at 200% font the status and the button can need more than that third. The
  button was then cut off, and without it a new game cannot start. It was found by reading, and later
  reproduced on an emulator at 320 × 450 dp and 200% font: the bottom of the button was cut off.
- **Found by:** the code review.
- **Fix:** the portrait panel has `verticalScroll`, like the landscape one. The board still does not move.
- **Rule:** `CLAUDE.md`, Design rules: check every change at 200% font and 320 dp.

## 7. The other marks were too faint after a win

- **Generated:** after a win the marks outside the winning line faded to an opacity of 0.4.
- **Why wrong:** their contrast with the background was at most 1.96:1 in light and 2.67:1 in dark, so the final
  board was hard to read. The accessibility target is 3:1.
- **Found by:** the code review.
- **Fix:** an opacity of 0.7: at least 3.18:1 in light and 5.53:1 in dark. The winning line still stands out.
- **Rule:** `CLAUDE.md`, Design rules: check every change in light and dark.
