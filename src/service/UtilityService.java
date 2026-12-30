package service;

import model.*;
import exception.InvalidElectricityReadingException;

import java.util.ArrayList;
import java.util.List;

public class UtilityService {

    private List<Person> people = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<MeterReader> meterReaders = new ArrayList<>();
    private List<MonthlyElectricityRecord> records = new ArrayList<>();
    private List<ElectricityBill> bills = new ArrayList<>();
    private List<Payment> payments = new ArrayList<>();

    public void addPerson(Person p) {
        people.add(p);

        if (p instanceof Customer) {
            customers.add((Customer) p);
        } else if (p instanceof MeterReader) {
            meterReaders.add((MeterReader) p);
        }

        System.out.println(p.getRole() + " added successfully.");
    }

    public Customer findCustomer(int customerId) {
        for (Customer customer : customers) {
            if (customer.getCustomerId() == customerId) {
                return customer;
            }
        }

        return null;
    }

    public void displayAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }

        for (Customer customer : customers) {
            customer.displayDetails();
            System.out.println("-------------------------");
        }
    }

    public void displayAllMeterReaders() {
        if (meterReaders.isEmpty()) {
            System.out.println("No meter readers registered.");
            return;
        }

        for (MeterReader reader : meterReaders) {
            reader.displayDetails();
            System.out.println("-------------------------");
        }
    }

    public void recordElectricityReading(int customerId,
                                         double previousReading,
                                         double currentReading,
                                         String billingMonth)
            throws InvalidElectricityReadingException {

        if (findCustomer(customerId) == null) {
            throw new IllegalArgumentException("Customer not found.");
        }

        if (previousReading < 0 || currentReading < 0) {
            throw new InvalidElectricityReadingException(
                "Meter readings cannot be negative."
            );
        }

        if (currentReading < previousReading) {
            throw new InvalidElectricityReadingException(
                "Current reading cannot be less than previous reading."
            );
        }

        int recordId = records.size() + 1;

        MonthlyElectricityRecord record =
            new MonthlyElectricityRecord(recordId, customerId,
                                         previousReading,
                                         currentReading,
                                         billingMonth);

        records.add(record);

        System.out.println("Electricity reading recorded successfully.");
    }

    public void displayAllRecords() {
        if (records.isEmpty()) {
            System.out.println("No electricity records found.");
            return;
        }

        for (MonthlyElectricityRecord record : records) {
            record.displayRecord();
            System.out.println("-------------------------");
        }
    }

   public void generateBill(int customerId) {

    Customer customer = findCustomer(customerId);

    if (customer == null) {
        System.out.println("Customer not found!");
        return;
    }

    MonthlyElectricityRecord latestRecord = null;

    for (MonthlyElectricityRecord record : records) {

        if (record.getCustomerId() == customerId) {
            latestRecord = record;
        }
    }

    if (latestRecord == null) {
        System.out.println("No electricity reading found!");
        return;
    }

    // Check whether this reading already has a bill.
    for (ElectricityBill bill : bills) {

        if (bill.getRecordId() == latestRecord.getRecordId()) {

            System.out.println(
                "A bill has already been generated for this reading!"
            );

            bill.printBill();
            return;
        }
    }

    // Generate a new bill.
    int billId = bills.size() + 1;

    ElectricityBill newBill = new ElectricityBill(
        billId,
        latestRecord.getRecordId(),
        customerId,
        latestRecord.calculateConsumption()
    );

    bills.add(newBill);

    System.out.println("Electricity bill generated successfully!");

    newBill.printBill();
}

    public ElectricityBill findBill(int billId) {
        for (ElectricityBill bill : bills) {
            if (bill.getBillId() == billId) {
                return bill;
            }
        }

        return null;
    }

    public void displayAllBills() {
        if (bills.isEmpty()) {
            System.out.println("No bills found.");
            return;
        }

        for (ElectricityBill bill : bills) {
            bill.printBill();
            System.out.println("-------------------------");
        }
    }

    public void makePayment(int billId, double amount,
                            String paymentDate) {

        ElectricityBill bill = findBill(billId);

        if (bill == null) {
            System.out.println("Bill not found.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Payment must be greater than zero.");
            return;
        }

        if (amount > bill.getBalance()) {
            System.out.println("Payment cannot exceed the remaining balance.");
            return;
        }

        bill.addPayment(amount);

        int paymentId = payments.size() + 1;

        Payment payment = new Payment(
            paymentId,
            bill.getCustomerId(),
            billId,
            amount,
            paymentDate
        );

        payments.add(payment);

        System.out.println("Payment recorded successfully.");
        System.out.println("Remaining Balance: " + bill.getBalance());
        System.out.println("Payment Status: " + bill.getPaymentStatus());
    }

    public void displayPaymentHistory() {
        if (payments.isEmpty()) {
            System.out.println("No payments found.");
            return;
        }

        for (Payment payment : payments) {
            payment.displayPayment();
            System.out.println("-------------------------");
        }
    }




    public void displayCustomerProfile(int customerId) {

    Customer customer = findCustomer(customerId);

    if (customer != null) {
        customer.displayDetails();
    } else {
        System.out.println("Customer not found!");
    }
}
public void displayCustomerBills(int customerId) {

    boolean found = false;

    for (ElectricityBill bill : bills) {

        if (bill.getCustomerId() == customerId) {

            bill.printBill();
            found = true;
        }
    }

    if (!found) {
        System.out.println("No electricity bills found.");
    }
}
public void displayCustomerRecords(int customerId) {

    boolean found = false;

    for (MonthlyElectricityRecord record : records) {

        if (record.getCustomerId() == customerId) {

            record.displayRecord();
            found = true;
        }
    }

    if (!found) {
        System.out.println("No electricity records found.");
    }
}
public void displayCustomerPaymentHistory(int customerId) {

    boolean found = false;

    for (Payment payment : payments) {

        if (payment.getCustomerId() == customerId) {

            payment.displayPayment();
            found = true;
        }
    }

    if (!found) {
        System.out.println("No payment history found.");
    }
}
public void makeCustomerPayment(int customerId, int billId,
                                double amount, String paymentDate) {

    ElectricityBill bill = findBill(billId);

    if (bill == null) {
        System.out.println("Bill not found!");
        return;
    }

    if (bill.getCustomerId() != customerId) {
        System.out.println("Access denied! This bill belongs to another customer.");
        return;
    }

    makePayment(billId, amount, paymentDate);
}

public void displayUnpaidCustomerBills(int customerId) {

    boolean found = false;

    for (ElectricityBill bill : bills) {

        if (bill.getCustomerId() == customerId
                && bill.getBalance() > 0) {

            bill.printBill();
            found = true;
        }
    }

    if (!found) {
        System.out.println("You have no unpaid bills.");
    }
}




}