/**
 * TTTBoard.java
 * Represents the 3x3 Tic Tac Toe board state.
 * Responsible for storing cell values, checking for a winner,
 * detecting a draw, and resetting the board.
 */
public class TTTBoard {

    public static final char EMPTY = ' ';
    private char[][] grid;

    public TTTBoard() {
        grid = new char[3][3];
        reset();
    }

    /** Place a player's mark at the given cell. */
    public void setCell(int row, int col, char player) {
        grid[row][col] = player;
    }

    /** Return the value at a given cell. */
    public char getCell(int row, int col) {
        return grid[row][col];
    }

    /**
     * Check for a winner.
     * @return 'X', 'O', or EMPTY if no winner yet.
     */
    public char checkWinner() {
        // Check rows
        for (int r = 0; r < 3; r++) {
            if (grid[r][0] != EMPTY &&
                    grid[r][0] == grid[r][1] &&
                    grid[r][1] == grid[r][2]) {
                return grid[r][0];
            }
        }
        // Check columns
        for (int c = 0; c < 3; c++) {
            if (grid[0][c] != EMPTY &&
                    grid[0][c] == grid[1][c] &&
                    grid[1][c] == grid[2][c]) {
                return grid[0][c];
            }
        }
        // Check diagonals
        if (grid[0][0] != EMPTY &&
                grid[0][0] == grid[1][1] &&
                grid[1][1] == grid[2][2]) {
            return grid[0][0];
        }
        if (grid[0][2] != EMPTY &&
                grid[0][2] == grid[1][1] &&
                grid[1][1] == grid[2][0]) {
            return grid[0][2];
        }
        return EMPTY;
    }

    /** Returns true if all cells are filled (draw condition). */
    public boolean isFull() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (grid[r][c] == EMPTY) return false;
        return true;
    }

    /** Reset all cells to empty. */
    public void reset() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                grid[r][c] = EMPTY;
    }
}