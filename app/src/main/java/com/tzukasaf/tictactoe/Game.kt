package com.tzukasaf.tictactoe

/** The board is nine characters, row by row: X, O, or a space for an empty cell. */
const val EMPTY_BOARD = "         "

private val winningLines = listOf(
    listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8), // rows
    listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8), // columns
    listOf(0, 4, 8), listOf(2, 4, 6), // diagonals
)

/** X moves first, so it is X's turn whenever both players have the same number of marks. */
fun currentPlayer(board: String): Char =
    if (board.count { it == 'X' } == board.count { it == 'O' }) 'X' else 'O'

/** The three cells that won the game, or null while nobody has won. */
fun winningLine(board: String): List<Int>? = winningLines.firstOrNull { (a, b, c) ->
    board[a] != ' ' && board[a] == board[b] && board[b] == board[c]
}

fun winner(board: String): Char? = winningLine(board)?.let { line -> board[line.first()] }

fun isDraw(board: String): Boolean = ' ' !in board && winner(board) == null

/** The board after the current player marks cell [index]. A move that is not allowed returns the same board. */
fun play(board: String, index: Int): String {
    if (board[index] != ' ' || winner(board) != null) return board
    return board.replaceRange(index, index + 1, currentPlayer(board).toString())
}
