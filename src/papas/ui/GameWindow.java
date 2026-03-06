package papas.ui;

import papas.models.GameManager;
import papas.models.Burger;
import papas.models.Order;
import javax.swing.*;
import java.awt.*;

public class GameWindow extends JFrame {
    private final GameManager gameManager;
    private final CardLayout cardLayout;
    private final JPanel mainContainer;
    private final JLabel scoreLabel;

    private final OrderStation orderStation;
    private final GrillStation grillStation;
    private final BuildStation buildStation;
    private final DeliveryStation deliveryStation;

    public GameWindow() {
        this.gameManager = new GameManager();
        this.cardLayout = new CardLayout();
        this.mainContainer = new JPanel(cardLayout);

        this.orderStation = new OrderStation();
        this.grillStation = new GrillStation();
        this.buildStation = new BuildStation();
        this.deliveryStation = new DeliveryStation();

        setTitle("Papa's Burgería Clone");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top Bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(60, 60, 60));
        topBar.setPreferredSize(new Dimension(800, 50));

        scoreLabel = new JLabel("Score: 0", SwingConstants.LEFT);
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        topBar.add(scoreLabel, BorderLayout.WEST);

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        navPanel.setOpaque(false);

        String[] stations = { "Order", "Grill", "Build", "Delivery" };
        for (String station : stations) {
            JButton btn = new JButton(station);
            btn.addActionListener(e -> cardLayout.show(mainContainer, station));
            navPanel.add(btn);
        }
        topBar.add(navPanel, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);

        // Main Container for Stations
        mainContainer.add(orderStation, "Order");
        mainContainer.add(grillStation, "Grill");
        mainContainer.add(buildStation, "Build");
        mainContainer.add(deliveryStation, "Delivery");

        add(mainContainer, BorderLayout.CENTER);

        setVisible(true);
    }

    public void updateScore() {
        scoreLabel.setText("Score: " + gameManager.getTotalScore());
    }

    public void finishBurger(Burger burger) {
        // Find the oldest active order to deliver to
        java.util.List<Order> orders = orderStation.getActiveOrders();
        if (orders.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No active orders to deliver to!");
            return;
        }

        Order order = orders.get(0);
        deliveryStation.prepareDelivery(order, new Burger(burger.getItems())); // copy items
        cardLayout.show(mainContainer, "Delivery");

        // Remove from order station (simplified)
        orders.remove(0);
        orderStation.refreshUI();

        // Clear build station for next burger
        burger.clear();
        buildStation.repaint(); // buildStation will need access to repaint but it updates display internally
                                // mostly
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameWindow::new);
    }
}
