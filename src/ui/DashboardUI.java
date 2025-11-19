package ui;

import model.User;
import java.awt.*;
import java.awt.event.*;

public class DashboardUI extends Frame {
    private User currentUser;
    private Button waterBillBtn, energyBillBtn, viewBillsBtn, makePaymentBtn, logoutBtn;
    private TextArea infoArea;

    public DashboardUI(User user) {
        super("Dashboard - Bill Management System");
        this.currentUser = user;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());
        
        // Header
        Label headerLabel = new Label("Welcome, " + currentUser.getFullName() + " (" + currentUser.getUserType() + ")", Label.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headerLabel.setBackground(Color.LIGHT_GRAY);
        headerLabel.setForeground(Color.BLACK);

        // Button Panel
        Panel buttonPanel = new Panel(new GridLayout(2, 3, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        waterBillBtn = new Button("Generate Water Bill");
        energyBillBtn = new Button("Generate Energy Bill");
        viewBillsBtn = new Button("View Bills");
        makePaymentBtn = new Button("Make Payment");
        logoutBtn = new Button("Logout");
        
        // Style buttons
        styleButton(waterBillBtn);
        styleButton(energyBillBtn);
        styleButton(viewBillsBtn);
        styleButton(makePaymentBtn);
        logoutBtn.setBackground(Color.RED);
        logoutBtn.setForeground(Color.WHITE);

        buttonPanel.add(waterBillBtn);
        buttonPanel.add(energyBillBtn);
        buttonPanel.add(viewBillsBtn);
        buttonPanel.add(makePaymentBtn);
        buttonPanel.add(new Label()); // Empty space
        buttonPanel.add(logoutBtn);

        // Info Area
        infoArea = new TextArea(8, 50);
        infoArea.setEditable(false);
        infoArea.setBackground(Color.WHITE);
        updateInfoArea();

        // Add components
        add(headerLabel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(infoArea, BorderLayout.SOUTH);

        // Event listeners
        waterBillBtn.addActionListener(e -> {
            this.setVisible(false);
            new WaterBillUI(currentUser).setVisible(true);
        });
        
        energyBillBtn.addActionListener(e -> {
            this.setVisible(false);
            new EnergyBillUI(currentUser).setVisible(true);
        });
        
        viewBillsBtn.addActionListener(e -> {
            this.setVisible(false);
            new ViewBillsUI(currentUser).setVisible(true);
        });
        
        makePaymentBtn.addActionListener(e -> {
            this.setVisible(false);
            new PaymentUI(currentUser).setVisible(true);
        });
        
        logoutBtn.addActionListener(e -> logout());

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                logout();
            }
        });

        setSize(600, 400);
        setLocationRelativeTo(null);
    }

    private void styleButton(Button button) {
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
    }

    private void updateInfoArea() {
        StringBuilder info = new StringBuilder();
        info.append("=== SYSTEM INFORMATION ===\n");
        info.append("User: ").append(currentUser.getFullName()).append("\n");
        info.append("Role: ").append(currentUser.getUserType()).append("\n");
        info.append("Email: ").append(currentUser.getEmail()).append("\n");
        info.append("\nQuick Actions:\n");
        info.append("• Generate Water/Energy Bills\n");
        info.append("• View Bill History\n");
        info.append("• Make Payments\n");
        info.append("• Logout when done\n");
        
        infoArea.setText(info.toString());
    }

    private void logout() {
        this.dispose();
        new LoginUI().setVisible(true);
    }
}