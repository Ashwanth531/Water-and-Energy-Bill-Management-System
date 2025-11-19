package service;

import dao.PaymentDAO;
import model.Payment;
import java.util.List;

public class PaymentService {
    private PaymentDAO paymentDAO;

    public PaymentService() {
        this.paymentDAO = new PaymentDAO();
    }

    public boolean processPayment(Payment payment) {
        return paymentDAO.addPayment(payment);
    }

    public List<Payment> getUserPayments(int userId) {
        return paymentDAO.getPaymentsByUser(userId);
    }
}