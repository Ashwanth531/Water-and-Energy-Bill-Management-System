package dao;

import model.Payment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {
    private Connection connection;

    public PaymentDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public boolean addPayment(Payment payment) {
        String query = "INSERT INTO payments (bill_id, bill_type, user_id, amount, payment_date, payment_method) " +
                      "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, payment.getBillId());
            stmt.setString(2, payment.getBillType());
            stmt.setInt(3, payment.getUserId());
            stmt.setDouble(4, payment.getAmount());
            stmt.setDate(5, new java.sql.Date(payment.getPaymentDate().getTime()));
            stmt.setString(6, payment.getPaymentMethod());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error adding payment: " + e.getMessage());
            return false;
        }
    }

    public List<Payment> getPaymentsByUser(int userId) {
        List<Payment> payments = new ArrayList<>();
        String query = "SELECT * FROM payments WHERE user_id = ? ORDER BY payment_date DESC";
        
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Payment payment = new Payment();
                payment.setPaymentId(rs.getInt("payment_id"));
                payment.setBillId(rs.getInt("bill_id"));
                payment.setBillType(rs.getString("bill_type"));
                payment.setUserId(rs.getInt("user_id"));
                payment.setAmount(rs.getDouble("amount"));
                payment.setPaymentDate(rs.getDate("payment_date"));
                payment.setPaymentMethod(rs.getString("payment_method"));
                payment.setTransactionId(rs.getString("transaction_id"));
                payments.add(payment);
            }
        } catch (SQLException e) {
            System.out.println("Error getting payments: " + e.getMessage());
        }
        return payments;
    }
}