import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Main GUI for the Battleship game.
 * Creates the JFrame with a 10x10 grid of CellButtons,
 * a StatusPanel, and Play Again / Quit buttons.
 */
public class BattleShipGUI extends JFrame {
    private BattleShipGame game;
    private CellButton[][] gridButtons;
    private StatusPanel statusPanel;
    private JButton playAgainBtn;
    private JButton quitBtn;
    private JLabel titleLabel;

    private static final Color BG_COLOR = new Color(15, 30, 55);

    /**
     * Constructs the BattleShipGUI and starts the game.
     */
    public BattleShipGUI() {
        game = new BattleShipGame();
        gridButtons = new CellButton[Board.ROWS][Board.COLS];

        setTitle("Battleship - IT2045C Lab 07C");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(BG_COLOR);

        initializeComponents();
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Initializes all GUI components: title, grid, status panel, buttons.
     */
    private void initializeComponents() {
        setLayout(new BorderLayout(10, 10));
        ((JPanel) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // ── Title ──
        titleLabel = new JLabel("BATTLESHIP", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // ── Grid Panel ──
        JPanel gridPanel = new JPanel(new GridLayout(Board.ROWS, Board.COLS, 2, 2));
        gridPanel.setBackground(new Color(40, 70, 110));
        gridPanel.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 3));

        for (int r = 0; r < Board.ROWS; r++) {
            for (int c = 0; c < Board.COLS; c++) {
                CellButton btn = new CellButton(r, c);
                btn.addActionListener(new CellClickListener(r, c));
                gridButtons[r][c] = btn;
                gridPanel.add(btn);
            }
        }
        add(gridPanel, BorderLayout.CENTER);

        // ── Bottom Panel (Status + Buttons) ──
        JPanel bottomPanel = new JPanel(new BorderLayout(0, 10));
        bottomPanel.setBackground(BG_COLOR);

        // Status Panel
        statusPanel = new StatusPanel();
        bottomPanel.add(statusPanel, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        buttonPanel.setBackground(BG_COLOR);

        playAgainBtn = createStyledButton("Play Again", new Color(46, 139, 87));
        playAgainBtn.addActionListener(e -> handlePlayAgain());

        quitBtn = createStyledButton("Quit", new Color(178, 34, 34));
        quitBtn.addActionListener(e -> handleQuit());

        buttonPanel.add(playAgainBtn);
        buttonPanel.add(quitBtn);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    /**
     * Creates a styled JButton with consistent look.
     */
    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bgColor.darker(), 1),
                BorderFactory.createEmptyBorder(8, 25, 8, 25)
        ));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    /**
     * Handles a cell click at (row, col).
     * Delegates to the game engine and updates the display.
     */
    private void handleCellClick(int row, int col) {
        if (game.isGameOver()) {
            return;
        }

        String result = game.fireAt(row, col);

        switch (result) {
            case "ALREADY_FIRED":
            case "GAME_OVER":
                return; // ignore

            case "HIT":
                gridButtons[row][col].setFired("HIT");
                break;

            case "SUNK":
                gridButtons[row][col].setFired("SUNK");
                JOptionPane.showMessageDialog(this,
                        "You sunk a ship!",
                        "Ship Sunk!", JOptionPane.INFORMATION_MESSAGE);
                break;

            case "WIN":
                gridButtons[row][col].setFired("WIN");
                updateStatusDisplay();
                int winChoice = JOptionPane.showConfirmDialog(this,
                        "You sunk all ships! You WIN!\nTotal Hits: " +
                                game.getTotalHitCounter() + "  Total Misses: " +
                                game.getTotalMissCounter() + "\n\nPlay again?",
                        "Victory!", JOptionPane.YES_NO_OPTION,
                        JOptionPane.INFORMATION_MESSAGE);
                if (winChoice == JOptionPane.YES_OPTION) {
                    resetGame();
                } else {
                    System.exit(0);
                }
                return;

            case "MISS":
                gridButtons[row][col].setFired("MISS");
                break;

            case "LOSS":
                gridButtons[row][col].setFired("LOSS");
                updateStatusDisplay();
                revealShips();
                int lossChoice = JOptionPane.showConfirmDialog(this,
                        "3 Strikes! You LOSE!\nTotal Hits: " +
                                game.getTotalHitCounter() + "  Total Misses: " +
                                game.getTotalMissCounter() + "\n\nPlay again?",
                        "Game Over", JOptionPane.YES_NO_OPTION,
                        JOptionPane.ERROR_MESSAGE);
                if (lossChoice == JOptionPane.YES_OPTION) {
                    resetGame();
                } else {
                    System.exit(0);
                }
                return;
        }

        updateStatusDisplay();
    }

    /**
     * Updates all status panel counters from the game state.
     */
    private void updateStatusDisplay() {
        statusPanel.updateMiss(game.getMissCounter());
        statusPanel.updateStrike(game.getStrikeCounter());
        statusPanel.updateTotalMiss(game.getTotalMissCounter());
        statusPanel.updateTotalHit(game.getTotalHitCounter());
    }

    /**
     * Reveals all ship positions on the board (called on loss).
     */
    private void revealShips() {
        for (int r = 0; r < Board.ROWS; r++) {
            for (int c = 0; c < Board.COLS; c++) {
                Cell cell = game.getBoard().getCell(r, c);
                if (cell.hasShip() && !cell.isFiredUpon()) {
                    gridButtons[r][c].setBackground(new Color(100, 100, 100));
                    gridButtons[r][c].setText("S");
                    gridButtons[r][c].setForeground(Color.WHITE);
                    gridButtons[r][c].setEnabled(false);
                }
            }
        }
    }

    /**
     * Handles the Play Again button.
     * Prompts for confirmation, then resets the game.
     */
    private void handlePlayAgain() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to start a new game?",
                "Play Again", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            resetGame();
        }
    }

    /**
     * Handles the Quit button.
     * Prompts for replay, then exits or restarts.
     */
    private void handleQuit() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Would you like to play again before quitting?",
                "Quit", JOptionPane.YES_NO_CANCEL_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            resetGame();
        } else if (choice == JOptionPane.NO_OPTION) {
            System.exit(0);
        }
        // CANCEL: do nothing, continue current game
    }

    /**
     * Resets the entire game: new game state, clear all buttons.
     */
    private void resetGame() {
        game.newGame();
        for (int r = 0; r < Board.ROWS; r++) {
            for (int c = 0; c < Board.COLS; c++) {
                gridButtons[r][c].setBlank();
            }
        }
        statusPanel.reset();
    }

    /**
     * ActionListener for cell button clicks.
     */
    private class CellClickListener implements ActionListener {
        private int row;
        private int col;

        public CellClickListener(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            handleCellClick(row, col);
        }
    }

    /**
     * Entry point. Launches the Battleship GUI.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BattleShipGUI());
    }
}