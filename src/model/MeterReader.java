package model;
public class MeterReader extends Person {

    private int employeeId;
    private String assignedArea;

    public MeterReader(String name, int age, String gender,
                       String contactNumber, int employeeId,
                       String assignedArea) {

        super(name, age, gender, contactNumber);

        this.employeeId = employeeId;
        this.assignedArea = assignedArea;
    }

    @Override
    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Contact: " + getContactNumber());
        System.out.println("Assigned Area: " + assignedArea);
    }

    @Override
    public String getRole() {
        return "Meter Reader";
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getAssignedArea() {
        return assignedArea;
    }
}
