


package model;

import rules.BillingRules;
public class ElectricityBill implements BillingRules {

    private int billId;
    private int customerId;
    private double consumption;
    private int recordId;
    private double totalAmount;
    private double amountPaid;
    private String paymentStatus;
    

 public ElectricityBill(int billId, int recordId,
                       int customerId, double consumption) {

    this.billId = billId;
    this.recordId = recordId;
    this.customerId = customerId;
    this.consumption = consumption;

    this.amountPaid = 0.0;
    this.paymentStatus = "UNPAID";

    this.totalAmount = calculateBill();
}

    @Override
    public double calculateBill() {
        return (consumption * PRICE_PER_UNIT) + SERVICE_CHARGE;
    }

    @Override
    public void printBill() {
        System.out.println("Bill ID: " + billId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Consumption: " + consumption + " kWh");
        System.out.println("Price per Unit: " + PRICE_PER_UNIT);
        System.out.println("Service Charge: " + SERVICE_CHARGE);
        System.out.println("Total Amount: " + totalAmount);
        System.out.println("Amount Paid: " + amountPaid);
        System.out.println("Remaining Balance: " + getBalance());
        System.out.println("Payment Status: " + paymentStatus);
    }

    public void addPayment(double amount) {
        amountPaid = amountPaid + amount;

        if (amountPaid >= totalAmount) {
            paymentStatus = "PAID";
        } else {
            paymentStatus = "PARTIALLY PAID";
        }
    }

    public double getBalance() {
        return totalAmount - amountPaid;
    }

    public int getBillId() {
        return billId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }
    public int getRecordId() {
    return recordId;
}
}
