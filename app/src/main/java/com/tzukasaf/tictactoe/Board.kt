package com.tzukasaf.tictactoe

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.LayoutDirection
import com.tzukasaf.tictactoe.ui.theme.spacing

/** X is the theme's primary colour and O its tertiary, everywhere in the app. */
@Composable
fun markColor(mark: Char): Color =
    if (mark == 'X') MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary

/**
 * The 3x3 board: four thick lines with the cells between them. It is always laid out left to right, so a
 * game does not flip when the phone's language changes to Hebrew.
 */
@Composable
fun Board(board: String, onCellClick: (Int) -> Unit, modifier: Modifier = Modifier) {
    val lineColor = MaterialTheme.colorScheme.outline
    val winningLine = winningLine(board)
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Column(modifier.drawBehind { drawGrid(lineColor) }) {
            for (row in 0..2) {
                Row(Modifier.weight(1f)) {
                    for (column in 0..2) {
                        val index = row * 3 + column
                        Cell(
                            mark = board[index],
                            row = row + 1,
                            column = column + 1,
                            isWinning = winningLine != null && index in winningLine,
                            isFaded = winningLine != null && index !in winningLine,
                            canPlay = winningLine == null && board[index] == ' ',
                            onClick = { onCellClick(index) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }
    }
}

/** One cell. A screen reader hears its place and what is in it; the cells of a winning line stand out. */
@Composable
private fun Cell(
    mark: Char,
    row: Int,
    column: Int,
    isWinning: Boolean,
    isFaded: Boolean,
    canPlay: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val description = if (mark == ' ') {
        stringResource(R.string.cell_empty, row, column)
    } else {
        stringResource(R.string.cell_taken, row, column, mark.toString())
    }
    // animate...AsState starts at its target, so only a change moves: nothing plays again after a rotation.
    val drawn by animateFloatAsState(if (mark == ' ') 0f else 1f, tween(durationMillis = 250))
    // After a win the three winning marks jump forward and the others step back.
    val winScale by animateFloatAsState(if (isWinning) 1.15f else 1f, spring(Spring.DampingRatioMediumBouncy))
    val winFill by animateFloatAsState(if (isWinning) 1f else 0f)
    val visibility by animateFloatAsState(if (isFaded) 0.4f else 1f)
    val colors = MaterialTheme.colorScheme
    val container = if (mark == 'X') colors.primaryContainer else colors.tertiaryContainer
    val fill = if (mark == ' ') Color.Transparent else container.copy(alpha = winFill)
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(MaterialTheme.spacing.s)
            .clip(MaterialTheme.shapes.large)
            .background(fill)
            .clickable(enabled = canPlay, role = Role.Button, onClick = onClick)
            .semantics { contentDescription = description }
            .padding(MaterialTheme.spacing.l),
    ) {
        if (mark != ' ') Mark(mark, drawn, Modifier.fillMaxSize().scale(winScale).alpha(visibility))
    }
}

/** An X or an O in thick round pen strokes. [progress] goes from 0, nothing yet, to 1, the whole mark. */
@Composable
private fun Mark(mark: Char, progress: Float, modifier: Modifier = Modifier) {
    val color = markColor(mark)
    Canvas(modifier) {
        val pen = size.minDimension / 7
        val start = pen / 2
        val length = size.minDimension - pen
        if (mark == 'X') {
            val first = length * (progress * 2).coerceAtMost(1f) // the first half of the time
            val second = length * (progress * 2 - 1).coerceAtLeast(0f) // the second half
            drawLine(color, Offset(start, start), Offset(start + first, start + first), pen, StrokeCap.Round)
            if (second > 0f) {
                val right = start + length
                drawLine(color, Offset(right, start), Offset(right - second, start + second), pen, StrokeCap.Round)
            }
        } else {
            drawArc(
                color = color,
                startAngle = -90f, // from the top
                sweepAngle = 360f * progress,
                useCenter = false,
                topLeft = Offset(start, start),
                size = Size(length, length),
                style = Stroke(pen, cap = StrokeCap.Round),
            )
        }
    }
}

/** Two vertical and two horizontal lines, a third of the way in from each side. */
private fun DrawScope.drawGrid(color: Color) {
    val pen = size.minDimension / 50
    for (third in 1..2) {
        val x = size.width * third / 3
        val y = size.height * third / 3
        drawLine(color, Offset(x, pen), Offset(x, size.height - pen), pen, StrokeCap.Round)
        drawLine(color, Offset(pen, y), Offset(size.width - pen, y), pen, StrokeCap.Round)
    }
}
