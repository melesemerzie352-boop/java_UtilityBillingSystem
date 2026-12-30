
package model;
public class Payment {

    private int paymentId;
    private int customerId;
    private int billId;
    private double amount;
    private String paymentDate;

    public Payment(int paymentId, int customerId, int billId,
                   double amount, String paymentDate) {

        this.paymentId = paymentId;
        this.customerId = customerId;
        this.billId = billId;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    public void displayPayment() {
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Bill ID: " + billId);
        System.out.println("Amount: " + amount);
        System.out.println("Payment Date: " + paymentDate);
    }
    public int getCustomerId() {
    return customerId;
}

public int getBillId() {
    return billId;
}
}
