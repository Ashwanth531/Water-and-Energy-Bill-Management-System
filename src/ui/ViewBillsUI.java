package ui;

import model.User;
import model.WaterBill;
import model.EnergyBill;
import service.BillService;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class ViewBillsUI extends Frame {
    private User currentUser;
    private BillService billService;
    
    private Choice billTypeChoice;
    private TextArea billsArea;
    private Button refreshBtn, backBtn;

    public ViewBillsUI(User user) {
        super("View Bills - Bill Management System");
        this.currentUser = user;
        this.billService = new BillService();
        initializeUI();
        loadBills();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());

        // Header
        Label headerLabel = new Label("View Bills", Label.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headerLabel.setBackground(Color.LIGHT_GRAY);

        // Control Panel
        Panel controlPanel = new Panel(new FlowLayout());
        controlPanel.add(new Label("Bill Type:"));
        
        billTypeChoice = new Choice();
        billTypeChoice.add("Water Bills");
        billTypeChoice.add("Energy Bills");
        billTypeChoice.add("All Bills");
        
        refreshBtn = new Button("Refresh");
        backBtn = new Button("Back to Dashboard");
        
        controlPanel.add(billTypeChoice);
        controlPanel.add(refreshBtn);
        controlPanel.add(backBtn);

        // Bills Display Area
        billsArea = new TextArea(20, 80);
        billsArea.setEditable(false);
        billsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        // Add components
        add(headerLabel, BorderLayout.NORTH);
        add(controlPanel, BorderLayout.CENTER);
        add(billsArea, BorderLayout.SOUTH);

        // Event listeners
        refreshBtn.addActionListener(e -> loadBills());
        backBtn.addActionListener(e -> goBack());
        billTypeChoice.addItemListener(e -> loadBills());

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                goBack();
            }
        });

        setSize(700, 500);
        setLocationRelativeTo(null);
    }

    private void loadBills() {
        StringBuilder sb = new StringBuilder();
        String selectedType = billTypeChoice.getSelectedItem();
        boolean isAdmin = "admin".equals(currentUser.getUserType());

        try {
            if ("Water Bills".equals(selectedType) || "All Bills".equals(selectedType)) {
                List<WaterBill> waterBills = billService.getWaterBills(currentUser.getUsername(), isAdmin);
                sb.append("=== WATER BILLS ===\n");
                sb.append(String.format("%-8s %-20s %-15s %-12s %-15s %-12s %-10s%n",
                    "Bill ID", "Customer", "Meter No", "Consumption", "Amount", "Due Date", "Status"));
                sb.append("-----------------------------------------------------------------------------\n");
                
                for (WaterBill bill : waterBills) {
                    sb.append(String.format("%-8d %-20s %-15s %-12.2f Rs. %-11.2f %-12s %-10s%n",
                        bill.getBillId(),
                        bill.getCustomerName().length() > 18 ? bill.getCustomerName().substring(0, 18) : bill.getCustomerName(),
                        bill.getMeterNumber(),
                        bill.getConsumption(),
                        bill.getTotalAmount(),
                        bill.getDueDate(),
                        bill.getStatus()
                    ));
                }
                sb.append("\n");
            }

            if ("Energy Bills".equals(selectedType) || "All Bills".equals(selectedType)) {
                List<EnergyBill> energyBills = billService.getEnergyBills(currentUser.getUsername(), isAdmin);
                sb.append("=== ENERGY BILLS ===\n");
                sb.append(String.format("%-8s %-20s %-15s %-12s %-15s %-12s %-10s%n",
                    "Bill ID", "Customer", "Meter No", "Consumption", "Amount", "Due Date", "Status"));
                sb.append("-----------------------------------------------------------------------------\n");
                
                for (EnergyBill bill : energyBills) {
                    sb.append(String.format("%-8d %-20s %-15s %-12.2f Rs. %-11.2f %-12s %-10s%n",
                        bill.getBillId(),
                        bill.getCustomerName().length() > 18 ? bill.getCustomerName().substring(0, 18) : bill.getCustomerName(),
                        bill.getMeterNumber(),
                        bill.getConsumption(),
                        bill.getTotalAmount(),
                        bill.getDueDate(),
                        bill.getStatus()
                    ));
                }
            }

            if (sb.length() == 0) {
                sb.append("No bills found for the selected criteria.");
            }

            billsArea.setText(sb.toString());
        } catch (Exception e) {
            billsArea.setText("Error loading bills: " + e.getMessage());
        }
    }

    private void goBack() {
        this.dispose();
        new DashboardUI(currentUser).setVisible(true);
    }
}