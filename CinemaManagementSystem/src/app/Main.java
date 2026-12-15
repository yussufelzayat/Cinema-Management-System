package app;

import java.util.*;
import java.io.*;
import model.*;
import data.FileManager;

public class Main {

    public static ArrayList<Booking> bookings = new ArrayList<>();
    public static ArrayList<Payment> payments = new ArrayList<>();
    public static ArrayList<Ticket> tickets = new ArrayList<>();
    public static ArrayList<Movie> movies = new ArrayList<>();
    public static ArrayList<Show> shows = new ArrayList<>();
    public static ArrayList<Review> reviews = new ArrayList<>();
    public static ArrayList<Employee> employees = new ArrayList<>();
    public static ArrayList<Promotion> promotions = new ArrayList<>();
    public static ArrayList<Seat> seats = new ArrayList<>();
    public static ArrayList<Invoice> invoices = new ArrayList<>();
    public static MovieCatalog movieCatalog = new MovieCatalog();

    public static void loadAllData() {

        FileManager.migrateMoviesFromText();
        FileManager.migrateEmployeesFromText();
        FileManager.migrateBookingsFromText();
        FileManager.migratePaymentsFromText();
        FileManager.migrateTicketsFromText();
        FileManager.migratePromotionsFromText();
        FileManager.migrateShowsFromText();
        FileManager.migrateSeatsFromText();
        FileManager.migrateInvoicesFromText();

        FileManager.loadMovies();
        FileManager.loadEmployees();
        FileManager.loadBookings();
        FileManager.loadPayments();
        FileManager.loadTickets();
        FileManager.loadPromotions();
        FileManager.loadShows();
        FileManager.loadSeats();
        FileManager.loadInvoices();
        FileManager.loadReviews();
    }

    public static String today() {
        return new java.text.SimpleDateFormat("dd/MM/yyyy").format(new Date());
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        loadAllData();

System.out.println("Movies file location: " +
        new File("movies.txt").getAbsolutePath());

        int choice = 0;

        while (choice != 3) {

            System.out.println("================================");
            System.out.println("   CINEMA MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Customer");
            System.out.println("2. Employee");
            System.out.println("3. Exit");
            System.out.println("================================");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            if (choice == 1) {

                Customer customer = ConsoleMenu.loginCustomer(input);

                if (customer != null) {
                    ConsoleMenu.customerMenu(input, customer);
                }

            }
            else if (choice == 2) {

                Employee employee = ConsoleMenu.loginEmployee(input);

                if (employee instanceof Admin) {
                    ConsoleMenu.adminMenu(input);
                }
                else if (employee instanceof Manager) {
                    ConsoleMenu.managerMenu(input);
                }
                else if (employee instanceof Cashier) {
                    ConsoleMenu.cashierMenu(input);
                }
            }
        }

        input.close();
    }
}
