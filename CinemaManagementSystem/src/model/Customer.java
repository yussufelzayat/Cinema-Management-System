
package model;

public class Customer extends User {

    public Customer(int userID, String name, String email, String password) {
        super(userID, name, email, password);
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    public void bookTicket() {

    }

    public void viewBookings() {

    }
}
