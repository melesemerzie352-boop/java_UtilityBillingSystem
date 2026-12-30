
package model;
public class MonthlyElectricityRecord extends ElectricityRecord {

    public MonthlyElectricityRecord(int recordId, int customerId,
                                    double previousReading,
                                    double currentReading,
                                    String billingMonth) {

        super(recordId, customerId, previousReading,
              currentReading, billingMonth);
    }

    @Override
    public double calculateConsumption() {
        return getCurrentReading() - getPreviousReading();
    }

    @Override
    public void displayRecord() {
        System.out.println("Record ID: " + getRecordId());
        System.out.println("Customer ID: " + getCustomerId());
        System.out.println("Previous Reading: " + getPreviousReading());
        System.out.println("Current Reading: " + getCurrentReading());
        System.out.println("Billing Month: " + getBillingMonth());
        System.out.println("Consumption: " +
                           calculateConsumption() + " kWh");
    }
}
