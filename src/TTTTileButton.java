import javax.swing.*;
import java.awt.*;

/**
 * TTTTileButton.java
 * A custom JButton representing one cell on the Tic Tac Toe board.
 * Knows its own row and column position.
 * Visually displays X, O, or blank and styles itself accordingly.
 */
public class TTTTileButton extends JButton {

    private int row;
    private int col;

    public TTTTileButton(int row, int col) {
        this.row = row;
        this.col = col;

        setFont(new Font("Arial", Font.BOLD, 48));
        setFocusPainted(false);
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
        setPreferredSize(new Dimension(120, 120));
    }

    /**
     * Mark this tile with the given player character ('X' or 'O').
     * Sets text and color, then disables the button so it can't be clicked again.
     */
    public void mark(char player) {
        setText(String.valueOf(player));
        setForeground(player == 'X' ? new Color(30, 100, 200) : new Color(200, 50, 50));
        setEnabled(false);
    }

    /** Reset this tile to its blank, clickable state. */
    public void reset() {
        setText("");
        setEnabled(true);
        setBackground(Color.WHITE);
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
}