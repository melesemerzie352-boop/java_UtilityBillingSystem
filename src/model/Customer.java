package model;


public class Customer extends Person {

    private int customerId;
    private String address;
    private String meterNumber;
    private int assignedMeterReaderId;

    public Customer(String name, int age, String gender,
                    String contactNumber, int customerId,
                    String address, String meterNumber) {

        super(name, age, gender, contactNumber);

        this.customerId = customerId;
        this.address = address;
        this.meterNumber = meterNumber;
    }

    @Override
    public void displayDetails() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Contact: " + getContactNumber());
        System.out.println("Address: " + address);
        System.out.println("Meter Number: " + meterNumber);
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getAddress() {
        return address;
    }

    public String getMeterNumber() {
        return meterNumber;
    }



    public void setAssignedMeterReaderId(int readerId) {
    this.assignedMeterReaderId = readerId;
}

public int getAssignedMeterReaderId() {
    return assignedMeterReaderId;
}
}