package com.tzukasaf.tictactoe

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.tzukasaf.tictactoe.ui.preview.ThemePreviews
import com.tzukasaf.tictactoe.ui.theme.TicTacToeTheme
import com.tzukasaf.tictactoe.ui.theme.spacing

/** Owns the game's only state, the board. rememberSaveable keeps it when the phone rotates. */
@Composable
fun GameScreen() {
    var board by rememberSaveable { mutableStateOf(EMPTY_BOARD) }
    GameContent(
        board = board,
        onCellClick = { index -> board = play(board, index) },
        onPlayAgain = { board = EMPTY_BOARD },
    )
}

/** The whole screen, drawn from [board] alone: status above the board, or beside it in landscape. */
@Composable
fun GameContent(board: String, onCellClick: (Int) -> Unit, onPlayAgain: () -> Unit) {
    val spacing = MaterialTheme.spacing
    Scaffold(contentWindowInsets = WindowInsets.safeDrawing) { innerPadding ->
        BoxWithConstraints(Modifier.padding(innerPadding).padding(spacing.xl).fillMaxSize()) {
            if (maxWidth > maxHeight * 1.5f) { // wide enough for the board and the status side by side
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(spacing.xxl, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Board(board, onCellClick, Modifier.aspectRatio(1f, matchHeightConstraintsFirst = true))
                    GamePanel(board, onPlayAgain, Modifier.weight(1f).verticalScroll(rememberScrollState()))
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(spacing.l),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    // The panel always has a third of the height, so the board stays still when the button appears.
                    Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        GamePanel(board, onPlayAgain, Modifier.verticalScroll(rememberScrollState()))
                    }
                    Board(board, onCellClick, Modifier.weight(2f, fill = false).aspectRatio(1f))
                }
            }
        }
    }
}

/** Whose turn it is or how the game ended, and the Play again button once it has ended. */
@Composable
private fun GamePanel(board: String, onPlayAgain: () -> Unit, modifier: Modifier = Modifier) {
    val winner = winner(board)
    val draw = isDraw(board)
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.l),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = when {
                winner != null -> stringResource(R.string.status_win, winner.toString())
                draw -> stringResource(R.string.status_draw)
                else -> stringResource(R.string.status_turn, currentPlayer(board).toString())
            },
            style = MaterialTheme.typography.displaySmall,
            color = if (draw) MaterialTheme.colorScheme.onSurface else markColor(winner ?: currentPlayer(board)),
            textAlign = TextAlign.Center,
            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
        )
        if (winner != null || draw) {
            Button(onClick = onPlayAgain, modifier = Modifier.heightIn(min = 56.dp)) {
                Text(stringResource(R.string.play_again), style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun TurnPreview() {
    TicTacToeTheme { GameContent("X O  X  O", onCellClick = {}, onPlayAgain = {}) }
}

@ThemePreviews
@Composable
private fun WinPreview() {
    TicTacToeTheme { GameContent("XOO X   X", onCellClick = {}, onPlayAgain = {}) }
}
