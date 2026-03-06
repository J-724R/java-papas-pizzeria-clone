package papas.ui;

import papas.models.Order;
import javax.swing.*;
import java.awt.*;

public class OrderTicketPanel extends JPanel {
    private final Order order;

    public OrderTicketPanel(Order order) {
        this.order = order;
        setPreferredSize(new Dimension(150, 100));
        setBackground(new Color(255, 255, 200)); // Yellow sticky note style
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        setLayout(new BorderLayout());

        JLabel nameLabel = new JLabel(order.getCustomer().getName(), SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(nameLabel, BorderLayout.NORTH);

        StringBuilder info = new StringBuilder("<html><center>");
        info.append("Order #").append(System.identityHashCode(order) % 1000).append("<br>");
        info.append("Items: ").append(order.getExpectedBurger().getItems().size());
        info.append("</center></html>");

        JLabel infoLabel = new JLabel(info.toString(), SwingConstants.CENTER);
        add(infoLabel, BorderLayout.CENTER);

        JButton viewButton = new JButton("View Order");
        add(viewButton, BorderLayout.SOUTH);
    }

    public Order getOrder() {
        return order;
    }
}
