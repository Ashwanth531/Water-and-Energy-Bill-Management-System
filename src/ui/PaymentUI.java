package ui;

import model.User;
import model.Payment;
import service.BillService;
import service.PaymentService;
import service.UserService;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;

public class PaymentUI extends Frame {
    private User currentUser;
    private BillService billService;
    private PaymentService paymentService;
    private UserService userService;
    
    private TextField billIdField, amountField;
    private Choice billTypeChoice, paymentMethodChoice;
    private Button processBtn, backBtn;

    public PaymentUI(User user) {
        super("Make Payment - Bill Management System");
        this.currentUser = user;
        this.billService = new BillService();
        this.paymentService = new PaymentService();
        this.userService = new UserService();
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Label titleLabel = new Label("Make Payment");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(Color.BLUE);

        // Initialize fields
        billIdField = new TextField(10);
        amountField = new TextField(10);
        
        billTypeChoice = new Choice();
        billTypeChoice.add("water");
        billTypeChoice.add("energy");
        
        paymentMethodChoice = new Choice();
        paymentMethodChoice.add("Credit Card");
        paymentMethodChoice.add("Debit Card");
        paymentMethodChoice.add("Net Banking");
        paymentMethodChoice.add("UPI");
        paymentMethodChoice.add("Cash");

        processBtn = new Button("Process Payment");
        backBtn = new Button("Back to Dashboard");

        // Layout
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(titleLabel, gbc);

        gbc.gridwidth = 1;
        addFormField("Bill ID:", billIdField, 1, gbc);
        addFormField("Bill Type:", billTypeChoice, 2, gbc);
        addFormField("Amount:", amountField, 3, gbc);
        addFormField("Payment Method:", paymentMethodChoice, 4, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        Panel buttonPanel = new Panel(new FlowLayout());
        buttonPanel.add(processBtn);
        buttonPanel.add(backBtn);
        add(buttonPanel, gbc);

        // Event listeners
        processBtn.addActionListener(e -> processPayment());
        backBtn.addActionListener(e -> goBack());

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                goBack();
            }
        });

        setSize(400, 300);
        setLocationRelativeTo(null);
    }

    private void addFormField(String label, Component field, int row, GridBagConstraints gbc) {
        gbc.gridx = 0; gbc.gridy = row;
        add(new Label(label), gbc);
        gbc.gridx = 1;
        add(field, gbc);
    }

    private void processPayment() {
        try {
            int billId = Integer.parseInt(billIdField.getText().trim());
            String billType = billTypeChoice.getSelectedItem();
            double amount = Double.parseDouble(amountField.getText().trim());
            String paymentMethod = paymentMethodChoice.getSelectedItem();

            // Validate bill exists and get details
            double billAmount = billService.getBillAmount(billType, billId);
            String billStatus = billService.getBillStatus(billType, billId);

            if (billAmount == 0.0) {
                showError("Payment Error", "Bill ID not found");
                return;
            }

            if ("paid".equals(billStatus)) {
                showError("Payment Error", "This bill is already paid");
                return;
            }

            if (Math.abs(amount - billAmount) > 0.01) {
                showError("Payment Error", 
                    String.format("Payment amount (Rs. %.2f) doesn't match bill amount (Rs. %.2f)", amount, billAmount));
                return;
            }

            // Create payment record
            Payment payment = new Payment();
            payment.setBillId(billId);
            payment.setBillType(billType);
            payment.setUserId(userService.getUserId(currentUser.getUsername()));
            payment.setAmount(amount);
            payment.setPaymentDate(new Date());
            payment.setPaymentMethod(paymentMethod);

            // Process payment
            if (paymentService.processPayment(payment) && 
                billService.processPayment(billType, billId)) {
                showMessage("Payment Successful", 
                    String.format("Payment of Rs. %.2f processed successfully for %s bill #%d", 
                    amount, billType, billId));
                clearFields();
            } else {
                showError("Payment Error", "Failed to process payment");
            }

        } catch (NumberFormatException e) {
            showError("Input Error", "Please enter valid bill ID and amount");
        } catch (Exception e) {
            showError("Payment Error", "Error processing payment: " + e.getMessage());
        }
    }

    private void clearFields() {
        billIdField.setText("");
        amountField.setText("");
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
        dialog.setSize(350, 100);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void showMessage(String title, String message) {
        showError(title, message);
    }
}