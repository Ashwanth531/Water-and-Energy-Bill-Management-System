package test;

import dao.*;
import model.*;

public class DatabaseTest {
    public static void main(String[] args) {
        // Test database connection
        try {
            System.out.println("Testing database connection...");
            DatabaseConnection.getConnection();
            
            // Test UserDAO
            UserDAO userDAO = new UserDAO();
            User adminUser = userDAO.authenticateUser("admin", "admin123");
            if (adminUser != null) {
                System.out.println("Successfully connected and authenticated admin user!");
                System.out.println("User details:");
                System.out.println("Username: " + adminUser.getUsername());
                System.out.println("Full Name: " + adminUser.getFullName());
                System.out.println("User Type: " + adminUser.getUserType());
            } else {
                System.out.println("Failed to authenticate admin user!");
            }
            
            // Test BillDAO
            BillDAO billDAO = new BillDAO();
            WaterBill waterBill = billDAO.getWaterBillById(1);
            if (waterBill != null) {
                System.out.println("\nSuccessfully retrieved water bill!");
                System.out.println("Bill details:");
                System.out.println("Customer: " + waterBill.getCustomerName());
                System.out.println("Amount: $" + waterBill.getTotalAmount());
                System.out.println("Status: " + waterBill.getStatus());
            } else {
                System.out.println("Failed to retrieve water bill!");
            }
            
            // Clean up
            DatabaseConnection.closeConnection();
            System.out.println("\nDatabase connection test completed.");
            
        } catch (Exception e) {
            System.out.println("Test failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}