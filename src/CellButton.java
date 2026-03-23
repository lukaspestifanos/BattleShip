import javax.swing.*;
import java.awt.*;

/**
 * Custom JButton representing a single cell on the Battleship grid.
 * Displays appropriate colors and text based on cell state.
 * Overrides paintComponent to maintain correct colors when disabled.
 */
public class CellButton extends JButton {
    private int row;
    private int col;
    private boolean fired;
    private Color currentBg;
    private Color currentFg;

    // Colors
    private static final Color BLANK_COLOR = new Color(135, 206, 250);
    private static final Color HIT_COLOR = new Color(220, 50, 50);
    private static final Color MISS_COLOR = new Color(255, 215, 0);

    /**
     * Constructs a CellButton at the given grid position.
     * @param row row index (0-9)
     * @param col column index (0-9)
     */
    public CellButton(int row, int col) {
        this.row = row;
        this.col = col;
        this.fired = false;

        setPreferredSize(new Dimension(50, 50));
        setFont(new Font("Arial", Font.BOLD, 18));
        setFocusPainted(false);
        setContentAreaFilled(false);
        setOpaque(true);
        setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 1));
        setBlank();
    }

    /**
     * Sets this cell to the BLANK (water) display.
     */
    public void setBlank() {
        currentBg = BLANK_COLOR;
        currentFg = new Color(30, 80, 140);
        setBackground(currentBg);
        setForeground(currentFg);
        setText("\u2248");
        setEnabled(true);
        fired = false;
    }

    /**
     * Updates the cell display based on the fire result.
     * @param state "HIT", "MISS", "SUNK", "WIN", or "LOSS"
     */
    public void setFired(String state) {
        fired = true;
        setEnabled(false);

        switch (state) {
            case "HIT":
            case "SUNK":
            case "WIN":
                currentBg = HIT_COLOR;
                currentFg = Color.WHITE;
                setText("X");
                break;
            case "MISS":
            case "LOSS":
                currentBg = MISS_COLOR;
                currentFg = new Color(139, 119, 42);
                setText("M");
                break;
        }

        setBackground(currentBg);
        setForeground(currentFg);
        repaint();
    }

    /**
     * Override paintComponent to ensure colors render correctly
     * even when the button is disabled (Swing normally grays out disabled buttons).
     */
    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(currentBg != null ? currentBg : getBackground());
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(currentFg != null ? currentFg : getForeground());
        g.setFont(getFont());

        String text = getText();
        if (text != null && !text.isEmpty()) {
            FontMetrics fm = g.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(text)) / 2;
            int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
            g.drawString(text, x, y);
        }
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean isFired() {
        return fired;
    }
}