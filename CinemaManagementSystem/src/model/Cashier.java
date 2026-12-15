package model;

public class Cashier extends Employee {

    public Cashier(int userID, String name, String email, String password,
                   double salary, String hireDate) {

        super(userID, name, email, password, salary, hireDate);
    }

    @Override
    public String getRole() {
        return "Cashier";
    }

    public void processPayment() {

    }

    public void issueTicket() {

    }
}