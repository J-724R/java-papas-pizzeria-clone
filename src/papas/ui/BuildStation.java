package papas.ui;

import papas.models.Burger;
import papas.models.BurgerItem;
import papas.models.Ingredient;
import papas.models.Patty;
import javax.swing.*;
import java.awt.*;

public class BuildStation extends StationPanel {
    private final GameWindow gameWindow;
    private final OrderStation orderStation;
    private final Burger currentBurger;
    private final JPanel burgerDisplay;
    private final JLabel priceLabel;
    private final JPanel cookedPattiesPanel;
    private final JPanel ordersPanel;

    public BuildStation(GameWindow gameWindow, OrderStation orderStation) {
        super("Build Station");
        this.gameWindow = gameWindow;
        this.orderStation = orderStation;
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

        // Patties are now loaded from gameWindow.getCookedPatties() in refreshPatties()
        cookedPattiesPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        cookedPattiesPanel.setBorder(BorderFactory.createTitledBorder("Cooked Patties"));

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(ingredientPanel, BorderLayout.NORTH);
        leftPanel.add(new JScrollPane(cookedPattiesPanel), BorderLayout.CENTER);

        add(leftPanel, BorderLayout.WEST);

        // Center: Burger Visualization
        burgerDisplay = new JPanel();
        burgerDisplay.setLayout(new BoxLayout(burgerDisplay, BoxLayout.Y_AXIS));
        burgerDisplay.setBackground(Color.WHITE);
        burgerDisplay.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JScrollPane scrollPane = new JScrollPane(burgerDisplay);
        add(scrollPane, BorderLayout.CENTER);

        // Right side: Active Orders Visibility
        ordersPanel = new JPanel();
        ordersPanel.setLayout(new BoxLayout(ordersPanel, BoxLayout.Y_AXIS));
        ordersPanel.setBackground(new Color(240, 240, 240));

        JScrollPane ordersScroll = new JScrollPane(ordersPanel);
        ordersScroll.setBorder(BorderFactory.createTitledBorder("Active Orders"));
        ordersScroll.setPreferredSize(new Dimension(200, 0));
        add(ordersScroll, BorderLayout.EAST);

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
            if (gameWindow != null) {
                gameWindow.finishBurger(currentBurger);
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
        java.util.List<BurgerItem> items = currentBurger.getItems();
        for (int i = items.size() - 1; i >= 0; i--) {
            BurgerItem item = items.get(i);
            String spritePath = item.getSpritePath();

            if (spritePath != null) {
                try {
                    // Try to load from classpath first, then filesystem as fallback
                    java.net.URL imgURL = getClass().getClassLoader().getResource(spritePath);
                    if (imgURL != null) {
                        ImageIcon icon = new ImageIcon(imgURL);
                        Image img = icon.getImage();
                        Image scaledImg = img.getScaledInstance(180, 40, Image.SCALE_SMOOTH);
                        JLabel itemLabel = new JLabel(new ImageIcon(scaledImg));
                        itemLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                        itemLabel.setToolTipText(item.getName());
                        burgerDisplay.add(itemLabel);
                    } else {
                        // Try direct file path relative to project root
                        String fullPath = "src/" + spritePath;
                        if (new java.io.File(fullPath).exists()) {
                            ImageIcon icon = new ImageIcon(fullPath);
                            Image img = icon.getImage();
                            Image scaledImg = img.getScaledInstance(180, 40, Image.SCALE_SMOOTH);
                            JLabel itemLabel = new JLabel(new ImageIcon(scaledImg));
                            itemLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                            itemLabel.setToolTipText(item.getName());
                            burgerDisplay.add(itemLabel);
                        } else {
                            addTextLabel(item);
                        }
                    }
                } catch (Exception e) {
                    addTextLabel(item);
                }
            } else {
                addTextLabel(item);
            }
        }

        priceLabel.setText(String.format("Total: $%.2f", currentBurger.getTotalPrice() / 100.0));
        burgerDisplay.revalidate();
        burgerDisplay.repaint();
    }

    private void addTextLabel(BurgerItem item) {
        JLabel itemLabel = new JLabel(item.getName(), SwingConstants.CENTER);
        itemLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        itemLabel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
        itemLabel.setMaximumSize(new Dimension(200, 30));
        burgerDisplay.add(itemLabel);
    }

    public void refreshPatties() {
        cookedPattiesPanel.removeAll();
        if (gameWindow != null) {
            java.util.List<Patty> patties = gameWindow.getCookedPatties();
            for (int i = 0; i < patties.size(); i++) {
                Patty p = patties.get(i);
                JPanel pattyRow = new JPanel(new BorderLayout());
                pattyRow.setOpaque(false);

                JButton btn = new JButton(p.getName());
                btn.addActionListener(e -> {
                    currentBurger.addItem(p);
                    // Remove from holding area
                    gameWindow.getCookedPatties().remove(p);
                    updateDisplay();
                    refreshPatties();
                });

                JButton discardBtn = new JButton("X");
                discardBtn.setForeground(Color.RED);
                discardBtn.setMargin(new Insets(2, 5, 2, 5));
                discardBtn.addActionListener(e -> {
                    gameWindow.getCookedPatties().remove(p);
                    refreshPatties();
                });

                pattyRow.add(btn, BorderLayout.CENTER);
                pattyRow.add(discardBtn, BorderLayout.EAST);
                cookedPattiesPanel.add(pattyRow);
            }
        }
        cookedPattiesPanel.revalidate();
        cookedPattiesPanel.repaint();
    }

    public void refreshOrders() {
        ordersPanel.removeAll();
        if (orderStation != null) {
            for (papas.models.Order order : orderStation.getActiveOrders()) {
                // Show order items simply
                JPanel p = new JPanel();
                p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
                p.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                p.setBackground(new Color(255, 255, 200));

                p.add(new JLabel("Order for " + order.getCustomer().getName()));

                // Show items in reverse order (Top Bun at Top of ticket) as requested
                java.util.List<BurgerItem> items = order.getExpectedBurger().getItems();
                for (int i = items.size() - 1; i >= 0; i--) {
                    p.add(new JLabel("- " + items.get(i).getName()));
                }

                ordersPanel.add(p);
                // Spacer
                ordersPanel.add(Box.createRigidArea(new Dimension(0, 5)));
            }
        }
        ordersPanel.revalidate();
        ordersPanel.repaint();
    }

    public void reset() {
        currentBurger.clear();
        updateDisplay();
    }
}
