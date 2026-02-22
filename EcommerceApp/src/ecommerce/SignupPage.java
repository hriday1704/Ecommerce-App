/**
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
**/

package ecommerce;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;

public class SignupPage extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;

    // Modern dark blue & white color scheme to match login page
    private static final Color PRIMARY_COLOR = new Color(25, 42, 86);       // Dark blue
    private static final Color SECONDARY_COLOR = new Color(47, 73, 138);    // Medium blue
    private static final Color ACCENT_COLOR = new Color(82, 153, 229);      // Bright blue
    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250); // Light gray
    private static final Color TEXT_COLOR = new Color(33, 37, 41);          // Dark gray
    private static final Color TEXT_LIGHT = new Color(255, 255, 255);       // White
    private static final Color INPUT_BG = new Color(255, 255, 255);         // White
    private static final Color ERROR_COLOR = new Color(220, 53, 69);        // Red

    public SignupPage() {
        setTitle("Premium E-Commerce | Sign Up");
        setSize(420, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setBackground(BACKGROUND_COLOR);

        // Set custom frame without default decorations for a modern look
        setUndecorated(true);

        // Create main panel with shadow border
        JPanel mainPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Paint gradient background
                GradientPaint gp = new GradientPaint(
                        0, 0, PRIMARY_COLOR,
                        0, getHeight(), SECONDARY_COLOR
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());

                g2d.dispose();
            }
        };

        // Create a content panel that sits on top of the gradient
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));

        // Add rounded corners to content panel
        contentPanel.setOpaque(false);

        // White card panel with shadow effect
        JPanel cardPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // White rounded rectangle for card background
                g2d.setColor(Color.WHITE);
                RoundRectangle2D roundedRectangle = new RoundRectangle2D.Float(
                        0, 0, getWidth()-1, getHeight()-1, 20, 20);
                g2d.fill(roundedRectangle);

                g2d.dispose();
            }
        };
        cardPanel.setOpaque(false);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Add title bar with close button
        JPanel titleBar = new JPanel(new BorderLayout());
        titleBar.setOpaque(false);
        titleBar.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));

        JLabel closeBtn = new JLabel("×");
        closeBtn.setFont(new Font("Arial", Font.BOLD, 24));
        closeBtn.setForeground(TEXT_COLOR);
        closeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                System.exit(0);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                closeBtn.setForeground(ERROR_COLOR);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                closeBtn.setForeground(TEXT_COLOR);
            }
        });

        // Add drag functionality
        JPanel dragPanel = new JPanel();
        dragPanel.setOpaque(false);

        // Enable window dragging
        MouseAdapter dragAdapter = new MouseAdapter() {
            private Point initialClick;

            @Override
            public void mousePressed(MouseEvent e) {
                initialClick = e.getPoint();
                getComponentAt(initialClick);
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                // Get location of Window
                int thisX = getLocation().x;
                int thisY = getLocation().y;

                // Determine how much the mouse moved since the initial click
                int xMoved = e.getX() - initialClick.x;
                int yMoved = e.getY() - initialClick.y;

                // Move window to this position
                setLocation(thisX + xMoved, thisY + yMoved);
            }
        };

        dragPanel.addMouseListener(dragAdapter);
        dragPanel.addMouseMotionListener(dragAdapter);
        titleBar.add(dragPanel, BorderLayout.CENTER);
        titleBar.add(closeBtn, BorderLayout.EAST);

        // Main content components
        cardPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        cardPanel.add(createFormPanel(), BorderLayout.CENTER);
        cardPanel.add(createButtonPanel(), BorderLayout.SOUTH);

        contentPanel.add(titleBar, BorderLayout.NORTH);
        contentPanel.add(cardPanel, BorderLayout.CENTER);

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Add everything to the frame
        add(mainPanel);

        // Make sure the frame has rounded corners
        setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setOpaque(false);

        // Create an icon panel with a circle shape
        JPanel iconPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Draw a circular background
                g2d.setColor(ACCENT_COLOR);
                int diameter = Math.min(getWidth(), getHeight()) - 10;
                int x = (getWidth() - diameter) / 2;
                int y = (getHeight() - diameter) / 2;
                g2d.fillOval(x, y, diameter, diameter);

                // Draw a user icon
                g2d.setColor(Color.WHITE);
                int iconSize = diameter / 2;

                // User head
                int headSize = iconSize / 2;
                int headX = x + (diameter - headSize) / 2;
                int headY = y + diameter / 4;
                g2d.fillOval(headX, headY, headSize, headSize);

                // User body
                int bodyWidth = iconSize / 2;
                int bodyHeight = iconSize / 2;
                int bodyX = x + (diameter - bodyWidth) / 2;
                int bodyY = y + diameter / 2 + headSize / 2;
                g2d.fillArc(bodyX, bodyY, bodyWidth, bodyHeight, 0, 180);

                g2d.dispose();
            }
        };
        iconPanel.setPreferredSize(new Dimension(80, 80));
        iconPanel.setOpaque(false);

        JPanel iconWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        iconWrapper.setOpaque(false);
        iconWrapper.add(iconPanel);

        JLabel logo = new JLabel("PREMIUM", JLabel.CENTER);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logo.setForeground(PRIMARY_COLOR);

        JLabel welcome = new JLabel("Create new account", JLabel.CENTER);
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        welcome.setForeground(new Color(TEXT_COLOR.getRed(), TEXT_COLOR.getGreen(), TEXT_COLOR.getBlue(), 180));

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setOpaque(false);
        textPanel.add(logo);
        textPanel.add(welcome);

        panel.add(iconWrapper, BorderLayout.NORTH);
        panel.add(textPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Username
        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblUsername.setForeground(TEXT_COLOR);
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(lblUsername, gbc);

        txtUsername = new JTextField();
        styleTextField(txtUsername, "Enter your username");
        gbc.gridy = 1;
        panel.add(txtUsername, gbc);

        // Space between fields
        gbc.gridy = 2;
        gbc.insets = new Insets(5, 0, 5, 0);
        panel.add(Box.createVerticalStrut(5), gbc);
        gbc.insets = new Insets(5, 0, 5, 0);

        // Password
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblPassword.setForeground(TEXT_COLOR);
        gbc.gridy = 3;
        panel.add(lblPassword, gbc);

        txtPassword = new JPasswordField();
        styleTextField(txtPassword, "Enter your password");
        gbc.gridy = 4;
        panel.add(txtPassword, gbc);

        // Space between fields
        gbc.gridy = 5;
        gbc.insets = new Insets(5, 0, 5, 0);
        panel.add(Box.createVerticalStrut(5), gbc);
        gbc.insets = new Insets(5, 0, 5, 0);

        // Confirm Password
        JLabel lblConfirmPassword = new JLabel("Confirm Password");
        lblConfirmPassword.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblConfirmPassword.setForeground(TEXT_COLOR);
        gbc.gridy = 6;
        panel.add(lblConfirmPassword, gbc);

        txtConfirmPassword = new JPasswordField();
        styleTextField(txtConfirmPassword, "Confirm your password");
        gbc.gridy = 7;
        panel.add(txtConfirmPassword, gbc);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 0, 15));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        // Sign Up button
        JButton btnSignup = new JButton("CREATE ACCOUNT");
        styleButton(btnSignup, PRIMARY_COLOR);
        btnSignup.addActionListener(this::handleSignup);

        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.add(btnSignup);
        panel.add(btnPanel);

        // Login option
        JPanel loginPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        loginPanel.setOpaque(false);

        JLabel lblLogin = new JLabel("Already have an account?");
        lblLogin.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblLogin.setForeground(TEXT_COLOR);

        JLabel lblLoginLink = new JLabel("Sign In");
        lblLoginLink.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblLoginLink.setForeground(ACCENT_COLOR);
        lblLoginLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        lblLoginLink.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new LoginPage().setVisible(true);
                dispose();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lblLoginLink.setText("<html><u>Sign In</u></html>");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lblLoginLink.setText("Sign In");
            }
        });

        loginPanel.add(lblLogin);
        loginPanel.add(Box.createHorizontalStrut(5));
        loginPanel.add(lblLoginLink);
        panel.add(loginPanel);

        return panel;
    }

    private void styleTextField(JTextField field, String placeholder) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(TEXT_COLOR);
        field.setBackground(INPUT_BG);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 0, 0, 30), 1, true),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        field.setPreferredSize(new Dimension(200, 40));

        // Add placeholder text
        if (field instanceof JPasswordField) {
            addPasswordPlaceholder((JPasswordField)field, placeholder);
        } else {
            field.setText(placeholder);
            field.setForeground(new Color(0, 0, 0, 100));
        }

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (!(field instanceof JPasswordField) && field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(TEXT_COLOR);
                }

                // Highlight field on focus
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(ACCENT_COLOR, 2, true),
                        BorderFactory.createEmptyBorder(11, 14, 11, 14)
                ));
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (!(field instanceof JPasswordField) && field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(new Color(0, 0, 0, 100));
                }

                // Return to normal border
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(0, 0, 0, 30), 1, true),
                        BorderFactory.createEmptyBorder(12, 15, 12, 15)
                ));
            }
        });
    }

    private void addPasswordPlaceholder(JPasswordField field, String placeholder) {
        field.setEchoChar((char)0);
        field.setText(placeholder);
        field.setForeground(new Color(0, 0, 0, 100));

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(field.getPassword()).equals(placeholder)) {
                    field.setText("");
                    field.setEchoChar('•');
                    field.setForeground(TEXT_COLOR);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getPassword().length == 0) {
                    field.setEchoChar((char)0);
                    field.setText(placeholder);
                    field.setForeground(new Color(0, 0, 0, 100));
                }
            }
        });
    }

    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(TEXT_LIGHT);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 45));

        // Remove border and keep only padding
        button.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));

        button.setContentAreaFilled(false);
        button.setOpaque(false);

        button.setUI(new BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                AbstractButton b = (AbstractButton) c;
                ButtonModel model = b.getModel();

                // Paint button background
                Color buttonColor = button.getBackground();
                if (model.isPressed()) {
                    buttonColor = buttonColor.darker();
                } else if (model.isRollover()) {
                    buttonColor = new Color(
                            Math.min(buttonColor.getRed() + 15, 255),
                            Math.min(buttonColor.getGreen() + 15, 255),
                            Math.min(buttonColor.getBlue() + 15, 255)
                    );
                }

                // Create gradient for button
                GradientPaint gp = new GradientPaint(
                        0, 0, buttonColor,
                        0, c.getHeight(), buttonColor.darker()
                );
                g2.setPaint(gp);

                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 10, 10);

                // Paint text manually to avoid default UI painting
                paintText(g2, button, button.getText());
                g2.dispose();
            }

            private void paintText(Graphics2D g2, JButton b, String text) {
                FontMetrics fm = g2.getFontMetrics();
                int textWidth = fm.stringWidth(text);
                int x = (b.getWidth() - textWidth) / 2;
                int y = (b.getHeight() - fm.getHeight()) / 2 + fm.getAscent();

                g2.setColor(b.getForeground());
                g2.drawString(text, x, y);
            }
        });

        // Add hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.repaint();
            }
        });
    }

    private void handleSignup(ActionEvent e) {
        // Clear placeholder text if it's still there
        if (txtUsername.getText().equals("Enter your username")) {
            txtUsername.setText("");
        }
        if (new String(txtPassword.getPassword()).equals("Enter your password")) {
            txtPassword.setText("");
        }
        if (new String(txtConfirmPassword.getPassword()).equals("Confirm your password")) {
            txtConfirmPassword.setText("");
        }

        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String confirmPassword = new String(txtConfirmPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            showError("Please fill in all fields");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showError("Passwords do not match");
            return;
        }

        if (Database.userExists(username)) {
            showError("Username already exists");
            return;
        }

        Database.addUser(username, password);
        JOptionPane.showMessageDialog(this,
                "Account created successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
        new LoginPage().setVisible(true);
        dispose();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this,
                message,
                "Sign Up Error",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> new SignupPage().setVisible(true));
    }
}