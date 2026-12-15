package model;

public class Manager extends Employee {

    public Manager(int userID, String name, String email, String password,
                   double salary, String hireDate) {

        super(userID, name, email, password, salary, hireDate);
    }

    @Override
    public String getRole() {
        return "Manager";
    }

    public void manageEmployees() {

    }

    public void viewSalesReports() {

    }

    public void managePromotions() {

    }
}