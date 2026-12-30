package service;

import model.UserAccount;
import java.util.ArrayList;
import java.util.List;
public class LoginService {

    private List<UserAccount> accounts;

    public LoginService() {

        accounts = new ArrayList<>();

        accounts.add(new UserAccount(
            "admin", "admin123", "ADMIN", 1
        ));

        accounts.add(new UserAccount(
            "reader1", "reader123", "METER_READER", 2
        ));

        accounts.add(new UserAccount(
    "customer1", "customer123", "CUSTOMER", 101
));
    }

    public UserAccount login(String username, String password) {

        for (UserAccount account : accounts) {

            if (account.getUsername().equals(username)
                    && account.getPassword().equals(password)) {

                return account;
            }
        }

        return null;
 }


 public boolean registerCustomerAccount(String username,
                                       String password,
                                       int customerId) {

    // Check whether the username already exists.
    for (UserAccount account : accounts) {

        if (account.getUsername().equals(username)) {
            System.out.println("Username already exists!");
            return false;
        }
    }

    // Create a new customer account.
    UserAccount newAccount = new UserAccount(
        username,
        password,
        "CUSTOMER",
        customerId
    );

    // Store the new account.
    accounts.add(newAccount);

    System.out.println("Customer account created successfully!");

    return true;
}
}
