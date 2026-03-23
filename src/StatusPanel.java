import javax.swing.*;
import java.awt.*;

/**
 * Panel that displays the game status counters:
 * miss counter, strike counter, total miss, and total hit.
 */
public class StatusPanel extends JPanel {
    private JLabel missLabel;
    private JLabel strikeLabel;
    private JLabel totalMissLabel;
    private JLabel totalHitLabel;

    private static final Font LABEL_FONT = new Font("Arial", Font.PLAIN, 14);
    private static final Font VALUE_FONT = new Font("Arial", Font.BOLD, 16);
    private static final Color PANEL_BG = new Color(20, 40, 70);
    private static final Color LABEL_COLOR = new Color(180, 200, 220);
    private static final Color VALUE_COLOR = Color.WHITE;

    /**
     * Constructs the StatusPanel with all counters initialized to 0.
     */
    public StatusPanel() {
        setLayout(new GridLayout(1, 4, 15, 0));
        setBackground(PANEL_BG);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        missLabel = createStatBox("MISS", "0 / 5");
        strikeLabel = createStatBox("STRIKES", "0 / 3");
        totalMissLabel = createStatBox("TOTAL MISS", "0");
        totalHitLabel = createStatBox("TOTAL HIT", "0");
    }

    /**
     * Creates a styled stat display box.
     */
    private JLabel createStatBox(String title, String initialValue) {
        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(PANEL_BG);
        box.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(LABEL_FONT);
        titleLbl.setForeground(LABEL_COLOR);
        titleLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel valueLbl = new JLabel(initialValue);
        valueLbl.setFont(VALUE_FONT);
        valueLbl.setForeground(VALUE_COLOR);
        valueLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        box.add(titleLbl);
        box.add(Box.createRigidArea(new Dimension(0, 4)));
        box.add(valueLbl);

        add(box);
        return valueLbl;
    }

    /**
     * Updates the consecutive miss counter display.
     * @param count current miss count [0-5]
     */
    public void updateMiss(int count) {
        missLabel.setText(count + " / 5");
        if (count >= 4) {
            missLabel.setForeground(new Color(255, 100, 100));
        } else {
            missLabel.setForeground(VALUE_COLOR);
        }
    }

    /**
     * Updates the strike counter display.
     * @param count current strike count [0-3]
     */
    public void updateStrike(int count) {
        strikeLabel.setText(count + " / 3");
        if (count >= 2) {
            strikeLabel.setForeground(new Color(255, 100, 100));
        } else {
            strikeLabel.setForeground(VALUE_COLOR);
        }
    }

    /**
     * Updates the total miss counter display.
     * @param count total misses
     */
    public void updateTotalMiss(int count) {
        totalMissLabel.setText(String.valueOf(count));
    }

    /**
     * Updates the total hit counter display.
     * @param count total hits
     */
    public void updateTotalHit(int count) {
        totalHitLabel.setText(String.valueOf(count));
    }

    /**
     * Resets all counters to initial state.
     */
    public void reset() {
        updateMiss(0);
        updateStrike(0);
        updateTotalMiss(0);
        updateTotalHit(0);
    }
}