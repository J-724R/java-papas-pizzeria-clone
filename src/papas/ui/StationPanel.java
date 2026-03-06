package papas.ui;

import javax.swing.*;
import java.awt.*;

public abstract class StationPanel extends JPanel {
    protected final String stationName;

    public StationPanel(String stationName) {
        this.stationName = stationName;
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));

        JLabel label = new JLabel(stationName, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        add(label, BorderLayout.NORTH);

        // Placeholder content
        JLabel placeholder = new JLabel("Welcome to the " + stationName, SwingConstants.CENTER);
        add(placeholder, BorderLayout.CENTER);
    }

    public String getStationName() {
        return stationName;
    }
}
