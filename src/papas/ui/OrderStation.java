package papas.ui;

import papas.models.Customer;
import papas.models.Menu;
import papas.models.Order;
import papas.models.Recipe;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class OrderStation extends StationPanel {
    private final JPanel ticketContainer;
    private final List<Order> activeOrders;
    private final Timer orderTimer;

    public OrderStation() {
        super("Order Station");
        this.activeOrders = new ArrayList<>();

        // Setup ticket container
        ticketContainer = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        ticketContainer.setBackground(new Color(200, 200, 200));

        JScrollPane scrollPane = new JScrollPane(ticketContainer);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);

        // Remove placeholder
        removeAll();
        setLayout(new BorderLayout());
        add(new JLabel("Order Station", SwingConstants.CENTER), BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Timer to generate new orders every 10-20 seconds
        orderTimer = new Timer(15000, e -> generateNewOrder());
        orderTimer.start();

        // Generate first order immediately
        generateNewOrder();
    }

    private void generateNewOrder() {
        Recipe recipe = Menu.getRandomRecipe();
        Customer customer = new Customer("Customer " + (activeOrders.size() + 1));
        Order order = new Order(customer, recipe.getTemplateBurger(), 120);

        activeOrders.add(order);
        ticketContainer.add(new OrderTicketPanel(order));

        // Refresh UI
        ticketContainer.revalidate();
        ticketContainer.repaint();
    }

    public List<Order> getActiveOrders() {
        return activeOrders;
    }

    public void refreshUI() {
        ticketContainer.removeAll();
        for (Order o : activeOrders) {
            ticketContainer.add(new OrderTicketPanel(o));
        }
        ticketContainer.revalidate();
        ticketContainer.repaint();
    }
}
