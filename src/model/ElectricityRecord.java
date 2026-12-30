package model;

public abstract class ElectricityRecord {

    private int recordId;
    private int customerId;
    private double previousReading;
    private double currentReading;
    private String billingMonth;

    public ElectricityRecord(int recordId, int customerId,
                             double previousReading,
                             double currentReading,
                             String billingMonth) {

        this.recordId = recordId;
        this.customerId = customerId;
        this.previousReading = previousReading;
        this.currentReading = currentReading;
        this.billingMonth = billingMonth;
    }

    public abstract double calculateConsumption();

    public abstract void displayRecord();

    public int getRecordId() {
        return recordId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public double getPreviousReading() {
        return previousReading;
    }

    public double getCurrentReading() {
        return currentReading;
    }

    public String getBillingMonth() {
        return billingMonth;
    }
}

