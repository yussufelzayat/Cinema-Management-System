
package model;

public class Employee extends User {

    private double salary;
    private String hireDate;

    public Employee(int userID, String name, String email, String password,
                    double salary, String hireDate) {

        super(userID, name, email, password);

        this.salary = salary;
        this.hireDate = hireDate;
    }

    public void viewSchedule() {

    }

    public double getSalary() {
        return salary;
    }

    public String getHireDate() {
        return hireDate;
    }

    @Override
    public String getRole() {
        return "Employee";
    }
}
