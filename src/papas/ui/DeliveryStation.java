package papas.ui;

import papas.models.Burger;
import papas.models.Order;
import papas.models.ScoreCalculator;
import javax.swing.*;
import java.awt.*;

public class DeliveryStation extends StationPanel {
    private final GameWindow gameWindow;
    private final OrderStation orderStation;
    private final JPanel deliveryArea;
    private Burger builtBurger;

    public DeliveryStation(GameWindow gameWindow, OrderStation orderStation) {
        super("Delivery Station");
        this.gameWindow = gameWindow;
        this.orderStation = orderStation;

        removeAll();
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Delivery Station - Submit your creation!", SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        deliveryArea = new JPanel(new GridBagLayout());
        deliveryArea.setBackground(new Color(220, 220, 220));
        add(deliveryArea, BorderLayout.CENTER);

        showInitialState();
    }

    private void showInitialState() {
        deliveryArea.removeAll();
        deliveryArea.add(new JLabel("Select an order to deliver."));
        deliveryArea.revalidate();
        deliveryArea.repaint();
    }

    public void prepareDeliverySelection(Burger burger) {
        this.builtBurger = burger;
        refreshOrders();
    }

    public void refreshOrders() {
        if (builtBurger == null) {
            showInitialState();
            return;
        }

        deliveryArea.removeAll();
        deliveryArea.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        JLabel instruction = new JLabel("<html><h2>Select an Order to Fulfill</h2></html>");
        instruction.setPreferredSize(new Dimension(800, 40));
        instruction.setHorizontalAlignment(SwingConstants.CENTER);
        deliveryArea.add(instruction);

        java.util.List<Order> activeOrders = orderStation.getActiveOrders();

        if (activeOrders.isEmpty()) {
            deliveryArea.add(new JLabel("No active orders found."));
        } else {
            for (Order order : activeOrders) {
                JPanel card = new JPanel(new BorderLayout());
                card.setPreferredSize(new Dimension(200, 150));
                card.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                card.setBackground(new Color(255, 255, 200));

                JLabel nameLabel = new JLabel(order.getCustomer().getName(), SwingConstants.CENTER);
                nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
                card.add(nameLabel, BorderLayout.NORTH);

                JLabel infoLabel = new JLabel(
                        "<html><center>Items: " + order.getExpectedBurger().getItems().size() + "</center></html>",
                        SwingConstants.CENTER);
                card.add(infoLabel, BorderLayout.CENTER);

                JButton deliverBtn = new JButton("Deliver Here");
                deliverBtn.addActionListener(e -> processScore(order));
                card.add(deliverBtn, BorderLayout.SOUTH);

                deliveryArea.add(card);
            }
        }

        deliveryArea.revalidate();
        deliveryArea.repaint();
    }

    private void processScore(Order order) {
        int score = ScoreCalculator.calculateScore(order, builtBurger);

        // Remove the chosen order
        orderStation.getActiveOrders().remove(order);
        orderStation.refreshUI();

        builtBurger = null;

        deliveryArea.removeAll();
        deliveryArea.setLayout(new GridBagLayout()); // reset layout
        JLabel scoreLabel = new JLabel("FINAL SCORE: " + score + "/100", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 32));
        scoreLabel.setForeground(score > 80 ? new Color(0, 150, 0) : Color.RED);

        JButton nextBtn = new JButton("Back to Station");
        nextBtn.addActionListener(e -> {
            showInitialState();
            if (gameWindow != null) {
                gameWindow.showStation("Order");
            }
        });

        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
        wrapper.add(scoreLabel);
        wrapper.add(Box.createRigidArea(new Dimension(0, 20)));
        wrapper.add(nextBtn);

        deliveryArea.add(wrapper);

        deliveryArea.revalidate();
        deliveryArea.repaint();
    }
}
