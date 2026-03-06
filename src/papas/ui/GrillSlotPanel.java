package papas.ui;

import papas.models.CookState;
import papas.models.Patty;
import papas.models.PattyType;
import javax.swing.*;
import java.awt.*;

public class GrillSlotPanel extends JPanel {
    private Patty patty;
    private final Timer cookTimer;
    private int cookTimeSeconds = 0;
    private final GameWindow gameWindow;

    public GrillSlotPanel(GameWindow gameWindow) {
        this.gameWindow = gameWindow;
        setPreferredSize(new Dimension(150, 150));
        setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
        setBackground(new Color(100, 100, 100)); // Dark grill look
        setLayout(new BorderLayout());

        JLabel statusLabel = new JLabel("Empty", SwingConstants.CENTER);
        statusLabel.setForeground(Color.WHITE);
        add(statusLabel, BorderLayout.CENTER);

        JPanel selectionPanel = new JPanel(new GridLayout(1, 3, 2, 2));
        selectionPanel.setOpaque(false);
        for (PattyType type : PattyType.values()) {
            JButton typeBtn = new JButton(type.getName().substring(0, 1));
            typeBtn.setToolTipText("Add " + type.getName());
            typeBtn.addActionListener(e -> {
                patty = new Patty(type);
                statusLabel.setText(patty.getName());
                startCooking(statusLabel, selectionPanel);
            });
            selectionPanel.add(typeBtn);
        }

        JButton actionButton = new JButton("Flip");
        actionButton.setVisible(false);
        add(actionButton, BorderLayout.SOUTH);
        add(selectionPanel, BorderLayout.NORTH);

        cookTimer = new Timer(1000, e -> {
            if (patty != null) {
                cookTimeSeconds++;
                updateCookState();
                repaint();
            }
        });

        actionButton.addActionListener(e -> {
            if (patty != null && !patty.isFlipped()) {
                patty.flip();
                statusLabel.setText(patty.getName() + " (Flipped)");
                actionButton.setText("Done");
            } else if (patty != null) {
                // Remove patty and transfer to build station
                if (gameWindow != null) {
                    gameWindow.addCookedPatty(patty);
                }
                resetSlot(statusLabel, selectionPanel, actionButton);
            }
            repaint();
        });
    }

    private void startCooking(JLabel statusLabel, JPanel selectionPanel) {
        selectionPanel.setVisible(false);
        // Show the Flip button
        for (Component c : getComponents()) {
            if (c instanceof JButton && ((JButton) c).getText().equals("Flip")) {
                c.setVisible(true);
            }
        }
        cookTimer.start();
    }

    private void resetSlot(JLabel statusLabel, JPanel selectionPanel, JButton actionButton) {
        patty = null;
        statusLabel.setText("Empty");
        selectionPanel.setVisible(true);
        actionButton.setText("Flip");
        actionButton.setVisible(false);
        cookTimer.stop();
        cookTimeSeconds = 0;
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
