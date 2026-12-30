package service;

import model.*;
import exception.InvalidElectricityReadingException;
import java.util.Scanner;

public class DashboardService {

public void showDashboard(UserAccount user,
                          Scanner input,
                          UtilityService utilityService,
                          LoginService loginService) {

        boolean running = true;

        while (running) {

            String role = user.getRole();

            if (role.equals("ADMIN")) {

                System.out.println("\n========== ADMIN DASHBOARD ==========");
                System.out.println("1. Add Customer");
                System.out.println("2. Add Meter Reader");
                System.out.println("3. Display All Customers");
                System.out.println("4. Record Electricity Reading");
                System.out.println("5. Display Electricity Records");
                System.out.println("6. Generate Electricity Bill");
                System.out.println("7. Display All Bills");
                System.out.println("8. View Payment History");
                System.out.println("9. Logout");

            } else if (role.equals("METER_READER")) {

                System.out.println("\n======= METER READER DASHBOARD =======");
                System.out.println("1. View Assigned Customers");
                System.out.println("2. Record Electricity Reading");
                System.out.println("3. View Reading History");
                System.out.println("4. Logout");

            } else if (role.equals("CUSTOMER")) {

                System.out.println("\n========== CUSTOMER DASHBOARD ==========");
                System.out.println("1. View My Profile");
                System.out.println("2. View My Electricity Bills");
                System.out.println("3. View My Electricity Consumption");
                System.out.println("4. Make Electricity Payment");
                System.out.println("5. View My Payment History");
                System.out.println("6. Logout");

            } else {

                System.out.println("Unknown user role.");
                return;
            }

            System.out.print("Enter your choice: ");
            String choice = input.nextLine();

            if ((role.equals("ADMIN") && choice.equals("9"))
                    || (role.equals("METER_READER") && choice.equals("4"))
                    || (role.equals("CUSTOMER") && choice.equals("6"))) {

                System.out.println("You have logged out successfully.");
                running = false;

            } else if (role.equals("ADMIN")) {

    switch (choice) {

    case "1":
    System.out.print("Enter customer name: ");
    String name = input.nextLine();

    System.out.print("Enter age: ");
   int age = getValidAge(input);
    System.out.print("Enter gender: ");
    String gender = input.nextLine();

    System.out.print("Enter contact number: ");
    String contact = input.nextLine();

    System.out.print("Enter customer ID: ");
    int customerId = Integer.parseInt(input.nextLine());

    System.out.print("Enter address: ");
    String address = input.nextLine();

    System.out.print("Enter meter number: ");
    String meterNumber = input.nextLine();

    // Create the customer object.
    Customer customer = new Customer(
        name, age, gender, contact,
        customerId, address, meterNumber
    );

    // Add the customer to the system.
    utilityService.addPerson(customer);

    // Ask for login information.
    System.out.print("Create username: ");
    String username = input.nextLine();

    System.out.print("Create password: ");
    String password = input.nextLine();

    // Create the customer's login account.
    loginService.registerCustomerAccount(
        username, password, customerId
    );

    break;

        case "2":
            System.out.println("\n--- ADD METER READER ---");

            System.out.print("Enter name: ");
            String readerName = input.nextLine();

            System.out.print("Enter age: ");
           int readerAge = getValidAge(input);

            System.out.print("Enter gender: ");
            String readerGender = input.nextLine();

            System.out.print("Enter contact number: ");
            String readerContact = input.nextLine();

            System.out.print("Enter employee ID: ");
            int employeeId = Integer.parseInt(input.nextLine());

            System.out.print("Enter assigned area: ");
            String assignedArea = input.nextLine();

            MeterReader reader = new MeterReader(
                readerName, readerAge, readerGender,
                readerContact, employeeId, assignedArea
            );

            utilityService.addPerson(reader);

            System.out.println("Meter reader added successfully!");
            break;

        case "3":
            utilityService.displayAllCustomers();
            break;

        case "4":
            System.out.println("\n--- RECORD ELECTRICITY READING ---");

            System.out.print("Enter customer ID: ");
            int readingCustomerId =
                Integer.parseInt(input.nextLine());

            System.out.print("Enter previous reading: ");
            double previousReading =
                Double.parseDouble(input.nextLine());

            System.out.print("Enter current reading: ");
            double currentReading =
                Double.parseDouble(input.nextLine());

            System.out.print("Enter billing month: ");
            String billingMonth = input.nextLine();

            try {
                utilityService.recordElectricityReading(
                    readingCustomerId,
                    previousReading,
                    currentReading,
                    billingMonth
                );

               
            } catch (InvalidElectricityReadingException e) {
                e.logError();
            }

            break;

        case "5":
            utilityService.displayAllRecords();
            break;

        case "6":
            System.out.print("Enter customer ID: ");
            int billCustomerId =
                Integer.parseInt(input.nextLine());

            utilityService.generateBill(billCustomerId);
            break;

        case "7":
            utilityService.displayAllBills();
            break;

        case "8":
            utilityService.displayPaymentHistory();
            break;

        default:
            System.out.println("Invalid Admin choice!");
    }
}

else if (role.equals("METER_READER")) {

    switch (choice) {

        case "1": {
            System.out.println("\n--- CUSTOMER LIST ---");

            utilityService.displayAllCustomers();

            break;
        }

        case "2": {
            System.out.println("\n--- RECORD ELECTRICITY READING ---");

            System.out.print("Enter customer ID: ");
            int customerId =
                Integer.parseInt(input.nextLine());

            System.out.print("Enter previous reading: ");
            double previousReading =
                Double.parseDouble(input.nextLine());

            System.out.print("Enter current reading: ");
            double currentReading =
                Double.parseDouble(input.nextLine());

            System.out.print("Enter billing month: ");
            String billingMonth = input.nextLine();

            try {

                utilityService.recordElectricityReading(
                    customerId,
                    previousReading,
                    currentReading,
                    billingMonth
                );

                System.out.println(
                  
                );

            } catch (InvalidElectricityReadingException e) {

                e.logError();
            }

            break;
        }

        case "3": {
            System.out.println("\n--- ELECTRICITY READING HISTORY ---");

            utilityService.displayAllRecords();

            break;
        }

        default:
            System.out.println("Invalid Meter Reader choice!");
    }
} 
else if (role.equals("CUSTOMER")) {

    int customerId = user.getUserId();

    switch (choice) {

        case "1":

            System.out.println("\n--- MY PROFILE ---");

            utilityService.displayCustomerProfile(customerId);

            break;

        case "2":

            System.out.println("\n--- MY ELECTRICITY BILLS ---");

            utilityService.displayCustomerBills(customerId);

            break;

        case "3":

            System.out.println("\n--- MY ELECTRICITY CONSUMPTION ---");

            utilityService.displayCustomerRecords(customerId);

            break;

        case "4":

            System.out.println("\n--- MAKE ELECTRICITY PAYMENT ---");
            utilityService.displayUnpaidCustomerBills(customerId);

            System.out.print("Enter Bill ID: ");
            int billId = Integer.parseInt(input.nextLine());

            System.out.print("Enter payment amount: ");
            double amount = Double.parseDouble(input.nextLine());

            String paymentDate =
                java.time.LocalDate.now().toString();

            utilityService.makeCustomerPayment(
                customerId,
                billId,
                amount,
                paymentDate
            );

            break;

        case "5":

            System.out.println("\n--- MY PAYMENT HISTORY ---");

            utilityService.displayCustomerPaymentHistory(customerId);

            break;

        default:

            System.out.println("Invalid Customer choice!");
    }
}
        }
    }
    private int getValidAge(Scanner input) {

    while (true) {

        System.out.print("Enter age: ");

        try {

            int age = Integer.parseInt(input.nextLine());

            if (age >= 0) {
                return age;
            }

            System.out.println(
                "Invalid age! Age cannot be negative."
            );

        } catch (NumberFormatException e) {

            System.out.println(
                "Invalid input! Please enter a valid number."
            );
        }
    }
}
}

