package model;
public abstract class Person {

    private String name;
    private int age;
    private String gender;
    private String contactNumber;

    public Person(String name, int age, String gender,
                  String contactNumber) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
    }

    public abstract void displayDetails();

    public abstract String getRole();

    public void updateContact(String contact) {
        this.contactNumber = contact;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getContactNumber() {
        return contactNumber;
    }
}