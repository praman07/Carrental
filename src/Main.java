import services.RentalManager;
import ui.Dashboard;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Run UI generation on the Event Dispatch Thread (EDT) for Thread-Safety
        SwingUtilities.invokeLater(() -> {
            try {
                // Try to set the system look and feel for a cleaner baseline
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Fallback to default if exception occurs
                e.printStackTrace();
            }

            RentalManager manager = new RentalManager();
            Dashboard dashboard = new Dashboard(manager);
            dashboard.setVisible(true);
        });
    }
}
