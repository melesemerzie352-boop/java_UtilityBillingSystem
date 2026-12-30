
package app;

import model.*;
import service.UtilityService;
import exception.InvalidElectricityReadingException;

import java.time.LocalDate;
import java.util.Scanner;

public class UtilityBillingTest {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        UtilityService service = new UtilityService();

        int choice = 0;

        while (choice != 10) {

            System.out.println("\n===== UTILITY BILLING SYSTEM =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Meter Reader");
            System.out.println("3. Display All Customers");
            System.out.println("4. Record Electricity Reading");
            System.out.println("5. Display Electricity Records");
            System.out.println("6. Generate Electricity Bill");
            System.out.println("7. Display All Bills");
            System.out.println("8. Make Electricity Payment");
            System.out.println("9. Display Payment History");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");

            try {

                choice = Integer.parseInt(input.nextLine());

                switch (choice) {

                    case 1:

                        System.out.print("Enter name: ");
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

                        Customer customer = new Customer(
                            name, age, gender, contact,
                            customerId, address, meterNumber
                        );

                        service.addPerson(customer);

                        System.out.println("Customer added successfully!");

                        break;

                    case 2:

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

                        service.addPerson(reader);

                        System.out.println("Meter reader added successfully!");

                        break;

                    case 3:

                        service.displayAllCustomers();

                        break;

                    case 4:

                        System.out.print("Enter customer ID: ");
                        int readingCustomerId =
                            Integer.parseInt(input.nextLine());

                        System.out.print("Enter previous reading: ");
                        double previous =
                            Double.parseDouble(input.nextLine());

                        System.out.print("Enter current reading: ");
                        double current =
                            Double.parseDouble(input.nextLine());

                        System.out.print("Enter billing month: ");
                        String month = input.nextLine();

                        service.recordElectricityReading(
                            readingCustomerId, previous, current, month
                        );

                        break;

                    case 5:

                        service.displayAllRecords();

                        break;

                    case 6:

                        System.out.print("Enter customer ID: ");
                        int billCustomerId =
                            Integer.parseInt(input.nextLine());

                        service.generateBill(billCustomerId);

                        break;

                    case 7:

                        service.displayAllBills();

                        break;

                    case 8:

                        System.out.print("Enter bill ID: ");
                        int billId = Integer.parseInt(input.nextLine());

                        System.out.print("Enter payment amount: ");
                        double amount =
                            Double.parseDouble(input.nextLine());

                        String paymentDate = LocalDate.now().toString();

                        service.makePayment(
                            billId, amount, paymentDate
                        );

                        break;

                    case 9:

                        service.displayPaymentHistory();

                        break;

                    case 10:

                        System.out.println(
                            "Thank you for using the system."
                        );

                        break;

                    default:

                        System.out.println(
                            "Invalid choice. Try again."
                        );
                }

            } catch (InvalidElectricityReadingException e) {

                e.logError();

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
            }
        }

        input.close();
    }
    private static int getValidAge(Scanner input) {

    while (true) {

        System.out.print("Enter age: ");

        try {

            int age = Integer.parseInt(input.nextLine());

            if (age >= 0) {
                return age;
            }

            System.out.println("Age cannot be negative!");

        } catch (NumberFormatException e) {

            System.out.println("Please enter a valid number!");
        }
    }
}
}
