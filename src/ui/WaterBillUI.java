package ui;

import model.User;
import model.WaterBill;
import service.BillService;
import service.UserService;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;

public class WaterBillUI extends Frame {
    private User currentUser;
    private BillService billService;
    private UserService userService;
    
    private TextField customerNameField, addressField, meterNumberField;
    private TextField prevReadingField, currReadingField, rateField;
    private Button calculateBtn, saveBtn, backBtn;
    private Label consumptionLabel, amountLabel;

    public WaterBillUI(User user) {
        super("Generate Water Bill");
        this.currentUser = user;
        this.billService = new BillService();
        this.userService = new UserService();
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Label titleLabel = new Label("Water Bill Generation");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(Color.BLUE);

        // Initialize fields
        customerNameField = new TextField(25);
        addressField = new TextField(25);
        meterNumberField = new TextField(15);
        prevReadingField = new TextField(10);
        currReadingField = new TextField(10);
        rateField = new TextField(10);

        calculateBtn = new Button("Calculate");
        saveBtn = new Button("Save Bill");
        backBtn = new Button("Back");

    consumptionLabel = new Label("Consumption: 0.00 units");
    amountLabel = new Label("Total Amount: Rs. 0.00");

        // Layout
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(titleLabel, gbc);

        gbc.gridwidth = 1;
        addFormField("Customer Name:", customerNameField, 1, gbc);
        addFormField("Address:", addressField, 2, gbc);
        addFormField("Meter Number:", meterNumberField, 3, gbc);
        addFormField("Previous Reading:", prevReadingField, 4, gbc);
        addFormField("Current Reading:", currReadingField, 5, gbc);
        addFormField("Rate per Unit:", rateField, 6, gbc);

        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
        add(consumptionLabel, gbc);

        gbc.gridy = 8;
        add(amountLabel, gbc);

        gbc.gridy = 9;
        Panel buttonPanel = new Panel(new FlowLayout());
        buttonPanel.add(calculateBtn);
        buttonPanel.add(saveBtn);
        buttonPanel.add(backBtn);
        add(buttonPanel, gbc);

        // Event listeners
        calculateBtn.addActionListener(e -> calculateBill());
        saveBtn.addActionListener(e -> saveBill());
        backBtn.addActionListener(e -> goBack());

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                goBack();
            }
        });

        setSize(500, 400);
        setLocationRelativeTo(null);
    }

    private void addFormField(String label, Component field, int row, GridBagConstraints gbc) {
        gbc.gridx = 0; gbc.gridy = row;
        add(new Label(label), gbc);
        gbc.gridx = 1;
        add(field, gbc);
    }

    private void calculateBill() {
        try {
            double prev = Double.parseDouble(prevReadingField.getText());
            double curr = Double.parseDouble(currReadingField.getText());
            double rate = Double.parseDouble(rateField.getText());

            double consumption = billService.calculateConsumption(prev, curr);
            double amount = billService.calculateAmount(consumption, rate);

            consumptionLabel.setText("Consumption: " + String.format("%.2f", consumption) + " units");
            amountLabel.setText("Total Amount: Rs. " + String.format("%.2f", amount));
        } catch (NumberFormatException e) {
            showError("Input Error", "Please enter valid numbers for readings and rate");
        }
    }

    private void saveBill() {
        try {
            String customerName = customerNameField.getText().trim();
            String address = addressField.getText().trim();
            String meterNumber = meterNumberField.getText().trim();
            double prevReading = Double.parseDouble(prevReadingField.getText());
            double currReading = Double.parseDouble(currReadingField.getText());
            double rate = Double.parseDouble(rateField.getText());

            if (customerName.isEmpty() || address.isEmpty() || meterNumber.isEmpty()) {
                showError("Input Error", "Please fill all required fields");
                return;
            }

            double consumption = billService.calculateConsumption(prevReading, currReading);
            double totalAmount = billService.calculateAmount(consumption, rate);

            WaterBill bill = new WaterBill();
            bill.setUserId(userService.getUserId(currentUser.getUsername()));
            bill.setCustomerName(customerName);
            bill.setAddress(address);
            bill.setMeterNumber(meterNumber);
            bill.setPreviousReading(prevReading);
            bill.setCurrentReading(currReading);
            bill.setConsumption(consumption);
            bill.setRatePerUnit(rate);
            bill.setTotalAmount(totalAmount);
            bill.setBillDate(new Date());
            bill.setDueDate(new Date(System.currentTimeMillis() + 30L * 24 * 60 * 60 * 1000)); // 30 days later
            bill.setStatus("pending");

            if (billService.addWaterBill(bill)) {
                showMessage("Success", "Water bill saved successfully!");
                clearFields();
            } else {
                showError("Save Error", "Failed to save water bill");
            }
        } catch (NumberFormatException e) {
            showError("Input Error", "Please enter valid numbers for readings and rate");
        }
    }

    private void clearFields() {
        customerNameField.setText("");
        addressField.setText("");
        meterNumberField.setText("");
        prevReadingField.setText("");
        currReadingField.setText("");
        rateField.setText("");
        consumptionLabel.setText("Consumption: 0.00 units");
    amountLabel.setText("Total Amount: Rs. 0.00");
    }

    private void goBack() {
        this.dispose();
        new DashboardUI(currentUser).setVisible(true);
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

    private void showMessage(String title, String message) {
        showError(title, message); // Reuse the same method for success messages
    }
}