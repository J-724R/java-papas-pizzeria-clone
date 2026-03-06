package papas.ui;

import papas.models.GameManager;
import papas.models.Burger;
import papas.models.Patty;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GameWindow extends JFrame {
    private final GameManager gameManager;
    private final CardLayout cardLayout;
    private final JPanel mainContainer;
    private final JLabel scoreLabel;

    private final OrderStation orderStation;
    private final GrillStation grillStation;
    private final BuildStation buildStation;
    private final DeliveryStation deliveryStation;

    private final List<Patty> cookedPatties;

    public GameWindow() {
        this.gameManager = new GameManager();
        this.cardLayout = new CardLayout();
        this.mainContainer = new JPanel(cardLayout);
        this.cookedPatties = new ArrayList<>();

        this.orderStation = new OrderStation();
        this.grillStation = new GrillStation(this);
        this.buildStation = new BuildStation(this, orderStation);
        this.deliveryStation = new DeliveryStation(this, orderStation);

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
            btn.addActionListener(e -> showStation(station));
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
        deliveryStation.prepareDeliverySelection(new Burger(burger.getItems())); // copy items
        cardLayout.show(mainContainer, "Delivery");

        // Clear build station for next burger
        buildStation.reset();
    }

    public void addCookedPatty(Patty patty) {
        cookedPatties.add(patty);
        buildStation.refreshPatties();
    }

    public List<Patty> getCookedPatties() {
        return cookedPatties;
    }

    public void showStation(String stationName) {
        if (stationName.equals("Build")) {
            buildStation.refreshOrders(); // Refresh tickets when entering
            buildStation.refreshPatties();
        } else if (stationName.equals("Delivery")) {
            deliveryStation.refreshOrders();
        }
        cardLayout.show(mainContainer, stationName);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameWindow::new);
    }
}
