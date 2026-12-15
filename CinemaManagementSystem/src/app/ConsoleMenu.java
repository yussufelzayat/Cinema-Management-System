package app;

import java.util.*;
import java.io.*;
import model.*;
import service.MovieManager;
import service.ShowManager;
import service.BookingManager;
import service.TicketManager;
import service.ReviewManager;
import service.EmployeeManager;
import service.PromotionManager;

public class ConsoleMenu {

    public static Customer loginCustomer(Scanner input) {

    System.out.print("Enter email: ");
    String email = input.next();

    System.out.print("Enter password: ");
    String password = input.next();

    try {

        File file = new File("customers.txt");
        Scanner reader = new Scanner(file);

        while (reader.hasNextLine()) {

            String line = reader.nextLine();

            if (line.trim().isEmpty()) {
                continue;
            }

            String[] data = line.split(",");

            int id = Integer.parseInt(data[0]);
            String name = data[1];
            String savedEmail = data[2];
            String savedPassword = data[3];

            if (email.equals(savedEmail) && password.equals(savedPassword)) {

                reader.close();

                System.out.println("Login successful! Welcome " + name);

                return new Customer(id, name, savedEmail, savedPassword);
            }
        }

        reader.close();

        System.out.println("Incorrect email or password.");

    } catch (FileNotFoundException e) {

        System.out.println("Customers file not found.");
    }

    return null;
}

    public static Employee loginEmployee(Scanner input) {

    System.out.print("Enter email: ");
    String email = input.next();

    System.out.print("Enter password: ");
    String password = input.next();

    for (Employee employee : Main.employees) {

        if (email.equals(employee.getEmail())
                && password.equals(employee.getPassword())) {

            System.out.println("Login successful!");

            return employee;
        }
    }

    System.out.println("Incorrect email or password.");
    return null;
}

    public static void customerMenu(Scanner input, Customer customer) {

    int choice = 0;

    while (choice != 7) {

        System.out.println("\n======= CUSTOMER MENU =======");
        System.out.println("1. View Movies");
        System.out.println("2. View Shows");
        System.out.println("3. Book Ticket");
        System.out.println("4. View Bookings");
        System.out.println("5. Cancel Booking");
        System.out.println("6. Review Movie");
        System.out.println("7. Logout");
        System.out.print("Enter your choice: ");

        choice = input.nextInt();

        if (choice == 1) {
            MovieManager.viewMovies();
        }
        else if (choice == 2) {
            ShowManager.viewShows();
        }
        else if (choice == 3) {
            BookingManager.bookTicket(input);
        }
        else if (choice == 4) {
            BookingManager.viewBookings();
        }
        else if (choice == 5) {
            BookingManager.cancelBooking(input);
        }
        else if (choice == 6) {
            ReviewManager.addReview(input, customer);
        }
        else if (choice == 7) {
            System.out.println("Main menu...");
        }
        else {
            System.out.println("Invalid choice.");
        }
    }
}

    public static void employeeMenu(Scanner input) {

        int choice = 0;

        while (choice != 4) {

            System.out.println("\n======= EMPLOYEE ROLES =======");
            System.out.println("1. Admin");
            System.out.println("2. Manager");
            System.out.println("3. Cashier");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            if (choice == 1) {
                adminMenu(input);
            }
            else if (choice == 2) {
                managerMenu(input);
            }
            else if (choice == 3) {
                cashierMenu(input);
            }
            else if (choice != 4) {
                System.out.println("Invalid choice.");
            }
        }
    }

    public static void adminMenu(Scanner input) {

    int choice = 0;

    while (choice != 6) {

        System.out.println("\n======= ADMIN MENU =======");
        System.out.println("1. Add Movie");
        System.out.println("2. Update Movie");
        System.out.println("3. Delete Movie");
        System.out.println("4. Manage Shows");
        System.out.println("5. Search Movie");
        System.out.println("6. Logout");
        System.out.print("Enter your choice: ");

        choice = input.nextInt();

        if (choice == 1) {
            MovieManager.addMovie(input);
        }
        else if (choice == 2) {
            MovieManager.updateMovie(input);
        }
        else if (choice == 3) {
            MovieManager.deleteMovie(input);

        }
        else if (choice == 4) {
            ShowManager.manageShows(input);
        }
        else if (choice == 5) {
            MovieManager.searchMovie(input);
        }
    }
}

    public static void managerMenu(Scanner input) {

        int choice = 0;

        while (choice != 4) {

            System.out.println("\n======= MANAGER MENU =======");
            System.out.println("1. Manage Employees");
            System.out.println("2. View Sales Reports");
            System.out.println("3. Manage Promotions");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            if (choice == 1) {
                EmployeeManager.manageEmployees(input);
            }
            else if (choice == 2) {
                BookingManager.viewSalesReports();
            }
            else if (choice == 3) {
                PromotionManager.managePromotions(input);
            }
        }
    }

    public static void cashierMenu(Scanner input) {

    int choice = 0;

    while (choice != 3) {

        System.out.println("\n======= CASHIER MENU =======");
        System.out.println("1. Process Payment");
        System.out.println("2. Issue Ticket");
        System.out.println("3. Logout");
        System.out.print("Enter your choice: ");

        choice = input.nextInt();

        if (choice == 1) {
            BookingManager.processPayment(input);
        }
        else if (choice == 2) {
            TicketManager.issueTicket(input);
        }
    }
}
}
