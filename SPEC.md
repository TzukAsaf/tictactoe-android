# SPEC: Tic Tac Toe (Assignment 1)

A Tic Tac Toe game for two players who share one Android phone.
One screen, built with Jetpack Compose and Material 3.

## Requirements

1. The app shall show a 3×3 board and a status line above it, or beside it in landscape.
2. When a new game starts, the board shall be empty and the status shall show that it is X's turn.
3. When a player taps an empty cell during a game, the app shall put that player's mark in it and pass the turn to the other player.
4. If a player taps a taken cell, or any cell after the game has ended, then nothing shall change.
5. When a player has three marks in a row, column or diagonal, the status shall show "X wins" or "O wins".
6. When all nine cells are full and nobody has won, the status shall show "Draw".
7. While the game is over, the app shall show a "Play again" button. Tapping it starts a new game with X first.
8. When the phone rotates, the board, the turn and the result shall stay the same.

## Look and feel

- Material 3 theme in light and dark. Colours come only from the theme.
- All text is in English and Hebrew string resources.
- In landscape the whole board, the status and the button are visible.
- A mark is drawn like a pen stroke. After a win the winning marks stand out and the others fade.
  Animations are short and do not play again when the phone rotates.
- Every cell is at least 48 dp and is described to screen readers.

## Out of scope

Playing against the computer, online play, scores, undo, saved games.

## Acceptance checks

1. X wins in a row, in a column and in each diagonal. O can win too.
2. A win on the ninth move shows the winner, not a draw.
3. A full board with no line shows "Draw".
4. Tapping a taken cell does not change the board or the turn.
5. Rotating in the middle of a game, and after it ends, changes nothing.
6. "Play again" is hidden during a game. After a game it clears the board and X starts.
7. The screen is readable in dark mode, in Hebrew and at 200% font size.
