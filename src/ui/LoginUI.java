package ui;

import service.UserService;
import model.User;
import java.awt.*;
import java.awt.event.*;

public class LoginUI extends Frame {
    private TextField usernameField;
    private TextField passwordField;
    private Button loginButton;
    private UserService userService;

    public LoginUI() {
        super("Bill Management System - Login");
        userService = new UserService();
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        Label titleLabel = new Label("Water and Energy Bill Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setAlignment(Label.CENTER);

        // Form components
        Label userLabel = new Label("Username:");
        Label passLabel = new Label("Password:");
        
        usernameField = new TextField(20);
        passwordField = new TextField(20);
        passwordField.setEchoChar('*');
        
        loginButton = new Button("Login");
        loginButton.setBackground(Color.BLUE);
        loginButton.setForeground(Color.WHITE);

        // Layout
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        add(userLabel, gbc);
        
        gbc.gridx = 1;
        add(usernameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        add(passLabel, gbc);
        
        gbc.gridx = 1;
        add(passwordField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(loginButton, gbc);

        // Event listeners
        loginButton.addActionListener(e -> performLogin());
        
        passwordField.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    performLogin();
                }
            }
        });

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            showError("Login Error", "Please enter both username and password");
            return;
        }

        System.out.println("[LoginUI] Attempting login for user: '" + username + "'");
        User user = userService.login(username, password);
        if (user != null) {
            System.out.println("[LoginUI] Login successful for user: '" + username + "'");
            try {
                // Close login window and open dashboard on the EDT to avoid threading issues
                this.dispose();
                EventQueue.invokeLater(() -> {
                    try {
                        DashboardUI dashboard = new DashboardUI(user);
                        dashboard.setVisible(true);
                    } catch (Exception ex) {
                        System.out.println("[LoginUI] Error creating dashboard on EDT: " + ex.getMessage());
                        ex.printStackTrace();
                        showError("Application Error", "Unable to open dashboard. Check console for details.");
                    }
                });
            } catch (Exception ex) {
                System.out.println("[LoginUI] Error preparing dashboard: " + ex.getMessage());
                ex.printStackTrace();
                showError("Application Error", "Unable to open dashboard. Check console for details.");
            }
        } else {
            System.out.println("[LoginUI] Login failed for user: '" + username + "'");
            showError("Login Failed", "Invalid username or password");
        }
    }

    private void showError(String title, String message) {
        Dialog dialog = new Dialog(this, title, true);
        dialog.setLayout(new FlowLayout());
        dialog.add(new Label(message));
        Button ok = new Button("OK");
        ok.addActionListener(e -> dialog.setVisible(false));
        dialog.add(ok);
        dialog.setSize(300, 100);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
}