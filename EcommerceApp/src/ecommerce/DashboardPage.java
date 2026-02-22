/**
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 255));
        jPanel1.setLayout(new java.awt.GridBagLayout());

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Welcome to the E-Commerce Dashboard");
        jPanel1.add(jLabel1, new java.awt.GridBagConstraints());

        btnLogout.setBackground(java.awt.Color.red);
        btnLogout.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnLogout.setForeground(java.awt.Color.white);
        btnLogout.setText("Logout");
        btnLogout.setBorderPainted(false);
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        jPanel1.add(btnLogout, new java.awt.GridBagConstraints());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
   
    }//GEN-LAST:event_btnLogoutActionPerformed

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogout;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
**/




package ecommerce;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.awt.RenderingHints;
import java.util.*;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.geom.Area;
import javax.swing.*;
import javax.swing.border.AbstractBorder;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
//import java.awt.image.Image;

public class DashboardPage extends JFrame {
    private static final Color PRIMARY_COLOR = new Color(30, 90, 140);
    private static final Color SECONDARY_COLOR = new Color(245, 245, 245);
    private static final Color ACCENT_COLOR = new Color(0, 51, 153); // Dark blue

    private static final Color DANGER_COLOR = new Color(230, 60, 50);
    private static final Color SIDEBAR_COLOR = new Color(45, 45, 45);
    private static final Color TEXT_COLOR = new Color(50, 50, 50);
    private static final Color TEXT_LIGHT = Color.white;



    private String username;
    private boolean isAdmin;
    private List<Product> cart = new ArrayList<>();
    private JTable currentTable;
    private JPanel currentContent;

    private static DashboardPage instance;
   
    public DashboardPage(String username) {
        this.username = username;
        this.isAdmin = username.equals("admin");
        instance = this;  // Set the instance when created
        initializeUI();
    }
    
    public static DashboardPage getInstance() {
        return instance;
    }
    
    public class Review {
        private String username;
        private int rating;
        private String comment;
        private Date reviewDate;

        public Review(String username, int rating, String comment) {
            this.username = username;
            this.rating = rating;
            this.comment = comment;
            this.reviewDate = new Date();
        }

        public String getUsername() { return username; }
        public int getRating() { return rating; }
        public String getComment() { return comment; }
        public Date getReviewDate() { return reviewDate; }
    }

    public class Product {
        private String name;
        private double price;
        private int quantity;
        private double averageRating;
        private List<Review> reviews;
        private String imageURL; // Simplified back to a single image

        // Default image path
        private static final String DEFAULT_IMAGE = "default_product.png";

        // Constructor with image URL
        public Product(String name, double price, String imageURL) {
            this.name = name;
            this.price = price;
            this.quantity = 1;
            this.averageRating = 0.0;
            this.reviews = new ArrayList<>();
            this.imageURL = (imageURL != null && !imageURL.isEmpty()) ? imageURL : DEFAULT_IMAGE;
        }

        // Updated constructor to include quantity
        public Product(String name, double price, int quantity, String imageURL) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
            this.averageRating = 0.0;
            this.reviews = new ArrayList<>();
            this.imageURL = (imageURL != null && !imageURL.isEmpty()) ? imageURL : DEFAULT_IMAGE;
        }

        // Backward-compatible constructor
        public Product(String name, double price) {
            this(name, price, 1, DEFAULT_IMAGE);
        }

        public void addReview(Review review) {
            reviews.add(review);
            calculateAverageRating();
        }

        private void calculateAverageRating() {
            if (reviews.isEmpty()) {
                averageRating = 0.0;
                return;
            }
            double sum = 0;
            for (Review r : reviews) {
                sum += r.getRating();
            }
            averageRating = sum / reviews.size();
        }

        public double getAverageRating() {
            return averageRating;
        }

        public List<Review> getReviews() {
            return new ArrayList<>(reviews);
        }

        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }

        public String getImageURL() {
            return imageURL;
        }

        public void setImageURL(String imageURL) {
            this.imageURL = (imageURL != null && !imageURL.isEmpty()) ? imageURL : DEFAULT_IMAGE;
        }

        @Override
        public String toString() {
            return quantity > 1 ?
                    String.format("%s (₹%.2f) x%d", name, price, quantity) :
                    String.format("%s (₹%.2f)", name, price);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Product product = (Product) o;
            return Double.compare(product.price, price) == 0 &&
                    name.equals(product.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, price);
        }
    }

    public class Order {
        private String customerName;
        private String address;
        private String paymentMethod;
        private List<Product> items;
        private Date orderDate;

        public Order(String customerName, String address, 
                    String paymentMethod, List<Product> items) {
            this.customerName = customerName;
            this.address = address;
            this.paymentMethod = paymentMethod;
            this.items = aggregateProducts(items);
            this.orderDate = new Date();
        }

        private List<Product> aggregateProducts(List<Product> originalItems) {
            Map<Product, Integer> productCount = new HashMap<>();

            for (Product item : originalItems) {
                Product key = new Product(item.getName(), item.getPrice(), item.getImageURL()); // Pass imageURL
                productCount.put(key, productCount.getOrDefault(key, 0) + 1);
            }

            List<Product> aggregated = new ArrayList<>();
            for (Map.Entry<Product, Integer> entry : productCount.entrySet()) {
                Product p = entry.getKey();
                aggregated.add(new Product(p.getName(), p.getPrice(), entry.getValue(), p.getImageURL())); // Pass imageURL
            }

            return aggregated;
        }

        public String getCustomerName() { return customerName; }
        public String getAddress() { return address; }
        public String getPaymentMethod() { return paymentMethod; }
        public List<Product> getItems() { return new ArrayList<>(items); }
        public Date getOrderDate() { return orderDate; }

        public double getTotal() {
            return items.stream().mapToDouble(p -> p.getPrice() * p.getQuantity()).sum();
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            
            sb.append("=== ORDER ===\n");
            sb.append("Date: ").append(dateFormat.format(orderDate)).append("\n");
            sb.append("Customer: ").append(customerName).append("\n");
            sb.append("Address: ").append(address).append("\n");
            sb.append("Payment: ").append(paymentMethod).append("\n");
            sb.append("Items:\n");
            
            for (Product item : items) {
                sb.append(" - ").append(item.toString()).append("\n");
            }
            
            sb.append("Total: ₹").append(String.format("%.2f", getTotal())).append("\n");
            sb.append("============");
            
            return sb.toString();
        }
    }


    private void initializeUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Premium E-Commerce System - " + (isAdmin ? "Admin Dashboard" : "User Dashboard"));
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 0));

        // Use the color scheme provided
        final Color PRIMARY_COLOR = new Color(30, 90, 140);
        final Color SECONDARY_COLOR = new Color(245, 245, 245);
        final Color ACCENT_COLOR = new Color(0, 51, 153);
        final Color DANGER_COLOR = new Color(230, 60, 50);
        final Color SIDEBAR_COLOR = new Color(45, 45, 45);
        final Color TEXT_COLOR = new Color(50, 50, 50);
        final Color TEXT_LIGHT = Color.white;

        add(createHeaderPanel(PRIMARY_COLOR, ACCENT_COLOR, TEXT_LIGHT, DANGER_COLOR), BorderLayout.NORTH);
        add(createSidebarPanel(SIDEBAR_COLOR, ACCENT_COLOR, TEXT_LIGHT), BorderLayout.WEST);
        showDefaultView();
    }

    private JPanel createHeaderPanel(Color PRIMARY_COLOR, Color ACCENT_COLOR, Color TEXT_LIGHT, Color DANGER_COLOR) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(PRIMARY_COLOR);

        // Modern drop shadow effect
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 3, 0, new Color(0, 0, 0, 30)),
                BorderFactory.createEmptyBorder(12, 25, 12, 25)));
        panel.setPreferredSize(new Dimension(getWidth(), 60));

        // Left section with logo and title
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        titlePanel.setOpaque(false);

        // Modern logo with gradient effect
        JLabel logoLabel = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Create a gradient for the logo
                GradientPaint gradient = new GradientPaint(
                        0, 0, ACCENT_COLOR,
                        getWidth(), getHeight(), ACCENT_COLOR.brighter()
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, 24, 24, 8, 8);

                g2d.dispose();
            }
        };
        logoLabel.setPreferredSize(new Dimension(24, 24));
        titlePanel.add(logoLabel);

        // Title with modern typography
        JLabel title = new JLabel(isAdmin ? "ADMIN DASHBOARD" : "Welcome, " + username);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT_LIGHT);
        titlePanel.add(title);

        panel.add(titlePanel, BorderLayout.WEST);

        // Right section with notification icon and logout button
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        rightPanel.setOpaque(false);

        // Add notification bell icon
        JLabel notificationIcon = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(TEXT_LIGHT);

                // Simple bell icon
                g2d.fillArc(4, 2, 16, 16, 0, 180);
                g2d.fillRect(9, 0, 6, 2);
                g2d.fillRect(11, 18, 2, 4);

                g2d.dispose();
            }
        };
        notificationIcon.setPreferredSize(new Dimension(24, 24));
        notificationIcon.setCursor(new Cursor(Cursor.HAND_CURSOR));
        notificationIcon.setToolTipText("Notifications");
        rightPanel.add(notificationIcon);

        // Create a modern logout button
        JButton logoutBtn = new JButton("LOGOUT");
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        logoutBtn.setForeground(new Color(0, 51, 153));
        logoutBtn.setBackground(PRIMARY_COLOR);

        // Pill-shaped button with subtle border
        logoutBtn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 255, 255, 60), 1, true),
                BorderFactory.createEmptyBorder(7, 20, 7, 20)));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Animated hover effect
        logoutBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                logoutBtn.setBackground(DANGER_COLOR);
                logoutBtn.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(255, 255, 255, 100), 1, true),
                        BorderFactory.createEmptyBorder(7, 20, 7, 20)));
            }
            public void mouseExited(MouseEvent e) {
                logoutBtn.setBackground(PRIMARY_COLOR);
                logoutBtn.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(255, 255, 255, 60), 1, true),
                        BorderFactory.createEmptyBorder(7, 20, 7, 20)));
            }
        });

        logoutBtn.addActionListener(e -> logout());
        rightPanel.add(logoutBtn);

        panel.add(rightPanel, BorderLayout.EAST);

        return panel;
    }

    private JPanel createSidebarPanel(Color SIDEBAR_COLOR, Color ACCENT_COLOR, Color TEXT_LIGHT) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(SIDEBAR_COLOR);

        panel.setPreferredSize(new Dimension(220, 0));

        // Add subtle shadow to right edge
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 3, new Color(0, 0, 0, 20)),
                BorderFactory.createEmptyBorder(25, 15, 20, 15)));

        // Add modern brand section at top
        JPanel brandPanel = new JPanel(new BorderLayout());
        brandPanel.setBackground(new Color(SIDEBAR_COLOR.getRed() - 10, SIDEBAR_COLOR.getGreen() - 10, SIDEBAR_COLOR.getBlue() - 10));
        brandPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        brandPanel.setMaximumSize(new Dimension(220, 80));
        brandPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel brandIcon = new JLabel("P") {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Create a circular gradient background
                GradientPaint gradient = new GradientPaint(
                        0, 0, ACCENT_COLOR,
                        getWidth(), getHeight(), ACCENT_COLOR.brighter()
                );
                g2d.setPaint(gradient);
                g2d.fillOval(0, 0, 30, 30);

                // Add the P text
                g2d.setFont(new Font("Segoe UI", Font.BOLD, 18));
                g2d.setColor(TEXT_LIGHT);
                FontMetrics fm = g2d.getFontMetrics();
                g2d.drawString("P", (30 - fm.stringWidth("P"))/2, (30 + fm.getAscent() - fm.getDescent())/2);

                g2d.dispose();
            }
        };
        brandIcon.setPreferredSize(new Dimension(30, 30));

        JPanel brandTextPanel = new JPanel();
        brandTextPanel.setLayout(new BoxLayout(brandTextPanel, BoxLayout.Y_AXIS));
        brandTextPanel.setOpaque(false);

        JLabel brandLabel = new JLabel("PREMIUM");
        brandLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        brandLabel.setForeground(TEXT_LIGHT);
        brandLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subLabel = new JLabel("E-Commerce");
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subLabel.setForeground(new Color(TEXT_LIGHT.getRed(), TEXT_LIGHT.getGreen(), TEXT_LIGHT.getBlue(), 180));
        subLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        brandTextPanel.add(brandLabel);
        brandTextPanel.add(subLabel);

        brandPanel.add(brandIcon, BorderLayout.WEST);
        brandPanel.add(Box.createRigidArea(new Dimension(10, 0)), BorderLayout.CENTER);
        brandPanel.add(brandTextPanel, BorderLayout.EAST);

        panel.add(brandPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 30)));

        // User profile section (for non-admin)
        if (!isAdmin) {
            JPanel userPanel = new JPanel();
            userPanel.setLayout(new BoxLayout(userPanel, BoxLayout.Y_AXIS));
            userPanel.setBackground(new Color(SIDEBAR_COLOR.getRed() + 10, SIDEBAR_COLOR.getGreen() + 10, SIDEBAR_COLOR.getBlue() + 10));
            userPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            userPanel.setMaximumSize(new Dimension(220, 90));
            userPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

            // User avatar
            JPanel avatarPanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g.create();
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                    g2d.setColor(TEXT_LIGHT);
                    g2d.fillOval(0, 0, 36, 36);

                    // User initials
                    g2d.setFont(new Font("Segoe UI", Font.BOLD, 16));
                    g2d.setColor(SIDEBAR_COLOR);
                    FontMetrics fm = g2d.getFontMetrics();
                    String initial = username.length() > 0 ? username.substring(0, 1).toUpperCase() : "U";
                    g2d.drawString(initial, (36 - fm.stringWidth(initial))/2, (36 + fm.getAscent() - fm.getDescent())/2);

                    g2d.dispose();
                }
            };
            avatarPanel.setPreferredSize(new Dimension(36, 36));
            avatarPanel.setMaximumSize(new Dimension(36, 36));
            avatarPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel userLabel = new JLabel(username);
            userLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
            userLabel.setForeground(TEXT_LIGHT);
            userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            userPanel.add(avatarPanel);
            userPanel.add(Box.createRigidArea(new Dimension(0, 8)));
            userPanel.add(userLabel);

            panel.add(userPanel);
            panel.add(Box.createRigidArea(new Dimension(0, 20)));
        }

        // Menu section header
        JLabel menuHeader = new JLabel("MENU");
        menuHeader.setFont(new Font("Segoe UI", Font.BOLD, 12));
        menuHeader.setForeground(new Color(TEXT_LIGHT.getRed(), TEXT_LIGHT.getGreen(), TEXT_LIGHT.getBlue(), 150));
        menuHeader.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0)); // Removed left padding
        menuHeader.setAlignmentX(Component.CENTER_ALIGNMENT); // Center aligned
        panel.add(menuHeader);

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        buttonsPanel.setOpaque(false);

        if (isAdmin) {
            addSidebarButton(panel, "Dashboard", "○", e -> showDefaultView(), SIDEBAR_COLOR, ACCENT_COLOR, TEXT_LIGHT, false);
            addSidebarButton(panel, "Categories", "○", e -> showCategoryManagement(), SIDEBAR_COLOR, ACCENT_COLOR, TEXT_LIGHT, false);
            addSidebarButton(panel, "Products", "○", e -> showProductManagement(), SIDEBAR_COLOR, ACCENT_COLOR, TEXT_LIGHT, false);
            addSidebarButton(panel, "Orders", "○", e -> showAllOrders(), SIDEBAR_COLOR, ACCENT_COLOR, TEXT_LIGHT, false);
            addExportButtonToAdminPanel(buttonsPanel);
        } else {
            addSidebarButton(panel, "Dashboard", "○", e -> showDefaultView(), SIDEBAR_COLOR, ACCENT_COLOR, TEXT_LIGHT, false);
            addSidebarButton(panel, "Products", "○", e -> showProductCatalog(), SIDEBAR_COLOR, ACCENT_COLOR, TEXT_LIGHT, false);
            addSidebarButton(panel, "Shopping Cart", "○", e -> showCart(), SIDEBAR_COLOR, ACCENT_COLOR, TEXT_LIGHT, false);
            addSidebarButton(panel, "Orders", "○", e -> showOrderHistory(), SIDEBAR_COLOR, ACCENT_COLOR, TEXT_LIGHT, false);
        }

        panel.add(buttonsPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        panel.add(Box.createVerticalGlue());

        // System info section at bottom
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(new Color(SIDEBAR_COLOR.getRed() - 5, SIDEBAR_COLOR.getGreen() - 5, SIDEBAR_COLOR.getBlue() - 5));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        infoPanel.setMaximumSize(new Dimension(220, 60));
        infoPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel versionLabel = new JLabel("Premium v2.0");
        versionLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        versionLabel.setForeground(new Color(TEXT_LIGHT.getRed(), TEXT_LIGHT.getGreen(), TEXT_LIGHT.getBlue(), 150));
        versionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel copyrightLabel = new JLabel("© 2025 Premium Inc.");
        copyrightLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        copyrightLabel.setForeground(new Color(TEXT_LIGHT.getRed(), TEXT_LIGHT.getGreen(), TEXT_LIGHT.getBlue(), 100));
        copyrightLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        infoPanel.add(versionLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 3)));
        infoPanel.add(copyrightLabel);

        panel.add(infoPanel);

        return panel;
    }

    private void addExportButtonToAdminPanel(JPanel panel) {
        // Create a button with modern styling
        JButton exportButton = new JButton("Download Data");

        // Use existing styleButton method to make it match UI
        styleButton(exportButton, new Color(41, 128, 185), 13);

        // Add action listener
        exportButton.addActionListener(e -> {
            // Show confirmation dialog
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "This will export all database data to a CSV file.\nContinue?",
                    "Confirm Export",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                // Execute export operation
                DatabaseExportUtility.exportDatabaseToCSV();
            }
        });

        // Add the button to the panel
        panel.add(exportButton);
    }
    private void addSidebarButton(JPanel panel, String text, String icon, ActionListener action,
                                  Color SIDEBAR_COLOR, Color ACCENT_COLOR, Color TEXT_LIGHT, boolean isActive) {
        // Create a simple flat panel with horizontal box layout
        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.X_AXIS));
        wrapper.setBackground(SIDEBAR_COLOR);
        wrapper.setAlignmentX(Component.CENTER_ALIGNMENT);
        wrapper.setMaximumSize(new Dimension(200, 42));


        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.setBackground(isActive ? new Color(ACCENT_COLOR.getRed(), ACCENT_COLOR.getGreen(), ACCENT_COLOR.getBlue(), 30) : SIDEBAR_COLOR);
        buttonPanel.setMaximumSize(new Dimension(180, 38));
        buttonPanel.setPreferredSize(new Dimension(180, 38));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        // Set background color (active or normal)
        buttonPanel.setBackground(isActive ? new Color(ACCENT_COLOR.getRed(), ACCENT_COLOR.getGreen(), ACCENT_COLOR.getBlue(), 30) : SIDEBAR_COLOR);

        // Fixed dimensions for consistency
        buttonPanel.setMaximumSize(new Dimension(190, 38));
        buttonPanel.setPreferredSize(new Dimension(190, 38));
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Simple padding
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        // Icon
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        iconLabel.setForeground(isActive ? ACCENT_COLOR : TEXT_LIGHT);
        iconLabel.setPreferredSize(new Dimension(20, 20));

        // Text label
        JLabel textLabel = new JLabel(text);
        textLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        textLabel.setForeground(isActive ? ACCENT_COLOR : TEXT_LIGHT);

        // Add components with spacing
        buttonPanel.add(iconLabel);
        buttonPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        buttonPanel.add(textLabel);

        // Simple hover effect
        buttonPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buttonPanel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                action.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, text));
            }

            public void mouseEntered(MouseEvent e) {
                if (!isActive) {
                    // Change background to light blue
                    buttonPanel.setBackground(new Color(173, 216, 230)); // Light blue color
                    textLabel.setFont(new Font("Segoe UI", Font.BOLD, 13)); // Set text to bold
                    textLabel.setForeground(ACCENT_COLOR);
                    iconLabel.setForeground(ACCENT_COLOR);
                }
            }

            public void mouseExited(MouseEvent e) {
                if (!isActive) {
                    // Restore original colors and font
                    buttonPanel.setBackground(SIDEBAR_COLOR);
                    textLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13)); // Restore to plain
                    textLabel.setForeground(TEXT_LIGHT);
                    iconLabel.setForeground(TEXT_LIGHT);
                }
            }
        });

        // Add to parent panel with small spacing
        wrapper.add(buttonPanel);
        panel.add(wrapper);
        panel.add(Box.createRigidArea(new Dimension(0, 4)));
    }

    private void styleButton(JButton button, Color bgColor, int fontSize) {
        float[] hsb = Color.RGBtoHSB(bgColor.getRed(), bgColor.getGreen(), bgColor.getBlue(), null);
        Color textColor = hsb[2] > 0.6f ? Color.BLACK : Color.WHITE;

        button.setFont(new Font("Segoe UI", Font.BOLD, fontSize));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setBackground(bgColor);
        button.setForeground(textColor);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Modern rounded corners
        button.setBorder(BorderFactory.createCompoundBorder(
                (Border) new RoundedBorder(6, bgColor.darker()),
                BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));

        // Enhanced hover effects with animation
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.brighter());
                button.setBorder(BorderFactory.createCompoundBorder(
                        (Border) new RoundedBorder(6, bgColor.darker().darker()),
                        BorderFactory.createEmptyBorder(10, 25, 10, 25)
                ));
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
                button.setBorder(BorderFactory.createCompoundBorder(
                        (Border) new RoundedBorder(6, bgColor.darker()),
                        BorderFactory.createEmptyBorder(10, 25, 10, 25)
                ));
            }
        });
    }

    // Custom rounded border class for modern UI elements
    class RoundedBorder extends AbstractBorder {
        private int radius;
        private Color color;

        public RoundedBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(color);
            g2d.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2d.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(radius/2, radius/2, radius/2, radius/2);
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.left = insets.right = insets.top = insets.bottom = radius/2;
            return insets;
        }
    }

    private void showDefaultView() {
        // Define colors locally to maintain compatibility
        final Color PRIMARY_COLOR = new Color(30, 90, 140);
        final Color SECONDARY_COLOR = new Color(245, 245, 245);
        final Color ACCENT_COLOR = new Color(0, 51, 153);
        final Color TEXT_COLOR = new Color(50, 50, 50);
        final Color TEXT_LIGHT = Color.white;

        // Create main panel with modern styling
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(20, 20));
        mainPanel.setBackground(SECONDARY_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Welcome header section
        JPanel headerPanel = new JPanel(new BorderLayout(15, 0));
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JLabel welcomeLabel = new JLabel(isAdmin ? "Admin Dashboard" : "Welcome back, " + username);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        welcomeLabel.setForeground(TEXT_COLOR);
        headerPanel.add(welcomeLabel, BorderLayout.WEST);

        // Date display on right side
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, MMMM dd, yyyy");
        JLabel dateLabel = new JLabel(dateFormat.format(new Date()));
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        dateLabel.setForeground(new Color(TEXT_COLOR.getRed(), TEXT_COLOR.getGreen(), TEXT_COLOR.getBlue(), 180));
        headerPanel.add(dateLabel, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Main content with cards
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);

        // Stats summary section with modern cards
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 20, 0));
        statsPanel.setOpaque(false);
        statsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsPanel.setMaximumSize(new Dimension(2000, 120));

        // Create stat cards with data
        if (isAdmin) {
            addStatCard(statsPanel, "Products", "256", new Color(41, 128, 185), "○");
            addStatCard(statsPanel, "Categories", "18", new Color(155, 89, 182), "○");
            addStatCard(statsPanel, "Orders", "124", new Color(46, 204, 113), "○");
            addStatCard(statsPanel, "Revenue", "$12,856", new Color(230, 126, 34), "○");
        } else {
            addStatCard(statsPanel, "Products Viewed", "32", new Color(41, 128, 185), "○");
            addStatCard(statsPanel, "Cart Items", "3", new Color(155, 89, 182), "○");
            addStatCard(statsPanel, "Orders", "5", new Color(46, 204, 113), "○");
            addStatCard(statsPanel, "Total Spent", "$420", new Color(230, 126, 34), "○");
        }

        contentPanel.add(statsPanel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Recent activity section
        JPanel activitySection = new JPanel(new BorderLayout(0, 15));
        activitySection.setOpaque(false);
        activitySection.setAlignmentX(Component.LEFT_ALIGNMENT);
        activitySection.setMaximumSize(new Dimension(2000, 350));

        JLabel activityTitle = new JLabel(isAdmin ? "Recent Platform Activity" : "Your Recent Activity");
        activityTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        activityTitle.setForeground(TEXT_COLOR);
        activitySection.add(activityTitle, BorderLayout.NORTH);

        // Activity cards panel
        JPanel activityCardsPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        activityCardsPanel.setOpaque(false);

        // Left card - Recent orders/products
        JPanel leftCard = createDetailCard(
                isAdmin ? "Recent Orders" : "Recent Purchases",
                PRIMARY_COLOR,
                createRecentActivityList(isAdmin)
        );
        activityCardsPanel.add(leftCard);

        // Right card - Popular products or notifications
        JPanel rightCard = createDetailCard(
                isAdmin ? "Popular Products" : "Recommended For You",
                ACCENT_COLOR,
                createSecondaryActivityList(isAdmin)
        );
        activityCardsPanel.add(rightCard);

        activitySection.add(activityCardsPanel, BorderLayout.CENTER);
        contentPanel.add(activitySection);

        // Quick actions section
        JPanel quickActionsPanel = new JPanel(new BorderLayout(0, 15));
        quickActionsPanel.setOpaque(false);
        quickActionsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        quickActionsPanel.setMaximumSize(new Dimension(2000, 150));
        quickActionsPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));

//        JLabel quickActionsTitle = new JLabel("Quick Actions");
//        quickActionsTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
//        quickActionsTitle.setForeground(TEXT_COLOR);
//        quickActionsPanel.add(quickActionsTitle, BorderLayout.NORTH);

        // Quick action buttons
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        buttonsPanel.setOpaque(false);

//        if (isAdmin) {
//            addQuickActionButton(buttonsPanel, "Add Product", ACCENT_COLOR);
//            addQuickActionButton(buttonsPanel, "New Category", new Color(155, 89, 182));
//            addQuickActionButton(buttonsPanel, "View Reports", new Color(46, 204, 113));
//        } else {
//            addQuickActionButton(buttonsPanel, "Continue Shopping", ACCENT_COLOR);
//            addQuickActionButton(buttonsPanel, "View Cart", new Color(155, 89, 182));
//            addQuickActionButton(buttonsPanel, "Track Order", new Color(46, 204, 113));
//        }

        quickActionsPanel.add(buttonsPanel, BorderLayout.CENTER);
        contentPanel.add(quickActionsPanel);

        // Add scrollability to the content panel
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        updateContent(mainPanel);
    }

    private void addStatCard(JPanel panel, String title, String value, Color color, String icon) {
        JPanel card = new JPanel(new BorderLayout(10, 0));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(10, new Color(0, 0, 0, 15)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        // Icon with colored background
        JPanel iconPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Create rounded rectangle with the category-specific color
                g2d.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 40));
                g2d.fillRoundRect(0, 0, 40, 40, 10, 10);

                // Draw the icon
                g2d.setFont(new Font("Segoe UI", Font.BOLD, 16));
                g2d.setColor(color);
                FontMetrics fm = g2d.getFontMetrics();
                g2d.drawString(icon, (40 - fm.stringWidth(icon))/2, (40 + fm.getAscent() - fm.getDescent())/2);

                g2d.dispose();
            }
        };
        iconPanel.setPreferredSize(new Dimension(40, 40));
        iconPanel.setOpaque(false);

        // Text panel with title and value
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        valueLabel.setForeground(new Color(50, 50, 50));
        valueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        titleLabel.setForeground(new Color(100, 100, 100));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        textPanel.add(valueLabel);
        textPanel.add(Box.createRigidArea(new Dimension(0, 3)));
        textPanel.add(titleLabel);

        card.add(iconPanel, BorderLayout.WEST);
        card.add(textPanel, BorderLayout.CENTER);

        panel.add(card);
    }

    private JPanel createDetailCard(String title, Color accentColor, JComponent contentComponent) {
        JPanel card = new JPanel(new BorderLayout(0, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                (Border) new RoundedBorder(10, new Color(0, 0, 0, 15)),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        // Header with title and accent line
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(new Color(50, 50, 50));

        // Accent line underneath the title
        JPanel accentLine = new JPanel();
        accentLine.setBackground(accentColor);
        accentLine.setPreferredSize(new Dimension(60, 3));

        headerPanel.add(titleLabel, BorderLayout.NORTH);
        headerPanel.add(accentLine, BorderLayout.SOUTH);

        card.add(headerPanel, BorderLayout.NORTH);
        card.add(contentComponent, BorderLayout.CENTER);

        return card;
    }

    private JComponent createRecentActivityList(boolean isAdmin) {
        // Create a panel to hold all the items
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setOpaque(false);

        // Sample data based on user type
        if (isAdmin) {
            addActivityItem(listPanel, "Order #1082", "Placed by John D.", "15 minutes ago", null);
            addActivityItem(listPanel, "Order #1081", "Placed by Emma S.", "1 hour ago", null);
            addActivityItem(listPanel, "Order #1080", "Placed by Michael T.", "3 hours ago", null);
            addActivityItem(listPanel, "Order #1079", "Placed by Sophie L.", "Yesterday", null);
        } else {
            addActivityItem(listPanel, "Gaming Keyboard", "$89.99", "Purchased - April 1",
                    new Color(46, 204, 113));
            addActivityItem(listPanel, "Wireless Mouse", "$44.99", "Delivered - March 28",
                    new Color(46, 204, 113));
            addActivityItem(listPanel, "USB-C Cable", "$12.99", "Delivered - March 25",
                    new Color(46, 204, 113));
        }

        return new JScrollPane(listPanel) {
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(super.getPreferredSize().width, 200);
            }
        };
    }

    private JComponent createSecondaryActivityList(boolean isAdmin) {
        // Create a panel to hold all the items
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setOpaque(false);

        // Sample data based on user type
        if (isAdmin) {
            addActivityItem(listPanel, "Wireless Earbuds", "42 sold this month", "$3,360 revenue",
                    new Color(41, 128, 185));
            addActivityItem(listPanel, "Smartphone Case", "38 sold this month", "$760 revenue",
                    new Color(41, 128, 185));
            addActivityItem(listPanel, "USB-C Charger", "31 sold this month", "$930 revenue",
                    new Color(41, 128, 185));
        } else {
            addActivityItem(listPanel, "Wireless Earbuds", "$79.99", "Based on your purchases",
                    new Color(155, 89, 182));
            addActivityItem(listPanel, "Laptop Stand", "$34.99", "Others also bought",
                    new Color(155, 89, 182));
            addActivityItem(listPanel, "Phone Tripod", "$24.99", "Trending now",
                    new Color(155, 89, 182));
        }

        return new JScrollPane(listPanel) {
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(super.getPreferredSize().width, 200);
            }
        };
    }

    private void addActivityItem(JPanel panel, String title, String subtitle, String timeInfo, Color tagColor) {
        JPanel itemPanel = new JPanel(new BorderLayout(10, 0));
        itemPanel.setOpaque(false);
        itemPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(0, 0, 0, 20)),
                BorderFactory.createEmptyBorder(10, 5, 10, 5)
        ));

        // Left content - icon or colored tag
        if (tagColor != null) {
            JPanel tagPanel = new JPanel();
            tagPanel.setBackground(tagColor);
            tagPanel.setPreferredSize(new Dimension(4, 30));
            itemPanel.add(tagPanel, BorderLayout.WEST);
        }

        // Center content - main text info
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLabel.setForeground(new Color(50, 50, 50));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(100, 100, 100));
        subtitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        textPanel.add(titleLabel);
        textPanel.add(Box.createRigidArea(new Dimension(0, 2)));
        textPanel.add(subtitleLabel);

        // Right content - time info
        JLabel timeLabel = new JLabel(timeInfo);
        timeLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        timeLabel.setForeground(new Color(150, 150, 150));

        itemPanel.add(textPanel, BorderLayout.CENTER);
        itemPanel.add(timeLabel, BorderLayout.EAST);

        panel.add(itemPanel);
    }

    private void addQuickActionButton(JPanel panel, String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(20, color.darker()),
                BorderFactory.createEmptyBorder(8, 25, 8, 25)
        ));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Modern hover effects
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.brighter());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });

        panel.add(button);
    }

    private void showCategoryManagement() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(SECONDARY_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("MANAGE CATEGORIES", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        panel.add(title, BorderLayout.NORTH);

        DefaultListModel<String> model = new DefaultListModel<>();
        Database.getCategories().forEach(model::addElement);

        JList<String> list = new JList<>(model);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        list.setBackground(Color.WHITE);
        list.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JScrollPane(list), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(SECONDARY_COLOR);

        JButton addBtn = new JButton("ADD CATEGORY");
        styleButton(addBtn, ACCENT_COLOR, 14);
        addBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Enter category name:");
            if (name != null && !name.trim().isEmpty()) {
                Database.addCategory(name.trim());
                model.addElement(name.trim());
                JOptionPane.showMessageDialog(this, 
                    "Category added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        JButton removeBtn = new JButton("REMOVE SELECTED");
        styleButton(removeBtn, DANGER_COLOR, 14);
        removeBtn.addActionListener(e -> {
            String selected = list.getSelectedValue();
            if (selected != null) {
                if (JOptionPane.showConfirmDialog(this, 
                    "Remove category '" + selected + "' and all its products?", 
                    "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    Database.removeCategory(selected);
                    model.removeElement(selected);
                    JOptionPane.showMessageDialog(this, 
                        "Category removed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a category", "Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        buttonPanel.add(addBtn);
        buttonPanel.add(removeBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        updateContent(panel);
    }

    private void showProductManagement() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(SECONDARY_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("MANAGE PRODUCTS", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        panel.add(title, BorderLayout.NORTH);

        JPanel categoryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        categoryPanel.setBackground(SECONDARY_COLOR);
        
        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        categoryPanel.add(categoryLabel);

        JComboBox<String> categoryCombo = new JComboBox<>();
        categoryCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        Database.getCategories().forEach(categoryCombo::addItem);
        categoryPanel.add(categoryCombo);

        panel.add(categoryPanel, BorderLayout.NORTH);

        DefaultTableModel model = new DefaultTableModel(new Object[]{"Product", "Price"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
            
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 1 ? Double.class : String.class;
            }
        };

        updateProductTable(model, (String) categoryCombo.getSelectedItem());

        currentTable = createStyledTable(model);

        currentTable.getTableHeader().setForeground(Color.BLACK);
        currentTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        panel.add(new JScrollPane(currentTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(SECONDARY_COLOR);

        JButton addBtn = new JButton("ADD PRODUCT");
        styleButton(addBtn, ACCENT_COLOR, 14);
        addBtn.addActionListener(e -> showAddProductDialog((String) categoryCombo.getSelectedItem(), model));

        JButton removeBtn = new JButton("REMOVE SELECTED");
        styleButton(removeBtn, DANGER_COLOR, 14);
        removeBtn.addActionListener(e -> {
            int row = currentTable.getSelectedRow();
            if (row >= 0) {
                String name = (String) model.getValueAt(row, 0);
                double price = (Double) model.getValueAt(row, 1);
                String category = (String) categoryCombo.getSelectedItem();
                
                if (JOptionPane.showConfirmDialog(this, 
                    "Remove product '" + name + "'?", 
                    "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    Database.removeProduct(category, new Product(name, price));
                    model.removeRow(row);
                    JOptionPane.showMessageDialog(this, 
                        "Product removed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a product", "Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        categoryCombo.addActionListener(e -> 
            updateProductTable(model, (String) categoryCombo.getSelectedItem()));

        buttonPanel.add(addBtn);
        buttonPanel.add(removeBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        updateContent(panel);
    }

    private void showAllOrders() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(SECONDARY_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("ALL ORDERS", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        panel.add(title, BorderLayout.NORTH);

        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"Order ID", "Customer", "Date", "Items", "Total"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (String user : Database.getAllUsers()) {
            for (Order order : Database.getOrders(user)) {
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                
                StringBuilder itemsBuilder = new StringBuilder();
                for (Product p : order.getItems()) {
                    itemsBuilder.append(p.getName());
                    if (p.getQuantity() > 1) {
                        itemsBuilder.append(" (x").append(p.getQuantity()).append(")");
                    }
                    itemsBuilder.append(", ");
                }
                if (itemsBuilder.length() > 0) {
                    itemsBuilder.setLength(itemsBuilder.length() - 2);
                }
                
                model.addRow(new Object[]{
                    order.hashCode(),
                    order.getCustomerName(),
                    dateFormat.format(order.getOrderDate()),
                    itemsBuilder.toString(),
                    String.format("₹%.2f", order.getTotal())
                });
            }
        }

        currentTable = createStyledTable(model);

        currentTable.getTableHeader().setForeground(Color.BLACK);
        currentTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(new JScrollPane(currentTable), BorderLayout.CENTER);

        updateContent(panel);
    }

    private void showProductCatalog() {
        System.out.println("showProductCatalog() is called!");
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(SECONDARY_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("PRODUCT CATALOG", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        panel.add(title, BorderLayout.NORTH);

        JTabbedPane categoryTabs = new JTabbedPane(JTabbedPane.TOP, JTabbedPane.SCROLL_TAB_LAYOUT);
        categoryTabs.setBackground(SECONDARY_COLOR);
        categoryTabs.setFont(new Font("Segoe UI", Font.BOLD, 12));

        for (String category : Database.getCategories()) {
            System.out.println("Fetching products for category: " + category);
            JScrollPane scrollPane = createCategoryProductPanel(category);
            categoryTabs.addTab(category.toUpperCase(), scrollPane);
        }

        panel.add(categoryTabs, BorderLayout.CENTER);
        updateContent(panel);
    }

    private JScrollPane createCategoryProductPanel(String category) {

        System.out.println("Fetching products for category: " + category);

        List<Product> products = Database.getProducts(category);

        // Check if products are returned
        if (products == null || products.isEmpty()) {
            System.out.println("No products found for category: " + category);
        } else {
            System.out.println("Products found: " + products.size());
            // Print each product's name for debugging
            for (Product product : products) {
                System.out.println("Product: " + product.getName());
            }
        }

        JPanel productsPanel = new JPanel();
        productsPanel.setLayout(new BoxLayout(productsPanel, BoxLayout.Y_AXIS));
        productsPanel.setBackground(SECONDARY_COLOR);
        productsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel gridPanel = new JPanel(new GridLayout(0, 3, 15, 15));
        gridPanel.setBackground(SECONDARY_COLOR);
        // Set fixed size for the grid panel to maintain consistent layout
        gridPanel.setPreferredSize(new Dimension(800, 600));

        for (Product product : Database.getProducts(category)) {
            JPanel productCard = createProductCard(product);
            gridPanel.add(productCard);
        }

        productsPanel.add(gridPanel);

            // Add scroll pane
    JScrollPane scrollPane = new JScrollPane(productsPanel);
    scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    return scrollPane;
    }

    private JPanel createProductCard(Product product) {
        // Create main card panel with rounded corners and subtle shadow effect
        JPanel card = new JPanel();
        card.setName(product.getName());
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(300, 420));
        card.setMaximumSize(new Dimension(300, 420));
        card.setBackground(new Color(252, 252, 252));

        // Modern shadow border effect
        card.setBorder(new CompoundBorder(
                new EmptyBorder(4, 4, 8, 4), // Outer padding for shadow effect
                new CompoundBorder(
                        new SoftBevelBorder(SoftBevelBorder.RAISED,
                                new Color(240, 240, 240), new Color(220, 220, 220)),
                        new EmptyBorder(16, 16, 16, 16) // Inner content padding
                )
        ));

        // Improved image panel with subtle background
        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setBackground(new Color(248, 248, 250));
        imagePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        imagePanel.setMaximumSize(new Dimension(268, 160));
        imagePanel.setPreferredSize(new Dimension(268, 160));
        imagePanel.setBorder(BorderFactory.createLineBorder(new Color(240, 240, 245), 1, true));

        JLabel imageLabel = new JLabel("", JLabel.CENTER);
        try {
            ImageIcon originalIcon = new ImageIcon(product.getImageURL());
            Image img = originalIcon.getImage();
            // Scale image to fit panel while maintaining aspect ratio
            int originalWidth = originalIcon.getIconWidth();
            int originalHeight = originalIcon.getIconHeight();
            double ratio = (double) originalHeight / originalWidth;

            int targetWidth = 240;
            int targetHeight = (int) (targetWidth * ratio);
            if (targetHeight > 150) {
                targetHeight = 150;
                targetWidth = (int) (targetHeight / ratio);
            }

            Image scaledImg = img.getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaledImg));
        } catch (Exception e) {
            // Modern placeholder design
            imageLabel.setText("No Image Available");
            imageLabel.setFont(new Font("Segoe UI", Font.ITALIC, 13));
            imageLabel.setForeground(new Color(120, 120, 120));
        }

        imagePanel.add(imageLabel, BorderLayout.CENTER);

        // Create content panel for better organization
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(card.getBackground());
        contentPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Product name with truncation and tooltip
        JLabel nameLabel = new JLabel(truncateText(product.getName(), 28), JLabel.CENTER);
        nameLabel.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
        nameLabel.setForeground(new Color(40, 40, 50));
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameLabel.setToolTipText(product.getName());

        // Price with modern design
        JPanel pricePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 2, 0));
        pricePanel.setBackground(card.getBackground());
        pricePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel currencyLabel = new JLabel("₹", SwingConstants.CENTER);
        currencyLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        currencyLabel.setForeground(new Color(177, 39, 4));

        JLabel priceLabel = new JLabel(String.format("%,.2f", product.getPrice()), SwingConstants.CENTER);
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        priceLabel.setForeground(new Color(177, 39, 4));

        pricePanel.add(currencyLabel);
        pricePanel.add(priceLabel);

        // Rating panel with modern star styling
        JPanel ratingPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 2, 0));
        ratingPanel.setBackground(card.getBackground());
        ratingPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        double avgRating = product.getAverageRating();
        int fullStars = (int) avgRating;
        boolean hasHalfStar = (avgRating - fullStars) >= 0.5;

        // Add stars
        for (int i = 1; i <= 5; i++) {
            if (i <= fullStars) {
                ratingPanel.add(createStarLabel(true));
            } else if (i == fullStars + 1 && hasHalfStar) {
                ratingPanel.add(createHalfStarLabel());
            } else {
                ratingPanel.add(createStarLabel(false));
            }
        }

        // Rating value with modern styling
        JLabel ratingText = new JLabel(String.format("%.1f", avgRating));
        ratingText.setFont(new Font("Segoe UI", Font.BOLD, 14));
        ratingText.setForeground(new Color(0, 120, 212));
        ratingPanel.add(Box.createHorizontalStrut(6));
        ratingPanel.add(ratingText);

        // Review count with improved hover effect
        JLabel reviewCount = new JLabel(
                String.format("(%d %s)",
                        product.getReviews().size(),
                        product.getReviews().size() == 1 ? "rating" : "ratings"));
        reviewCount.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        reviewCount.setForeground(new Color(100, 100, 110));
        reviewCount.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        reviewCount.setAlignmentX(Component.CENTER_ALIGNMENT);
        Dimension fixedSize = new Dimension(100, reviewCount.getPreferredSize().height); // Adjust width as needed
        reviewCount.setPreferredSize(fixedSize);
        reviewCount.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                showProductReviews(product);
            }

//            public void mouseEntered(MouseEvent e) {
//                reviewCount.setForeground(new Color(0, 120, 212));
//                reviewCount.setText("<html><u>" + reviewCount.getText() + "</u></html>");
//            }
//
//            public void mouseExited(MouseEvent e) {
//                reviewCount.setForeground(new Color(100, 100, 110));
//                reviewCount.setText(reviewCount.getText().replaceAll("<html><u>|</u></html>", ""));
//            }
        });

        // Delivery badge with modern capsule design
        JPanel badgePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        badgePanel.setBackground(card.getBackground());
        badgePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel deliveryBadge = new JLabel("FREE Delivery", SwingConstants.CENTER);
        deliveryBadge.setFont(new Font("Segoe UI", Font.BOLD, 12));
        deliveryBadge.setForeground(new Color(255, 255, 255));
        deliveryBadge.setBackground(new Color(39, 174, 96));
        deliveryBadge.setOpaque(true);
        deliveryBadge.setBorder(BorderFactory.createEmptyBorder(4, 12, 4, 12));
        // Create rounded corners for the badge
        deliveryBadge.putClientProperty("JComponent.outline", "rounded");

        badgePanel.add(deliveryBadge);

        // Modern quantity selector with elegant styling
        JPanel qtyPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        qtyPanel.setBackground(card.getBackground());
        qtyPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel qtyLabel = new JLabel("Qty: ");
        qtyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        qtyLabel.setForeground(new Color(60, 60, 70));

        JComboBox<Integer> qtyCombo = new JComboBox<>();
        for (int i = 1; i <= 10; i++) qtyCombo.addItem(i);
        qtyCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        qtyCombo.setBackground(Color.WHITE);
        qtyCombo.setFocusable(false);
        qtyCombo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 190), 1, true),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        // Modern UI for dropdown
        qtyCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                                                          int index, boolean isSelected, boolean cellHasFocus) {
                Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (isSelected) {
                    setBackground(new Color(230, 240, 250));
                    setForeground(new Color(0, 90, 160));
                }
                setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 6));
                return c;
            }
        });

        qtyPanel.add(qtyLabel);
        qtyPanel.add(qtyCombo);

        // Button panel with modern layout
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBackground(card.getBackground());
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add to Cart button with modern styling and hover effect
        JButton addToCartBtn = createStyledButton("Add to Cart", new Color(255, 216, 20));
        addToCartBtn.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 14));
        addToCartBtn.setForeground(new Color(50, 50, 50));
        addToCartBtn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 90, 160), 1, true),
                BorderFactory.createEmptyBorder(8, 14, 8, 14)
        ));
        addToCartBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addToCartBtn.setFocusPainted(false);
        addToCartBtn.addActionListener(e -> {
            int qty = (Integer) qtyCombo.getSelectedItem();
            for (int i = 0; i < qty; i++) cart.add(product);
            showAddedToCartMessage(product.getName());
        });
        addToCartBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                addToCartBtn.setBackground(new Color(255, 226, 60));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                addToCartBtn.setBackground(new Color(255, 216, 20));
            }
        });

        // Buy Now button with modern styling and hover effect
        JButton buyNowBtn = createStyledButton("Buy Now", new Color(255, 154, 0));
        buyNowBtn.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 14));
        //buyNowBtn.setForeground(new Color(255, 255, 255));
        buyNowBtn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 90, 160), 1, true),
                BorderFactory.createEmptyBorder(8, 14, 8, 14)
        ));
        buyNowBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buyNowBtn.setFocusPainted(false);
        buyNowBtn.addActionListener(e -> {
            int qty = (Integer) qtyCombo.getSelectedItem();
            for (int i = 0; i < qty; i++) cart.add(product);
            showCheckoutDialog();
        });
        buyNowBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                buyNowBtn.setBackground(new Color(255, 164, 28));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                buyNowBtn.setBackground(new Color(255, 154, 0));
            }
        });

        buttonPanel.add(addToCartBtn);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        buttonPanel.add(buyNowBtn);

        // Add components to content panel with proper spacing
        contentPanel.add(Box.createRigidArea(new Dimension(0, 12)));
        contentPanel.add(nameLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        contentPanel.add(pricePanel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        contentPanel.add(ratingPanel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 2)));
        contentPanel.add(reviewCount);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        contentPanel.add(badgePanel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        contentPanel.add(qtyPanel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 14)));
        contentPanel.add(buttonPanel);
        contentPanel.add(Box.createVerticalGlue());

        // Add main components to card
        card.add(imagePanel);
        card.add(contentPanel);

        // Enhanced card hover effect with smooth transition
        card.putClientProperty("Transition.interpolator", "easeInOut");
        card.putClientProperty("Transition.duration", 150);
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBorder(new CompoundBorder(
                        new EmptyBorder(2, 2, 10, 2), // Adjusted shadow when hovered
                        new CompoundBorder(
                                new SoftBevelBorder(SoftBevelBorder.RAISED,
                                        new Color(232, 240, 252), new Color(190, 214, 248)),
                                new EmptyBorder(16, 16, 16, 16)
                        )
                ));
                card.setBackground(new Color(250, 252, 255));
                contentPanel.setBackground(card.getBackground());
                pricePanel.setBackground(card.getBackground());
                ratingPanel.setBackground(card.getBackground());
                badgePanel.setBackground(card.getBackground());
                qtyPanel.setBackground(card.getBackground());
                buttonPanel.setBackground(card.getBackground());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setBorder(new CompoundBorder(
                        new EmptyBorder(4, 4, 8, 4),
                        new CompoundBorder(
                                new SoftBevelBorder(SoftBevelBorder.RAISED,
                                        new Color(240, 240, 240), new Color(220, 220, 220)),
                                new EmptyBorder(16, 16, 16, 16)
                        )
                ));
                //card.setBackground(new Color(252, 252, 252));
                contentPanel.setBackground(card.getBackground());
                pricePanel.setBackground(card.getBackground());
                ratingPanel.setBackground(card.getBackground());
                badgePanel.setBackground(card.getBackground());
                qtyPanel.setBackground(card.getBackground());
                buttonPanel.setBackground(card.getBackground());
            }
        });

        return card;
    }

    // Helper method to create modern styled buttons
    private JButton createStyledButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBackground(backgroundColor);
        button.setMaximumSize(new Dimension(260, 40));
        button.setPreferredSize(new Dimension(260, 40));

        // Make button appear more modern with optional rounded corners
        // Note: The rounded corners effect might require a custom UI or look and feel
        button.putClientProperty("JButton.buttonType", "roundRect");

        return button;
    }

    // Helper method to truncate text
    private String truncateText(String text, int maxLength) {
        if (text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, maxLength - 3) + "...";
    }

    // Show a modern "Added to Cart" notification
    private void showAddedToCartMessage(String productName) {
        JDialog notification = new JDialog((Frame)null, "", false);
        notification.setUndecorated(true);
        notification.setSize(300, 80);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(39, 174, 96), 2),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        panel.setBackground(new Color(240, 255, 240));

        JLabel messageLabel = new JLabel(
                "<html><b>" + truncateText(productName, 20) + "</b> added to cart!</html>",
                new ImageIcon("icons/check.png"),
                JLabel.LEFT
        );
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageLabel.setForeground(new Color(39, 174, 96));

        panel.add(messageLabel, BorderLayout.CENTER);
        notification.add(panel);

        // Position the notification at the bottom right
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        notification.setLocation(
                screenSize.width - notification.getWidth() - 20,
                screenSize.height - notification.getHeight() - 50
        );

        notification.setVisible(true);

        // Auto close after 3 seconds
        new Timer(3000, e -> {
            notification.dispose();
        }).start();
    }
private JLabel createStarLabel(boolean filled) {
    BufferedImage img = new BufferedImage(20, 20, BufferedImage.TYPE_INT_ARGB);
    Graphics2D g2 = img.createGraphics();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    
    // Draw star shape
    int[] xPoints = {10, 13, 18, 14, 16, 10, 4, 6, 2, 7};
    int[] yPoints = {2, 8, 8, 12, 18, 14, 18, 12, 8, 8};
    
    if (filled) {
        g2.setColor(new Color(255, 164, 28)); // Gold color
    } else {
        g2.setColor(Color.LIGHT_GRAY);
    }
    
    g2.fillPolygon(xPoints, yPoints, 10);
    g2.dispose();
    
    return new JLabel(new ImageIcon(img));
}

    private JLabel createHalfStarLabel() {
        BufferedImage img = new BufferedImage(20, 20, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Original star points (same as full star)
        int[] xPoints = {10, 13, 18, 14, 16, 10, 4, 6, 2, 7};
        int[] yPoints = {2, 8, 8, 12, 18, 14, 18, 12, 8, 8};

        // First draw the full gold star
        g2.setColor(new Color(255, 164, 28));
        g2.fillPolygon(xPoints, yPoints, 10);

        // Create a clip for the right half
        Area clip = new Area(new Rectangle(10, 0, 10, 20));
        g2.setClip(clip);

        // Draw gray over the clipped area
        g2.setColor(Color.LIGHT_GRAY);
        g2.fillPolygon(xPoints, yPoints, 10);

        g2.dispose();
        return new JLabel(new ImageIcon(img));
    }

private void showProductReviews(Product product) {
    JDialog dialog = new JDialog(this, "Customer Reviews", true);
    dialog.setSize(500, 400);
    dialog.setLayout(new BorderLayout());

    // Header with average rating
    JPanel headerPanel = new JPanel(new BorderLayout());
    headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

    JLabel avgRatingLabel = new JLabel(String.format("Average Rating: %.1f out of 5", product.getAverageRating()));
    avgRatingLabel.setFont(new Font("Amazon Ember", Font.BOLD, 16));

    JPanel starPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
    int fullStars = (int) product.getAverageRating();
    boolean hasHalfStar = (product.getAverageRating() - fullStars) >= 0.5;

    for (int i = 0; i < fullStars; i++) starPanel.add(createStarLabel(true));
    if (hasHalfStar) starPanel.add(createHalfStarLabel());
    for (int i = fullStars + (hasHalfStar ? 1 : 0); i < 5; i++) starPanel.add(createStarLabel(false));

    headerPanel.add(avgRatingLabel, BorderLayout.NORTH);
    headerPanel.add(starPanel, BorderLayout.CENTER);

    // Reviews list
    JTextArea reviewsArea = new JTextArea();
    reviewsArea.setEditable(false);
    reviewsArea.setFont(new Font("Amazon Ember", Font.PLAIN, 12));

    StringBuilder sb = new StringBuilder();
    for (Review review : product.getReviews()) {
        sb.append(String.format("%s - %s\n",
            review.getUsername(),
            new SimpleDateFormat("MMMM d, yyyy").format(review.getReviewDate())));

        JPanel reviewStars = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        for (int i = 0; i < review.getRating(); i++) {
            reviewStars.add(createStarLabel(true));
        }
        for (int i = review.getRating(); i < 5; i++) {
            reviewStars.add(createStarLabel(false));
        }

        sb.append(String.format("Rating: %d/5\n%s\n\n",
            review.getRating(),
            review.getComment()));
    }

    if (product.getReviews().isEmpty()) {
        sb.append("No reviews yet. Be the first to review this product!");
    }

    reviewsArea.setText(sb.toString());

    // Add review panel
    JPanel addReviewPanel = new JPanel();
    addReviewPanel.setLayout(new BoxLayout(addReviewPanel, BoxLayout.Y_AXIS));
    addReviewPanel.setBorder(BorderFactory.createTitledBorder("Add Your Review"));

    JLabel yourRatingLabel = new JLabel("Your Rating:");
    JPanel ratingSelectPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    ButtonGroup ratingGroup = new ButtonGroup();
    JRadioButton[] stars = new JRadioButton[5];

    for (int i = 0; i < 5; i++) {
        stars[i] = new JRadioButton(String.valueOf(i + 1));
        stars[i].setActionCommand(String.valueOf(i + 1));
        ratingGroup.add(stars[i]);
        ratingSelectPanel.add(stars[i]);
    }

    JTextArea reviewText = new JTextArea(5, 40);
    reviewText.setLineWrap(true);
    reviewText.setWrapStyleWord(true);

    JButton submitBtn = new JButton("Submit Review");
    submitBtn.setBackground(new Color(255, 216, 20));
    submitBtn.addActionListener(e -> {
        if (ratingGroup.getSelection() == null) {
            JOptionPane.showMessageDialog(dialog, "Please select a rating");
            return;
        }

        int rating = Integer.parseInt(ratingGroup.getSelection().getActionCommand());
        String comment = reviewText.getText();

        // Add review to product
        product.addReview(new Review(username, rating, comment));
        Database.addReview(product, new Review(username, rating, comment));

        refreshProductCard(product); // Refresh the specific product card
        dialog.dispose();
        JOptionPane.showMessageDialog(this, "Thank you for your review!");
    });

    addReviewPanel.add(yourRatingLabel);
    addReviewPanel.add(ratingSelectPanel);
    addReviewPanel.add(new JScrollPane(reviewText));
    addReviewPanel.add(submitBtn);

    // Add components to dialog
    dialog.add(headerPanel, BorderLayout.NORTH);
    dialog.add(new JScrollPane(reviewsArea), BorderLayout.CENTER);
    dialog.add(addReviewPanel, BorderLayout.SOUTH);

    dialog.setLocationRelativeTo(this);
    dialog.setVisible(true);
}

    private void refreshProductCard(Product product) {
        Component[] components = getContentPane().getComponents();
        for (Component comp : components) {
            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                String panelName = panel.getName();
                // Check if the panel name matches the product name
                if (panelName != null && panelName.equals(product.getName())) {
                    // Rebuild the product card
                    panel.removeAll();
                    panel.add(createProductCard(product));
                    panel.revalidate();
                    panel.repaint();
                    return; // Exit after updating the correct card
                }
            }
        }
    }
private void refreshProductCatalog() {
    Component current = getContentPane().getComponent(1); // Get current content panel
    showProductCatalog(); // Recreate the catalog view
    revalidate();
    repaint();
}

private Icon createStarIcon(boolean filled) {
    BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
    Graphics2D g2 = img.createGraphics();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    
    if (filled) {
        g2.setColor(new Color(255, 164, 28)); // Gold
    } else {
        g2.setColor(Color.LIGHT_GRAY);
    }
    
    // Draw star polygon
    int[] xPoints = {8, 12, 4};
    int[] yPoints = {2, 14, 14};
    g2.fillPolygon(xPoints, yPoints, 3);
    g2.fillPolygon(new int[]{8, 15, 12}, new int[]{11, 5, 14}, 3);
    g2.fillPolygon(new int[]{8, 1, 4}, new int[]{11, 5, 14}, 3);
    
    g2.dispose();
    return new ImageIcon(img);
}

// New star icon methods with larger size (16x16)
private Image getLargerStarIcon(boolean filled) {
    BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
    Graphics2D g2 = img.createGraphics();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    
    if (filled) {
        g2.setColor(new Color(255, 215, 0)); // Gold color for filled stars
    } else {
        g2.setColor(new Color(200, 200, 200)); // Light gray for empty stars
    }
    
    int[] xPoints = {8, 12, 4};
    int[] yPoints = {2, 14, 14};
    g2.fillPolygon(xPoints, yPoints, 3);
    g2.fillPolygon(new int[]{8, 15, 12}, new int[]{11, 5, 14}, 3);
    g2.fillPolygon(new int[]{8, 1, 4}, new int[]{11, 5, 14}, 3);
    
    g2.dispose();
    return img;
}

private Image getLargerHalfStarIcon() {
    BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
    Graphics2D g2 = img.createGraphics();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    
    // Left half filled (gold)
    g2.setColor(new Color(255, 215, 0));
    g2.fillPolygon(new int[]{8, 1, 4}, new int[]{11, 5, 14}, 3);
    
    // Right half empty (light gray)
    g2.setColor(new Color(200, 200, 200));
    g2.fillPolygon(new int[]{8, 12, 4}, new int[]{2, 14, 14}, 3);
    g2.fillPolygon(new int[]{8, 15, 12}, new int[]{11, 5, 14}, 3);
    
    g2.dispose();
    return img;
}
 
    private void showCart() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(SECONDARY_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("YOUR CART", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        panel.add(title, BorderLayout.NORTH);

        if (cart.isEmpty()) {
            JLabel emptyLabel = new JLabel("Your cart is empty", JLabel.CENTER);
            emptyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            panel.add(emptyLabel, BorderLayout.CENTER);
            updateContent(panel);
            return;
        }

        Map<Product, Integer> cartCount = new HashMap<>();
        for (Product item : cart) {
            Product key = new Product(item.getName(), item.getPrice());
            cartCount.put(key, cartCount.getOrDefault(key, 0) + 1);
        }

        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"Product", "Price", "Quantity", ""}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3;
            }
            
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 1) return Double.class;
                if (columnIndex == 2) return Integer.class;
                return String.class;
            }
        };

        for (Map.Entry<Product, Integer> entry : cartCount.entrySet()) {
            Product p = entry.getKey();
            model.addRow(new Object[]{p.getName(), p.getPrice(), entry.getValue(), "REMOVE"});
        }

    currentTable = createStyledTable(model);

        currentTable.getTableHeader().setForeground(Color.BLACK);
        currentTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
    currentTable.getColumnModel().getColumn(3).setCellRenderer(new ButtonRenderer());
    currentTable.getColumnModel().getColumn(3).setCellEditor(new CartButtonEditor(new JCheckBox()));
    
    // Set column widths
    currentTable.getColumnModel().getColumn(0).setPreferredWidth(200); // Product
    currentTable.getColumnModel().getColumn(1).setPreferredWidth(100); // Price
    currentTable.getColumnModel().getColumn(2).setPreferredWidth(80);  // Quantity
    currentTable.getColumnModel().getColumn(3).setPreferredWidth(120); // Remove button

        currentTable.setDefaultRenderer(Double.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (value instanceof Double) {
                    setText(String.format("₹%.2f", value));
                }
                setHorizontalAlignment(SwingConstants.CENTER);
                return this;
            }
        });

        panel.add(new JScrollPane(currentTable), BorderLayout.CENTER);

        double total = cart.stream().mapToDouble(Product::getPrice).sum();
        JLabel totalLabel = new JLabel("Total: ₹" + String.format("%.2f", total), JLabel.RIGHT);
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton checkoutBtn = new JButton("PROCEED TO CHECKOUT");
        styleButton(checkoutBtn, ACCENT_COLOR, 14);
        checkoutBtn.addActionListener(e -> showCheckoutDialog());

        JPanel checkoutPanel = new JPanel(new BorderLayout());
        checkoutPanel.setBackground(SECONDARY_COLOR);
        totalLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
        checkoutPanel.add(totalLabel, BorderLayout.CENTER);
        checkoutPanel.add(checkoutBtn, BorderLayout.EAST);
        panel.add(checkoutPanel, BorderLayout.SOUTH);

        updateContent(panel);
    }

private void showOrderHistory() {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBackground(SECONDARY_COLOR);
    panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

    JLabel title = new JLabel("ORDER HISTORY", JLabel.CENTER);
    title.setFont(new Font("Segoe UI", Font.BOLD, 18));
    panel.add(title, BorderLayout.NORTH);

    DefaultTableModel model = new DefaultTableModel(
        new Object[]{"Order ID", "Date", "Item", "Price", "Quantity", "Subtotal", "Review"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return column == 6; // Only the Review button column is editable
        }
        
        @Override
        public Class<?> getColumnClass(int columnIndex) {
            if (columnIndex == 3 || columnIndex == 5) return Double.class;
            if (columnIndex == 4) return Integer.class;
            return String.class;
        }
    };

    List<Order> orders = Database.getOrders(username);
    if (orders.isEmpty()) {
        JLabel emptyLabel = new JLabel("No orders yet.", JLabel.CENTER);
        emptyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        panel.add(emptyLabel, BorderLayout.CENTER);
    } else {
        for (Order order : orders) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            List<Product> items = order.getItems();
            
            for (Product item : items) {
                model.addRow(new Object[]{
                    order.hashCode(),
                    dateFormat.format(order.getOrderDate()),
                    item.getName(),
                    item.getPrice(),
                    item.getQuantity(),
                    item.getPrice() * item.getQuantity(),
                    "REVIEW"  // Add the REVIEW button text
                });
            }
        }
        
        currentTable = createStyledTable(model);
        currentTable.getTableHeader().setForeground(Color.BLACK);
        currentTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        // Add the ButtonRenderer for the Review column
        currentTable.getColumnModel().getColumn(6).setCellRenderer(new ButtonRenderer());
        currentTable.getColumnModel().getColumn(6).setCellEditor(new ReviewButtonEditor(new JCheckBox()));
        
        currentTable.setDefaultRenderer(Double.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (value instanceof Double) {
                    setText(String.format("₹%.2f", value));
                    setHorizontalAlignment(JLabel.RIGHT);
                }
                return this;
            }
        });
        
        panel.add(new JScrollPane(currentTable), BorderLayout.CENTER);
    }

    updateContent(panel);
}
    
    private void updateContent(JPanel newContent) {
        if (currentContent != null) {
            remove(currentContent);
        }
        currentContent = newContent;
        add(currentContent, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

private JTable createStyledTable(DefaultTableModel model) {
    JTable table = new JTable(model) {
        @Override
        public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
            Component c = super.prepareRenderer(renderer, row, column);
            if (!isRowSelected(row)) {
                c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 248, 248));
            }
            if (c instanceof JLabel) {
                ((JLabel) c).setHorizontalAlignment(SwingConstants.CENTER);
            }
            // Make sure buttons are always visible
            if (c instanceof JButton) {
                c.setBackground(DANGER_COLOR);
                ((JButton)c).setBorderPainted(true);
            }
            return c;
        }
    };
            // Center align all columns
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
            for (int i = 0; i < table.getColumnCount(); i++) {
                table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
            }
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(40);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(200, 220, 255));
        
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(TEXT_LIGHT);
        header.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        
        return table;
    }

    private void updateProductTable(DefaultTableModel model, String category) {
        model.setRowCount(0);
        if (category != null) {
            Database.getProducts(category).forEach(p -> 
                model.addRow(new Object[]{p.getName(), p.getPrice()}));
        }
    }

    private void showAddProductDialog(String category, DefaultTableModel model) {
        JDialog dialog = new JDialog(this, "Add New Product", true);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(SECONDARY_COLOR);
        dialog.setSize(500, 450);
        dialog.setLocationRelativeTo(this);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(SECONDARY_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 5, 10, 5);

        // Name field
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel nameLabel = new JLabel("Product Name:");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(nameLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        JTextField nameField = new JTextField(20);
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(nameField, gbc);

        // Price field
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        JLabel priceLabel = new JLabel("Price (R):");
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(priceLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        JTextField priceField = new JTextField(20);
        priceField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(priceField, gbc);

        // Image selection
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        JLabel imageLabel = new JLabel("Product Image:");
        imageLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(imageLabel, gbc);

        gbc.gridx = 1;
        JPanel imagePanel = new JPanel(new BorderLayout(10, 0));
        imagePanel.setBackground(SECONDARY_COLOR);

        JTextField imagePathField = new JTextField(15);
        imagePathField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        imagePathField.setEditable(false);

        JButton browseButton = new JButton("Browse...");
        browseButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        browseButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileFilter(new FileNameExtensionFilter("Image files", "jpg", "jpeg", "png", "gif"));
            if (fileChooser.showOpenDialog(dialog) == JFileChooser.APPROVE_OPTION) {
                imagePathField.setText(fileChooser.getSelectedFile().getAbsolutePath());
            }
        });

        imagePanel.add(imagePathField, BorderLayout.CENTER);
        imagePanel.add(browseButton, BorderLayout.EAST);
        formPanel.add(imagePanel, gbc);

        // Image preview
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        JPanel previewPanel = new JPanel(new BorderLayout());
        previewPanel.setBackground(Color.WHITE);
        previewPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "Preview"));
        previewPanel.setPreferredSize(new Dimension(300, 150));

        JLabel previewLabel = new JLabel("No image selected", JLabel.CENTER);
        previewLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        previewPanel.add(previewLabel, BorderLayout.CENTER);

        // Update preview when path changes
        imagePathField.getDocument().addDocumentListener(new DocumentListener() {
            private void updatePreview() {
                String path = imagePathField.getText();
                if (!path.isEmpty()) {
                    try {
                        ImageIcon originalIcon = new ImageIcon(path);
                        Image img = originalIcon.getImage();
                        Image scaledImg = img.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                        previewLabel.setIcon(new ImageIcon(scaledImg));
                        previewLabel.setText("");
                    } catch (Exception ex) {
                        previewLabel.setIcon(null);
                        previewLabel.setText("Error loading image");
                    }
                } else {
                    previewLabel.setIcon(null);
                    previewLabel.setText("No image selected");
                }
            }

            @Override
            public void insertUpdate(DocumentEvent e) { updatePreview(); }
            @Override
            public void removeUpdate(DocumentEvent e) { updatePreview(); }
            @Override
            public void changedUpdate(DocumentEvent e) { updatePreview(); }
        });

        formPanel.add(previewPanel, gbc);

        dialog.add(formPanel, BorderLayout.CENTER);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(SECONDARY_COLOR);

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cancelButton.addActionListener(e -> dialog.dispose());

        JButton addButton = new JButton("Add Product");
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        addButton.setBackground(ACCENT_COLOR);
        addButton.setForeground(Color.BLACK);
        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                String imagePath = imagePathField.getText().trim();

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please enter a product name", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Save image to application directory
                String savedImagePath = "default_product.png"; // Default path
                if (!imagePath.isEmpty()) {
                    try {
                        // Create a directory for product images if it doesn't exist
                        File imagesDir = new File("product_images");
                        if (!imagesDir.exists()) {
                            imagesDir.mkdir();
                        }

                        // Copy selected image to application directory
                        File sourceFile = new File(imagePath);
                        String fileName = "product_" + System.currentTimeMillis() + "_" + sourceFile.getName();
                        File destFile = new File(imagesDir, fileName);

                        Files.copy(sourceFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                        savedImagePath = "product_images/" + fileName;
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(dialog,
                                "Error saving image: " + ex.getMessage(),
                                "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }

                // Create and add the product with image path
                Product product = new Product(name, price, savedImagePath);
                Database.addProduct(category, product);

                // Update table
                model.addRow(new Object[]{name, price});

                JOptionPane.showMessageDialog(dialog,
                        "Product added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog,
                        "Please enter a valid price", "Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        buttonPanel.add(cancelButton);
        buttonPanel.add(addButton);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    private void showCheckoutDialog() {
        JDialog dialog = new JDialog(this, "Checkout", true);
        dialog.setSize(500, 400);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(SECONDARY_COLOR);
        dialog.setResizable(false);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(SECONDARY_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 15, 30));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(nameLabel, gbc);

        JTextField nameField = new JTextField(25);
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        nameField.setText(username);
        gbc.gridx = 1;
        gbc.gridy = 0;
        formPanel.add(nameField, gbc);

        JLabel addressLabel = new JLabel("Shipping Address:");
        addressLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(addressLabel, gbc);

        JTextArea addressField = new JTextArea(3, 25);
        addressField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        addressField.setLineWrap(true);
        addressField.setWrapStyleWord(true);
        addressField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        gbc.gridx = 1;
        gbc.gridy = 1;
        formPanel.add(new JScrollPane(addressField), gbc);

        JLabel paymentLabel = new JLabel("Payment Method:");
        paymentLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(paymentLabel, gbc);

        JComboBox<String> paymentCombo = new JComboBox<>(new String[]{"Credit Card", "PayPal", "Bank Transfer", "Cash on Delivery"});
        paymentCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 2;
        formPanel.add(paymentCombo, gbc);

        dialog.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        buttonPanel.setBackground(SECONDARY_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 20));

        JButton cancelBtn = new JButton("CANCEL");
        styleButton(cancelBtn, DANGER_COLOR, 14);
        cancelBtn.addActionListener(e -> dialog.dispose());

        JButton confirmBtn = new JButton("CONFIRM ORDER");
        styleButton(confirmBtn, ACCENT_COLOR, 14);
        confirmBtn.addActionListener(e -> {
            if (nameField.getText().trim().isEmpty() || addressField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, 
                    "Please fill in all required fields", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Order order = new Order(
                nameField.getText().trim(),
                addressField.getText().trim(),
                (String) paymentCombo.getSelectedItem(),
                new ArrayList<>(cart)
            );

            Database.addOrder(username, order);
            cart.clear();
            
            JOptionPane.showMessageDialog(dialog, 
                "Order placed successfully!\nThank you for your purchase.", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
            dialog.dispose();
            showDefaultView();
        });

        buttonPanel.add(cancelBtn);
        buttonPanel.add(confirmBtn);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to logout?", 
            "Confirm Logout", JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            new LoginPage().setVisible(true);
            dispose();
        }
    }

private class ButtonRenderer extends JButton implements TableCellRenderer {
    public ButtonRenderer() {
        setOpaque(true);
        setForeground(Color.RED);
        setBorderPainted(true);
        setFocusPainted(false);
        setContentAreaFilled(true);
        setFont(new Font("Segoe UI", Font.BOLD, 12));
        setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
    }

    public Component getTableCellRendererComponent(JTable table, Object value,
        boolean isSelected, boolean hasFocus, int row, int column) {
        setText((value == null) ? "" : value.toString());
        
        if (getText().equals("REMOVE")) {
            setBackground(DANGER_COLOR);
            setForeground(Color.RED);
        } else if (getText().equals("ADD TO CART")) {
            setBackground(ACCENT_COLOR);
            setForeground(Color.WHITE);
        } else if (getText().equals("REVIEW")) {
            setBackground(PRIMARY_COLOR);
            setForeground(Color.black);
        }
        
        return this;
    }
}

    private class CartButtonEditor extends DefaultCellEditor {
    private JButton button;
    private String label;
    private boolean isPushed;
    private int editingRow;

    public CartButtonEditor(JCheckBox checkBox) {
        super(checkBox);
        button = new JButton();
        button.setOpaque(true);
        button.setForeground(Color.RED);
        button.setBorderPainted(true);
        button.setFocusPainted(false);
        button.setContentAreaFilled(true);
        button.addActionListener(e -> fireEditingStopped());
        setClickCountToStart(1);
    }

    public Component getTableCellEditorComponent(JTable table, Object value,
        boolean isSelected, int row, int column) {
        editingRow = row;
        label = (value == null) ? "" : value.toString();
        button.setText(label);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(DANGER_COLOR);
        button.setForeground(TEXT_LIGHT);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)));
        isPushed = true;
        return button;
    }

public Object getCellEditorValue() {
    if (isPushed) {
        String productName = (String) currentTable.getValueAt(editingRow, 0);
        double price = (Double) currentTable.getValueAt(editingRow, 1);
        int quantity = (Integer) currentTable.getValueAt(editingRow, 2);
        
        int confirm = JOptionPane.showConfirmDialog(
            DashboardPage.this,
            "Remove " + quantity + " " + productName + "(s) from cart?",
            "Confirm Removal",
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            // Remove all instances of this product
            cart.removeIf(p -> p.getName().equals(productName) && p.getPrice() == price);
            showCart();
        }
    }
    isPushed = false;
    return label;
}

    public boolean stopCellEditing() {
        isPushed = false;
        return super.stopCellEditing();
    }

    protected void fireEditingStopped() {
        super.fireEditingStopped();
    }
}
    
    private class ButtonEditor extends DefaultCellEditor {
        private String label;
        private JButton button;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            setClickCountToStart(1);
        }

        public Component getTableCellEditorComponent(JTable table, Object value,
            boolean isSelected, int row, int column) {
            label = (value == null) ? "" : value.toString();
            button = new JButton(label);
            button.setFont(new Font("Segoe UI", Font.BOLD, 12));
            button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
            
            if (label.equals("ADD TO CART")) {
                button.setBackground(ACCENT_COLOR);
                button.setForeground(TEXT_LIGHT);
                button.addActionListener(e -> {
                    String productName = (String) table.getValueAt(row, 0);
                    double price = (Double) table.getValueAt(row, 1);
                    cart.add(new Product(productName, price));
                    
                    JOptionPane.showMessageDialog(null, 
                        productName + " added to cart!", 
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    
                    fireEditingStopped();
                });
            }
            
            return button;
        }

        public Object getCellEditorValue() {
            return label;
        }
    }
    
    private class ReviewButtonEditor extends DefaultCellEditor {
    private JButton button;
    private String label;
    private boolean isPushed;
    private int editingRow;

    public ReviewButtonEditor(JCheckBox checkBox) {
        super(checkBox);
        button = new JButton();
        button.setOpaque(true);
        button.setBorderPainted(true);  // Make sure border is painted
        button.setFocusPainted(false);  // Remove focus painting
        button.setContentAreaFilled(true);  // Fill the button 
        button.addActionListener(e -> fireEditingStopped());
        setClickCountToStart(1);
    }

    public Component getTableCellEditorComponent(JTable table, Object value,
        boolean isSelected, int row, int column) {
        editingRow = row;
        label = (value == null) ? "" : value.toString();
        button.setText(label);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(PRIMARY_COLOR);
        button.setForeground(TEXT_LIGHT);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)));
        isPushed = true;
        return button;
    }

    public Object getCellEditorValue() {
        if (isPushed) {
            String productName = (String) currentTable.getValueAt(editingRow, 2);
            double price = (Double) currentTable.getValueAt(editingRow, 3);
            
            // Find the product in the database
            Product productToReview = null;
            for (String category : Database.getCategories()) {
                for (Product p : Database.getProducts(category)) {
                    if (p.getName().equals(productName) && p.getPrice() == price) {
                        productToReview = p;
                        break;
                    }
                }
                if (productToReview != null) break;
            }
            
            if (productToReview != null) {
                showProductReviews(productToReview);  // Use existing review dialog
            } else {
                JOptionPane.showMessageDialog(null, 
                    "Product not found in the current catalog.", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        isPushed = false;
        return label;
    }

    public boolean stopCellEditing() {
        isPushed = false;
        return super.stopCellEditing();
    }

    protected void fireEditingStopped() {
        super.fireEditingStopped();
    }
}
}

