
package app;

import model.UserAccount;
import service.LoginService;
import service.UtilityService;
import service.DashboardService;

import java.util.Scanner;

public class LoginServiceTest {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        LoginService loginService = new LoginService();
      UtilityService utilityService = new UtilityService();
        DashboardService dashboard = new DashboardService();

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println("     UTILITY BILLING SYSTEM(in 15 java classs");
            System.out.println("     use  the  following  principle becase  i have not  use  file reading");
            System.out.println("     first  of all login as an  admin (username:admin, password admin123) and  add atleast  1  customer ");
            System.out.println("     donot  forget to give  the  costomers  username and password it used ");
            System.out.println("     for login as a costomer");
            System.out.println("     for  login as  a meter reader use  username:reader1 ,password reader123");
            System.out.println("================================");
            System.out.println("1. Login");
            System.out.println("2. Exit");

            System.out.print("Enter your choice: ");
            String choice = input.nextLine();

            switch (choice) {

                case "1":

                    System.out.print("Enter username: ");
                    String username = input.nextLine();

                    System.out.print("Enter password: ");
                    String password = input.nextLine();

                    UserAccount user =
                        loginService.login(username, password);

                    if (user != null) {

                        System.out.println("\nLogin successful!");
                        System.out.println("Welcome, " + user.getRole());
 dashboard.showDashboard(
    user, input, utilityService, loginService
);

                    } else {

                        System.out.println(
                            "Invalid username or password!"
                        );
                    }

                    break;

                case "2":

                    System.out.println("Thank you for using the system.");
                    running = false;
                    break;

                default:

                    System.out.println("Invalid choice!");
            }
        }

        input.close();
    }
}
