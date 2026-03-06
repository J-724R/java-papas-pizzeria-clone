package papas.ui;

import papas.models.Burger;
import papas.models.Order;
import papas.models.ScoreCalculator;
import javax.swing.*;
import java.awt.*;

public class DeliveryStation extends StationPanel {
    private final JPanel deliveryArea;
    private Order currentToDeliver;
    private Burger builtBurger;

    public DeliveryStation() {
        super("Delivery Station");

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

    public void prepareDelivery(Order order, Burger burger) {
        this.currentToDeliver = order;
        this.builtBurger = burger;

        deliveryArea.removeAll();
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);

        infoPanel.add(new JLabel("Delivering to: " + order.getCustomer().getName()));
        infoPanel.add(new JLabel("Ingredients: " + burger.getItems().size()));

        JButton submitBtn = new JButton("Submit Burger");
        submitBtn.setFont(new Font("Arial", Font.BOLD, 18));
        submitBtn.addActionListener(e -> processScore());

        deliveryArea.add(infoPanel);
        deliveryArea.add(submitBtn);

        deliveryArea.revalidate();
        deliveryArea.repaint();
    }

    private void processScore() {
        int score = ScoreCalculator.calculateScore(currentToDeliver, builtBurger);

        deliveryArea.removeAll();
        JLabel scoreLabel = new JLabel("FINAL SCORE: " + score + "/100", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 32));
        scoreLabel.setForeground(score > 80 ? new Color(0, 150, 0) : Color.RED);

        JButton nextBtn = new JButton("Next Order");
        nextBtn.addActionListener(e -> showInitialState());

        deliveryArea.add(scoreLabel);
        deliveryArea.add(nextBtn);

        deliveryArea.revalidate();
        deliveryArea.repaint();
    }
}
