package papas.ui;

import javax.swing.*;
import java.awt.*;

public class GrillStation extends StationPanel {

    public GrillStation(GameWindow gameWindow) {
        super("Grill Station");

        removeAll();
        setLayout(new BorderLayout());
        add(new JLabel("Grill Station - Cook your patties!", SwingConstants.CENTER), BorderLayout.NORTH);

        JPanel grillGrid = new JPanel(new GridLayout(2, 4, 10, 10));
        grillGrid.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        grillGrid.setBackground(new Color(50, 50, 50));

        for (int i = 0; i < 8; i++) {
            grillGrid.add(new GrillSlotPanel(gameWindow));
        }

        add(grillGrid, BorderLayout.CENTER);
    }
}
