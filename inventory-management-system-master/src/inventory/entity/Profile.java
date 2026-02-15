package inventory.entity;

import inventory.enums.UserRole;

import java.util.ArrayList;

public class Profile {
    private static int counter=1;
    private int userId;
    private String userName;
    private String email;
    private String password;
    private UserRole userRole;

    public Profile() {
    }

    public Profile(String userName, String email, String password, UserRole userRole) {
        this.userId = counter++;
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.userRole = userRole;
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        Profile.counter = counter;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserRole getUserRole() {
        return userRole;
    }

    public void setUserRole(UserRole userRole) {
        this.userRole = userRole;
    }
    public ArrayList<Order> orders=new ArrayList<>();

    public ArrayList<Order> getOrders() {
        return orders;
    }

    public void addOrder(Order order) {
        this.orders.add(order);
    }

    @Override
    public String toString() {
        return "Profile[" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", userRole=" + userRole +
                ']';
    }
}
