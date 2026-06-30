package com.example.connect4app.model

// If no values are passed, create standard sized board (6 x 7)
data class GameBoard(val rows: Int = 6, val columns: Int = 7)
{ //TODO: Change board size fields to 'var' for customizable size
    // Creates a 2D Int array
    /* Explanation:
        '{}' defines a lambda expression - code within {} can be passed as a value
        For each element of the outer array (row), create a new inner array of 'n' items,
        For each item of the inner array, set the value to '0'
     */
    private val board: Array<Array<Int>> = Array(rows) { Array(columns) { 0 } }


    // Retrieve a value from a specific cell
    fun getCell(row: Int, column: Int): Int {
        return board[row][column]
    }

    // Modify the value of a specific cell
    fun setCell(row: Int, column: Int, value: Int) {
        board[row][column] = value
    }

    /*  Explanation
        variable 'in' value: loop iterates over each element in the specified range
        start 'until' end: sets a range that is inclusive of the 'start' value & exclusive of the 'end' value
     */
    // Sets all cells to a value of '0'
    fun resetBoard() {
        for (row in 0 until rows) { // range: 0 to (rows - 1)
            for (column in 0 until columns) { // range: 0 to (columns - 1)
                board[row][column] = 0
            }
        }
    }
}
