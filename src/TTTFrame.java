import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * TTTFrame.java
 * The main Swing GUI window for Tic Tac Toe.
 * Extends JFrame and owns the TTTGame and all TTTTileButtons.
 * Registers ActionListeners on each tile and delegates move logic
 * entirely to TTTGame — no game logic lives here.
 */
public class TTTFrame extends JFrame {

    private TTTGame game;
    private TTTTileButton[][] tiles;
    private JLabel statusLabel;
    private JButton resetButton;

    public TTTFrame() {
        game = new TTTGame();
        tiles = new TTTTileButton[3][3];

        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        buildUI();
        pack();
        setLocationRelativeTo(null); // center on screen
        setVisible(true);
    }

    /** Construct and lay out all UI components. */
    private void buildUI() {
        setLayout(new BorderLayout(8, 8));

        // Status bar at the top
        statusLabel = new JLabel("Player X's turn", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 18));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 4, 10));
        add(statusLabel, BorderLayout.NORTH);

        // 3x3 grid of tile buttons
        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 4, 4));
        boardPanel.setBackground(Color.DARK_GRAY);
        boardPanel.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                TTTTileButton tile = new TTTTileButton(r, c);
                tiles[r][c] = tile;

                // Capture row/col for lambda
                final int row = r;
                final int col = c;
                tile.addActionListener(e -> onTileClicked(row, col));

                boardPanel.add(tile);
            }
        }
        add(boardPanel, BorderLayout.CENTER);

        // Reset button at the bottom
        resetButton = new JButton("New Game");
        resetButton.setFont(new Font("Arial", Font.PLAIN, 14));
        resetButton.addActionListener(e -> resetBoard());
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(4, 10, 10, 10));
        bottomPanel.add(resetButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    /** Called when a tile is clicked. Delegates to game logic and updates UI. */
    private void onTileClicked(int row, int col) {
        char player = game.getCurrentPlayer();
        TTTGame.GameResult result = game.handleMove(row, col);

        // If the move was ignored (cell taken or game over), do nothing
        if (result == TTTGame.GameResult.CONTINUE && game.getBoard().getCell(row, col) == player) {
            tiles[row][col].mark(player);
            statusLabel.setText("Player " + game.getCurrentPlayer() + "'s turn");
        } else if (result == TTTGame.GameResult.WIN) {
            tiles[row][col].mark(player);
            statusLabel.setText("Player " + player + " wins! \uD83C\uDF89");
            disableAllTiles();
        } else if (result == TTTGame.GameResult.DRAW) {
            tiles[row][col].mark(player);
            statusLabel.setText("It's a draw!");
            disableAllTiles();
        }
    }

    /** Disable all tiles (called after game over). */
    private void disableAllTiles() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                tiles[r][c].setEnabled(false);
    }

    /** Reset the board and game state for a new game. */
    public void resetBoard() {
        game.resetGame();
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                tiles[r][c].reset();
        statusLabel.setText("Player X's turn");
    }
}