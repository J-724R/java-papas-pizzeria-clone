package papas.ui;

import papas.models.Burger;
import papas.models.BurgerItem;
import papas.models.Ingredient;
import papas.models.Patty;
import papas.models.PattyType;
import javax.swing.*;
import java.awt.*;

public class BuildStation extends StationPanel {
    private final Burger currentBurger;
    private final JPanel burgerDisplay;
    private final JLabel priceLabel;

    public BuildStation() {
        super("Build Station");
        this.currentBurger = new Burger();

        removeAll();
        setLayout(new BorderLayout());

        // Left side: Ingredient Bins
        JPanel ingredientPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        ingredientPanel.setBorder(BorderFactory.createTitledBorder("Ingredients"));

        for (Ingredient ing : Ingredient.values()) {
            JButton btn = new JButton(ing.getName());
            btn.addActionListener(e -> {
                currentBurger.addItem(ing);
                updateDisplay();
            });
            ingredientPanel.add(btn);
        }

        // Add Patties (simulated for now, would come from Grill)
        for (PattyType pt : PattyType.values()) {
            JButton btn = new JButton("Add " + pt.getName());
            btn.addActionListener(e -> {
                currentBurger.addItem(new Patty(pt));
                updateDisplay();
            });
            ingredientPanel.add(btn);
        }

        add(ingredientPanel, BorderLayout.WEST);

        // Center: Burger Visualization
        burgerDisplay = new JPanel();
        burgerDisplay.setLayout(new BoxLayout(burgerDisplay, BoxLayout.Y_AXIS));
        burgerDisplay.setBackground(Color.WHITE);
        burgerDisplay.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JScrollPane scrollPane = new JScrollPane(burgerDisplay);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom: Controls
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        priceLabel = new JLabel("Total: $0.00");
        JButton clearBtn = new JButton("Clear");
        clearBtn.addActionListener(e -> {
            currentBurger.clear();
            updateDisplay();
        });

        JButton undoBtn = new JButton("Undo");
        undoBtn.addActionListener(e -> {
            currentBurger.removeTopItem();
            updateDisplay();
        });

        JButton finishBtn = new JButton("Finish Burger");
        finishBtn.setBackground(new Color(100, 200, 100));
        finishBtn.addActionListener(e -> {
            // In a real implementation, we'd pick the active order.
            // For now, let's notify the window to switch.
            Container parent = getParent();
            while (parent != null && !(parent instanceof GameWindow)) {
                parent = parent.getParent();
            }
            if (parent instanceof GameWindow) {
                ((GameWindow) parent).finishBurger(currentBurger);
            }
        });

        controlPanel.add(priceLabel);
        controlPanel.add(undoBtn);
        controlPanel.add(clearBtn);
        controlPanel.add(finishBtn);
        add(controlPanel, BorderLayout.SOUTH);

        updateDisplay();
    }

    private void updateDisplay() {
        burgerDisplay.removeAll();
        // Display items bottom-to-top (list is bottom-to-top, so we add in reverse for
        // visual stacking if we want top at top)
        // Actually BoxLayout adds from top to bottom. So if index 0 is bottom bun, it
        // should be at the bottom of the list.
        java.util.List<BurgerItem> items = currentBurger.getItems();
        for (int i = items.size() - 1; i >= 0; i--) {
            JLabel itemLabel = new JLabel(items.get(i).getName(), SwingConstants.CENTER);
            itemLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            itemLabel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
            itemLabel.setMaximumSize(new Dimension(200, 30));
            burgerDisplay.add(itemLabel);
        }

        priceLabel.setText(String.format("Total: $%.2f", currentBurger.getTotalPrice() / 100.0));

        burgerDisplay.revalidate();
        burgerDisplay.repaint();
    }
}
