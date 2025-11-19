package service;

import dao.BillDAO;
import model.WaterBill;
import model.EnergyBill;
import java.util.List;
import java.util.Date;

public class BillService {
    private BillDAO billDAO;

    public BillService() {
        this.billDAO = new BillDAO();
    }

    public boolean addWaterBill(WaterBill bill) {
        return billDAO.addWaterBill(bill);
    }

    public boolean addEnergyBill(EnergyBill bill) {
        return billDAO.addEnergyBill(bill);
    }

    public List<WaterBill> getWaterBills(String username, boolean isAdmin) {
        if (isAdmin) {
            return billDAO.getAllWaterBills();
        } else {
            return billDAO.getWaterBills(username);
        }
    }

    public List<EnergyBill> getEnergyBills(String username, boolean isAdmin) {
        if (isAdmin) {
            return billDAO.getAllEnergyBills();
        } else {
            return billDAO.getEnergyBills(username);
        }
    }

    public boolean processPayment(String billType, int billId) {
        return billDAO.updateBillStatus(billType, billId, "paid");
    }

    public double calculateConsumption(double previousReading, double currentReading) {
        return currentReading - previousReading;
    }

    public double calculateAmount(double consumption, double rate) {
        return consumption * rate;
    }

    public double getBillAmount(String billType, int billId) {
        return billDAO.getBillAmount(billType, billId);
    }

    public String getBillStatus(String billType, int billId) {
        return billDAO.getBillStatus(billType, billId);
    }
}