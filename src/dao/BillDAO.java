package dao;

import model.WaterBill;
import model.EnergyBill;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillDAO {
    private Connection connection;

    public BillDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    // Water Bill Methods
    public boolean addWaterBill(WaterBill bill) {
        String query = "INSERT INTO water_bills (user_id, customer_name, address, meter_number, " +
                      "previous_reading, current_reading, consumption, rate_per_unit, total_amount, " +
                      "bill_date, due_date, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, bill.getUserId());
            stmt.setString(2, bill.getCustomerName());
            stmt.setString(3, bill.getAddress());
            stmt.setString(4, bill.getMeterNumber());
            stmt.setDouble(5, bill.getPreviousReading());
            stmt.setDouble(6, bill.getCurrentReading());
            stmt.setDouble(7, bill.getConsumption());
            stmt.setDouble(8, bill.getRatePerUnit());
            stmt.setDouble(9, bill.getTotalAmount());
            stmt.setDate(10, new java.sql.Date(bill.getBillDate().getTime()));
            stmt.setDate(11, new java.sql.Date(bill.getDueDate().getTime()));
            stmt.setString(12, bill.getStatus());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error adding water bill: " + e.getMessage());
            return false;
        }
    }

    public List<WaterBill> getWaterBills(String username) {
        List<WaterBill> bills = new ArrayList<>();
        String query = "SELECT w.* FROM water_bills w JOIN users u ON w.user_id = u.user_id WHERE u.username = ? ORDER BY w.bill_date DESC";
        
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                WaterBill bill = new WaterBill();
                bill.setBillId(rs.getInt("bill_id"));
                bill.setUserId(rs.getInt("user_id"));
                bill.setCustomerName(rs.getString("customer_name"));
                bill.setAddress(rs.getString("address"));
                bill.setMeterNumber(rs.getString("meter_number"));
                bill.setPreviousReading(rs.getDouble("previous_reading"));
                bill.setCurrentReading(rs.getDouble("current_reading"));
                bill.setConsumption(rs.getDouble("consumption"));
                bill.setRatePerUnit(rs.getDouble("rate_per_unit"));
                bill.setTotalAmount(rs.getDouble("total_amount"));
                bill.setBillDate(rs.getDate("bill_date"));
                bill.setDueDate(rs.getDate("due_date"));
                bill.setStatus(rs.getString("status"));
                bills.add(bill);
            }
        } catch (SQLException e) {
            System.out.println("Error getting water bills: " + e.getMessage());
        }
        return bills;
    }

    public List<WaterBill> getAllWaterBills() {
        List<WaterBill> bills = new ArrayList<>();
        String query = "SELECT * FROM water_bills ORDER BY bill_date DESC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                WaterBill bill = new WaterBill();
                bill.setBillId(rs.getInt("bill_id"));
                bill.setUserId(rs.getInt("user_id"));
                bill.setCustomerName(rs.getString("customer_name"));
                bill.setAddress(rs.getString("address"));
                bill.setMeterNumber(rs.getString("meter_number"));
                bill.setPreviousReading(rs.getDouble("previous_reading"));
                bill.setCurrentReading(rs.getDouble("current_reading"));
                bill.setConsumption(rs.getDouble("consumption"));
                bill.setRatePerUnit(rs.getDouble("rate_per_unit"));
                bill.setTotalAmount(rs.getDouble("total_amount"));
                bill.setBillDate(rs.getDate("bill_date"));
                bill.setDueDate(rs.getDate("due_date"));
                bill.setStatus(rs.getString("status"));
                bills.add(bill);
            }
        } catch (SQLException e) {
            System.out.println("Error getting all water bills: " + e.getMessage());
        }
        return bills;
    }

    public WaterBill getWaterBillById(int billId) {
        String query = "SELECT * FROM water_bills WHERE bill_id = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, billId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                WaterBill bill = new WaterBill();
                bill.setBillId(rs.getInt("bill_id"));
                bill.setUserId(rs.getInt("user_id"));
                bill.setCustomerName(rs.getString("customer_name"));
                bill.setAddress(rs.getString("address"));
                bill.setMeterNumber(rs.getString("meter_number"));
                bill.setPreviousReading(rs.getDouble("previous_reading"));
                bill.setCurrentReading(rs.getDouble("current_reading"));
                bill.setConsumption(rs.getDouble("consumption"));
                bill.setRatePerUnit(rs.getDouble("rate_per_unit"));
                bill.setTotalAmount(rs.getDouble("total_amount"));
                bill.setBillDate(rs.getDate("bill_date"));
                bill.setDueDate(rs.getDate("due_date"));
                bill.setStatus(rs.getString("status"));
                return bill;
            }
        } catch (SQLException e) {
            System.out.println("Error getting water bill by ID: " + e.getMessage());
        }
        return null;
    }

    // Energy Bill Methods (similar to water bill methods)
    public boolean addEnergyBill(EnergyBill bill) {
        String query = "INSERT INTO energy_bills (user_id, customer_name, address, meter_number, " +
                      "previous_reading, current_reading, consumption, rate_per_unit, total_amount, " +
                      "bill_date, due_date, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, bill.getUserId());
            stmt.setString(2, bill.getCustomerName());
            stmt.setString(3, bill.getAddress());
            stmt.setString(4, bill.getMeterNumber());
            stmt.setDouble(5, bill.getPreviousReading());
            stmt.setDouble(6, bill.getCurrentReading());
            stmt.setDouble(7, bill.getConsumption());
            stmt.setDouble(8, bill.getRatePerUnit());
            stmt.setDouble(9, bill.getTotalAmount());
            stmt.setDate(10, new java.sql.Date(bill.getBillDate().getTime()));
            stmt.setDate(11, new java.sql.Date(bill.getDueDate().getTime()));
            stmt.setString(12, bill.getStatus());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error adding energy bill: " + e.getMessage());
            return false;
        }
    }

    public List<EnergyBill> getEnergyBills(String username) {
        List<EnergyBill> bills = new ArrayList<>();
        String query = "SELECT e.* FROM energy_bills e JOIN users u ON e.user_id = u.user_id WHERE u.username = ? ORDER BY e.bill_date DESC";
        
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                EnergyBill bill = new EnergyBill();
                bill.setBillId(rs.getInt("bill_id"));
                bill.setUserId(rs.getInt("user_id"));
                bill.setCustomerName(rs.getString("customer_name"));
                bill.setAddress(rs.getString("address"));
                bill.setMeterNumber(rs.getString("meter_number"));
                bill.setPreviousReading(rs.getDouble("previous_reading"));
                bill.setCurrentReading(rs.getDouble("current_reading"));
                bill.setConsumption(rs.getDouble("consumption"));
                bill.setRatePerUnit(rs.getDouble("rate_per_unit"));
                bill.setTotalAmount(rs.getDouble("total_amount"));
                bill.setBillDate(rs.getDate("bill_date"));
                bill.setDueDate(rs.getDate("due_date"));
                bill.setStatus(rs.getString("status"));
                bills.add(bill);
            }
        } catch (SQLException e) {
            System.out.println("Error getting energy bills: " + e.getMessage());
        }
        return bills;
    }

    public List<EnergyBill> getAllEnergyBills() {
        List<EnergyBill> bills = new ArrayList<>();
        String query = "SELECT * FROM energy_bills ORDER BY bill_date DESC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                EnergyBill bill = new EnergyBill();
                bill.setBillId(rs.getInt("bill_id"));
                bill.setUserId(rs.getInt("user_id"));
                bill.setCustomerName(rs.getString("customer_name"));
                bill.setAddress(rs.getString("address"));
                bill.setMeterNumber(rs.getString("meter_number"));
                bill.setPreviousReading(rs.getDouble("previous_reading"));
                bill.setCurrentReading(rs.getDouble("current_reading"));
                bill.setConsumption(rs.getDouble("consumption"));
                bill.setRatePerUnit(rs.getDouble("rate_per_unit"));
                bill.setTotalAmount(rs.getDouble("total_amount"));
                bill.setBillDate(rs.getDate("bill_date"));
                bill.setDueDate(rs.getDate("due_date"));
                bill.setStatus(rs.getString("status"));
                bills.add(bill);
            }
        } catch (SQLException e) {
            System.out.println("Error getting all energy bills: " + e.getMessage());
        }
        return bills;
    }

    public boolean updateBillStatus(String billType, int billId, String status) {
        String query = "";
        if ("water".equals(billType)) {
            query = "UPDATE water_bills SET status = ? WHERE bill_id = ?";
        } else {
            query = "UPDATE energy_bills SET status = ? WHERE bill_id = ?";
        }
        
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, status);
            stmt.setInt(2, billId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating bill status: " + e.getMessage());
            return false;
        }
    }

    public double getBillAmount(String billType, int billId) {
        String query = "";
        if ("water".equals(billType)) {
            query = "SELECT total_amount FROM water_bills WHERE bill_id = ?";
        } else {
            query = "SELECT total_amount FROM energy_bills WHERE bill_id = ?";
        }
        
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, billId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getDouble("total_amount");
            }
        } catch (SQLException e) {
            System.out.println("Error getting bill amount: " + e.getMessage());
        }
        return 0.0;
    }

    public String getBillStatus(String billType, int billId) {
        String query = "";
        if ("water".equals(billType)) {
            query = "SELECT status FROM water_bills WHERE bill_id = ?";
        } else {
            query = "SELECT status FROM energy_bills WHERE bill_id = ?";
        }
        
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, billId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getString("status");
            }
        } catch (SQLException e) {
            System.out.println("Error getting bill status: " + e.getMessage());
        }
        return null;
    }
}