package service;

import java.util.*;
import model.*;
import app.Main;
import data.FileManager;

public class EmployeeManager {

    public static void manageEmployees(Scanner input) {

        int choice = 0;

        while (choice != 4) {

            System.out.println("\n======= MANAGE EMPLOYEES =======");
            System.out.println("1. View Employees");
            System.out.println("2. Add Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. Back");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            if (choice == 1) {
                viewEmployees();
            }
            else if (choice == 2) {
                addEmployee(input);
            }
            else if (choice == 3) {
                deleteEmployee(input);
            }
            else if (choice != 4) {
                System.out.println("Invalid choice.");
            }
        }
    }

    public static void viewEmployees() {

        System.out.println("\n======= EMPLOYEES =======");

        if (Main.employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee employee : Main.employees) {

            System.out.println("ID: " + employee.getUserID());
            System.out.println("Name: " + employee.getName());
            System.out.println("Email: " + employee.getEmail());
            System.out.println("-------------------------");
        }
    }

    public static void addEmployee(Scanner input) {

        System.out.println("\n======= ADD EMPLOYEE =======");

        System.out.println("1. Admin");
        System.out.println("2. Manager");
        System.out.println("3. Cashier");
        System.out.print("Choose employee type: ");

        int type = input.nextInt();

        System.out.print("Enter employee ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter email: ");
        String email = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter salary: ");
        double salary = input.nextDouble();
        input.nextLine();

        System.out.print("Enter hire date: ");
        String hireDate = input.nextLine();

        Employee employee;

        if (type == 1) {
            employee = new Admin(id, name, email, password, salary, hireDate);
        }
        else if (type == 2) {
            employee = new Manager(id, name, email, password, salary, hireDate);
        }
        else if (type == 3) {
            employee = new Cashier(id, name, email, password, salary, hireDate);
        }
        else {
            System.out.println("Invalid employee type.");
            return;
        }

        Main.employees.add(employee);
        FileManager.saveEmployees();

        System.out.println("Employee added successfully!");
    }

    public static void deleteEmployee(Scanner input) {

        System.out.print("\nEnter employee ID to delete: ");
        int id = input.nextInt();

        for (int i = 0; i < Main.employees.size(); i++) {

            if (Main.employees.get(i).getUserID() == id) {

                Main.employees.remove(i);
                FileManager.saveEmployees();

                System.out.println("Employee deleted successfully!");
                return;
            }
        }

        System.out.println("Employee not found.");
    }

    public static int nextEmployeeID() {

        int max = 0;

        for (Employee employee : Main.employees) {
            if (employee.getUserID() > max) {
                max = employee.getUserID();
            }
        }

        return max + 1;
    }

    public static boolean emailExists(String email) {

        for (Employee employee : Main.employees) {
            if (employee.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }

        return false;
    }

    public static Employee addEmployee(String type, String name, String email,
            String password, double salary, String hireDate) {

        int id = nextEmployeeID();
        Employee employee;

        if (type.equals("Admin")) {
            employee = new Admin(id, name, email, password, salary, hireDate);
        }
        else if (type.equals("Manager")) {
            employee = new Manager(id, name, email, password, salary, hireDate);
        }
        else {
            employee = new Cashier(id, name, email, password, salary, hireDate);
        }

        Main.employees.add(employee);
        FileManager.saveEmployees();

        return employee;
    }

    public static boolean deleteEmployee(int id) {

        for (int i = 0; i < Main.employees.size(); i++) {

            if (Main.employees.get(i).getUserID() == id) {

                Main.employees.remove(i);
                FileManager.saveEmployees();

                return true;
            }
        }

        return false;
    }

    public static String employeeLabel(Employee employee) {
        return employee.getUserID() + " - " + employee.getName()
             + " (" + employee.getRole() + ")";
    }

    public static String getEmployeesText() {

        if (Main.employees.isEmpty()) {
            return "No employees found.";
        }

        String text = "";

        for (Employee employee : Main.employees) {
            text += "ID: " + employee.getUserID() + "\n"
                  + "Name: " + employee.getName() + "\n"
                  + "Email: " + employee.getEmail() + "\n"
                  + "Role: " + employee.getRole() + "\n"
                  + "Salary: " + employee.getSalary() + "\n"
                  + "Hire Date: " + employee.getHireDate() + "\n"
                  + "-------------------------\n";
        }

        return text;
    }
}
