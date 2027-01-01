package com.tzukasaf.tictactoe

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GameTest {
    private val lines = listOf(
        listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
        listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
        listOf(0, 4, 8), listOf(2, 4, 6),
    )

    private fun playAll(vararg cells: Int): String = cells.fold(EMPTY_BOARD) { board, cell -> play(board, cell) }

    @Test
    fun `X starts and the turns alternate`() {
        assertEquals('X', currentPlayer(EMPTY_BOARD))
        assertEquals('O', currentPlayer(playAll(4)))
        assertEquals('X', currentPlayer(playAll(4, 0)))
    }

    @Test
    fun `a move puts the mark in the tapped cell only`() {
        assertEquals("    X    ", play(EMPTY_BOARD, 4))
        assertEquals("O   X    ", playAll(4, 0))
    }

    @Test
    fun `every line wins for both players`() {
        for (mark in listOf('X', 'O')) {
            for (line in lines) {
                val board = String(CharArray(9) { if (it in line) mark else ' ' })
                assertEquals("$mark on $line", mark, winner(board))
                assertEquals(line, winningLine(board))
            }
        }
    }

    @Test
    fun `three marks that are not in a line do not win`() {
        assertNull(winner("XX X     "))
        assertNull(winner(EMPTY_BOARD))
        assertNull(winningLine("XX X     "))
    }

    @Test
    fun `a win on the ninth move is not a draw`() {
        val board = playAll(0, 1, 2, 3, 4, 5, 7, 6, 8)
        assertFalse(' ' in board)
        assertEquals('X', winner(board))
        assertFalse(isDraw(board))
    }

    @Test
    fun `a full board with no line is a draw`() {
        val board = playAll(0, 1, 2, 4, 3, 5, 7, 6, 8)
        assertNull(winner(board))
        assertTrue(isDraw(board))
    }

    @Test
    fun `an unfinished board is not a draw`() {
        assertFalse(isDraw(EMPTY_BOARD))
        assertFalse(isDraw(playAll(0, 1, 2)))
    }

    @Test
    fun `a taken cell changes nothing`() {
        val board = playAll(4)
        assertEquals(board, play(board, 4))
    }

    @Test
    fun `a move after a win changes nothing`() {
        val board = playAll(0, 3, 1, 4, 2)
        assertEquals('X', winner(board))
        assertEquals(board, play(board, 8))

        val boardWonByO = playAll(0, 3, 1, 4, 8, 5)
        assertEquals('O', winner(boardWonByO))
        assertEquals(boardWonByO, play(boardWonByO, 2))
    }
}
