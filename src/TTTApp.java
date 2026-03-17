import javax.swing.SwingUtilities;

/**
 * TTTApp.java
 * Application entry point.
 * Launches the TTTFrame on the Swing Event Dispatch Thread (EDT)
 * as required for thread-safe GUI construction.
 */
public class TTTApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TTTFrame());
    }
}