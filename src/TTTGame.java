/**
 * TTTGame.java
 * Core game logic controller.
 * Tracks whose turn it is, delegates board operations to TTTBoard,
 * and determines game-over conditions.
 * TTTFrame calls handleMove() on each tile click and listens
 * for state changes via the returned GameResult.
 */
public class TTTGame {

    /** Simple value object returned after every move. */
    public enum GameResult {
        CONTINUE, WIN, DRAW
    }

    private TTTBoard board;
    private char currentPlayer;
    private boolean gameOver;

    public TTTGame() {
        board = new TTTBoard();
        currentPlayer = 'X';
        gameOver = false;
    }

    /**
     * Process a move at (row, col).
     * Ignores the move if the cell is taken or the game is over.
     * @return GameResult indicating what happened.
     */
    public GameResult handleMove(int row, int col) {
        if (gameOver) return GameResult.CONTINUE;
        if (board.getCell(row, col) != TTTBoard.EMPTY) return GameResult.CONTINUE;

        board.setCell(row, col, currentPlayer);

        if (board.checkWinner() != TTTBoard.EMPTY) {
            gameOver = true;
            return GameResult.WIN;
        }
        if (board.isFull()) {
            gameOver = true;
            return GameResult.DRAW;
        }

        // Switch turn
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        return GameResult.CONTINUE;
    }

    /** Reset everything for a new game. */
    public void resetGame() {
        board.reset();
        currentPlayer = 'X';
        gameOver = false;
    }

    public char getCurrentPlayer() { return currentPlayer; }
    public boolean isGameOver()    { return gameOver; }
    public TTTBoard getBoard()     { return board; }
}