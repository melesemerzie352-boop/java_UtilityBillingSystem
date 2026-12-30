package model;
public class UserAccount {

    private String username;
    private String password;
    private String role;
    private int userId;

    public UserAccount(String username, String password,
                       String role, int userId) {

        this.username = username;
        this.password = password;
        this.role = role;
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public int getUserId() {
        return userId;
    }
}


