package ecommerce;

import javax.swing.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class DatabaseExportUtility {

    public static void exportDatabaseToCSV() {
        try {
            // Choose where to save the file
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save Database Export");
            fileChooser.setSelectedFile(new File("premium_ecommerce_export.csv"));

            int userSelection = fileChooser.showSaveDialog(null);

            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToSave = fileChooser.getSelectedFile();

                // Add .csv extension if not present
                if (!fileToSave.getAbsolutePath().endsWith(".csv")) {
                    fileToSave = new File(fileToSave.getAbsolutePath() + ".csv");
                }

                // Create a CSV file with all data
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileToSave))) {
                    // Export all data types with section headers
                    exportUsers(writer);
                    exportCategories(writer);
                    exportProducts(writer);
                    exportOrders(writer);
                    exportReviews(writer);

                    JOptionPane.showMessageDialog(null,
                            "Database exported successfully to:\n" + fileToSave.getAbsolutePath(),
                            "Export Successful", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error exporting database: " + e.getMessage(),
                    "Export Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private static void exportUsers(BufferedWriter writer) throws IOException {
        // Section header
        writer.write("USERS DATA");
        writer.newLine();

        // Column headers
        writer.write("Username");
        writer.newLine();

        // Get all users from Database
        List<String> users = Database.getAllUsers();

        // Add data rows
        for (String username : users) {
            writer.write(username);
            writer.newLine();
        }

        // Add separators between sections
        writer.newLine();
        writer.newLine();
    }

    private static void exportCategories(BufferedWriter writer) throws IOException {
        // Section header
        writer.write("CATEGORIES DATA");
        writer.newLine();

        // Column headers
        writer.write("Category Name");
        writer.newLine();

        // Get all categories from Database
        List<String> categories = Database.getCategories();

        // Add data rows
        for (String category : categories) {
            writer.write(category);
            writer.newLine();
        }

        // Add separators between sections
        writer.newLine();
        writer.newLine();
    }

    private static void exportProducts(BufferedWriter writer) throws IOException {
        // Section header
        writer.write("PRODUCTS DATA");
        writer.newLine();

        // Column headers
        writer.write("Category,Product Name,Price,Image URL,Quantity");
        writer.newLine();

        // Get all categories and their products
        List<String> categories = Database.getCategories();

        // Add data rows
        for (String category : categories) {
            List<DashboardPage.Product> products = Database.getProducts(category);

            for (DashboardPage.Product product : products) {
                writer.write(escapeCSV(category) + "," +
                        escapeCSV(product.getName()) + "," +
                        product.getPrice() + "," +
                        escapeCSV(product.getImageURL()) + "," +
                        product.getQuantity());
                writer.newLine();
            }
        }

        // Add separators between sections
        writer.newLine();
        writer.newLine();
    }

    private static void exportOrders(BufferedWriter writer) throws IOException {
        // Section header
        writer.write("ORDERS DATA");
        writer.newLine();

        // Column headers
        // Adjust these columns to match your actual Order class properties
        writer.write("Username,Order Details");
        writer.newLine();

        // Get all users and their orders
        List<String> users = Database.getAllUsers();

        // Add data rows
        for (String username : users) {
            List<DashboardPage.Order> orders = Database.getOrders(username);

            for (DashboardPage.Order order : orders) {
                // Adjust this to match your actual Order class properties
                writer.write(escapeCSV(username) + "," +
                        escapeCSV(order.toString()));
                writer.newLine();
            }
        }

        // Add separators between sections
        writer.newLine();
        writer.newLine();
    }

    private static void exportReviews(BufferedWriter writer) throws IOException {
        // Section header
        writer.write("REVIEWS DATA");
        writer.newLine();

        // Column headers
        // Adjust these columns to match your actual Review class properties
        writer.write("Product Name,Rating,Comment,Username");
        writer.newLine();

        // Get all categories and products
        List<String> categories = Database.getCategories();

        // Add data rows
        for (String category : categories) {
            List<DashboardPage.Product> products = Database.getProducts(category);

            for (DashboardPage.Product product : products) {
                List<DashboardPage.Review> reviews = product.getReviews();

                for (DashboardPage.Review review : reviews) {
                    writer.write(escapeCSV(product.getName()) + "," +
                            review.getRating() + "," +
                            escapeCSV(review.getComment()) + "," +
                            escapeCSV(review.getUsername()));
                    writer.newLine();
                }
            }
        }
    }

    // Helper method to escape CSV values
    private static String escapeCSV(String value) {
        if (value == null) {
            return "";
        }
        // If value contains comma, quote, or newline, wrap it in quotes and escape internal quotes
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}