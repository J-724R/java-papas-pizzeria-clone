package papas.ui;

import papas.models.CookState;
import papas.models.Patty;
import javax.swing.*;
import java.awt.*;

public class GrillSlotPanel extends JPanel {
    private Patty patty;
    private final Timer cookTimer;
    private int cookTimeSeconds = 0;

    public GrillSlotPanel() {
        setPreferredSize(new Dimension(150, 150));
        setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
        setBackground(new Color(100, 100, 100)); // Dark grill look
        setLayout(new BorderLayout());

        JLabel statusLabel = new JLabel("Empty", SwingConstants.CENTER);
        statusLabel.setForeground(Color.WHITE);
        add(statusLabel, BorderLayout.CENTER);

        JButton actionButton = new JButton("Add Patty");
        add(actionButton, BorderLayout.SOUTH);

        cookTimer = new Timer(1000, e -> {
            if (patty != null) {
                cookTimeSeconds++;
                updateCookState();
                repaint();
            }
        });

        actionButton.addActionListener(e -> {
            if (patty == null) {
                // For simplicity, let's just add a Beef patty for now
                // In full game, player would select patty type
                patty = new Patty(papas.models.PattyType.BEEF);
                statusLabel.setText(patty.getName());
                actionButton.setText("Flip");
                cookTimer.start();
            } else if (!patty.isFlipped()) {
                patty.flip();
                statusLabel.setText(patty.getName() + " (Flipped)");
                actionButton.setText("Done");
            } else {
                // Remove patty logic (would move to build station in full game)
                patty = null;
                statusLabel.setText("Empty");
                actionButton.setText("Add Patty");
                cookTimer.stop();
                cookTimeSeconds = 0;
            }
            repaint();
        });
    }

    private void updateCookState() {
        if (cookTimeSeconds < 5) {
            patty.setCookState(CookState.RAW);
        } else if (cookTimeSeconds < 10) {
            patty.setCookState(CookState.UNDERCOOKED);
        } else if (cookTimeSeconds < 15) {
            patty.setCookState(CookState.PERFECT);
        } else {
            patty.setCookState(CookState.OVERCOOKED);
        }

        JLabel label = (JLabel) getComponent(0);
        label.setText(
                "<html><center>" + patty.getName() + (patty.isFlipped() ? "<br>(Flipped)" : "") + "</center></html>");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (patty != null) {
            int width = getWidth();
            int height = getHeight();

            // Draw visual progress bar
            g.setColor(Color.RED);
            int progressWidth = (int) ((cookTimeSeconds / 20.0) * width);
            g.fillRect(5, height - 40, Math.min(progressWidth, width - 10), 10);
            g.setColor(Color.WHITE);
            g.drawRect(5, height - 40, width - 10, 10);
        }
    }
}
