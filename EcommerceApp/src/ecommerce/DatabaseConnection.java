package ecommerce;

import java.sql.*;
import java.util.Properties;
import javax.swing.JOptionPane;

public class DatabaseConnection {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/ecommerce_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password";
    
    private static Connection connection = null;
    
    public static Connection getConnection() {
        if (connection == null) {
            try {
                // Load MySQL JDBC driver
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                // Set connection properties
                Properties properties = new Properties();
                properties.setProperty("user", DB_USER);
                properties.setProperty("password", DB_PASSWORD);
                properties.setProperty("useSSL", "false");
                properties.setProperty("autoReconnect", "true");
                
                // Establish connection
                connection = DriverManager.getConnection(DB_URL, properties);
                System.out.println("Database connection established successfully.");
            } catch (ClassNotFoundException | SQLException e) {
                System.err.println("Error connecting to database:");
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, 
                    "Failed to connect to database. Please check your database server.", 
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        return connection;
    }
    
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("Database connection closed.");
            } catch (SQLException e) {
                System.err.println("Error closing database connection:");
                e.printStackTrace();
            }
        }
    }
}