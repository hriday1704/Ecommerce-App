package ecommerce;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        System.out.println("Application is starting...");
        try {
            // Initialize database with sample data
            Database.initialize();
            
            // Set system look and feel for better UI consistency
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                System.err.println("Warning: Could not set system look and feel");
            }
            
            // Start the application on the Event Dispatch Thread
            SwingUtilities.invokeLater(() -> {
                LoginPage loginPage = new LoginPage();
                loginPage.setVisible(true);
                loginPage.setLocationRelativeTo(null); // Center the window
            });
            
        } catch (Exception e) {
            System.err.println("Failed to initialize application:");
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, 
                "Application failed to start. Please check logs.", 
                "Fatal Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}