package data;

import java.util.*;
import java.io.*;
import model.*;
import app.Main;

public class FileManager {

    public static void loadMovies() {

        try {

            ObjectInputStream input = new ObjectInputStream(
                new FileInputStream("movies.dat")
            );

            Main.movies = (ArrayList<Movie>) input.readObject();

            input.close();

        } catch (FileNotFoundException e) {

            System.out.println("Movies binary file not found.");

        } catch (IOException e) {

            System.out.println("Error loading movies.");

        } catch (ClassNotFoundException e) {

            System.out.println("Movie class not found.");

        }
            Main.movieCatalog = new MovieCatalog();

            for (Movie movie : Main.movies) {
                Main.movieCatalog.addMovie(movie);
}
    }

    public static void saveMovies() {

        try {

            ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream("movies.dat")
            );

            output.writeObject(Main.movies);

            output.close();

            System.out.println("Movies saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving movies.");

        }
    }

    public static void migrateMoviesFromText() {

    if (new File("movies.dat").exists()) return;

    try {
        Scanner fileInput = new Scanner(new File("movies.txt"));

        while (fileInput.hasNextLine()) {
            String[] data = fileInput.nextLine().split(",");

            Movie movie = new Movie(
                Integer.parseInt(data[0]),
                data[1],
                Integer.parseInt(data[2])
            );

            Main.movies.add(movie);
        }

        fileInput.close();
        saveMovies();

        System.out.println("Movies migrated successfully!");

    } catch (FileNotFoundException e) {
        System.out.println("Movies text file not found.");
    }
}

    public static void loadReviews() {

    try {

        ObjectInputStream input = new ObjectInputStream(
            new FileInputStream("reviews.dat")
        );

        Main.reviews = (ArrayList<Review>) input.readObject();

        input.close();

    } catch (FileNotFoundException e) {

        System.out.println("Reviews binary file not found.");

    } catch (IOException e) {

        System.out.println("Error loading reviews.");

    } catch (ClassNotFoundException e) {

        System.out.println("Review class not found.");

    }
}

    public static void saveReviews() {

    try {

        ObjectOutputStream output = new ObjectOutputStream(
            new FileOutputStream("reviews.dat")
        );

        output.writeObject(Main.reviews);

        output.close();

    } catch (IOException e) {

        System.out.println("Error saving reviews.");

    }
}

    public static void loadBookings() {

        ObjectInputStream input = null;

        try {

            input = new ObjectInputStream(
                new FileInputStream("bookings.dat")
            );

            Main.bookings = (ArrayList<Booking>) input.readObject();
            Booking.setBookingCount(Main.bookings.size());

            input.close();

        } catch (FileNotFoundException e) {

            System.out.println("Bookings binary file not found.");

        } catch (InvalidClassException e) {

            try {
                input.close();
            } catch (IOException ex) {
                System.out.println("Could not close the old bookings file.");
            }

            new File("bookings.dat").renameTo(new File("bookings_old.dat"));
            migrateBookingsFromText();

            System.out.println("Old bookings file was incompatible. It was saved as bookings_old.dat and the bookings were rebuilt from bookings.txt.");

        } catch (IOException e) {

            System.out.println("Error loading bookings.");

        } catch (ClassNotFoundException e) {

            System.out.println("Booking class not found.");

        }
    }

    public static void saveBookings() {

        try {

            ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream("bookings.dat")
            );

            output.writeObject(Main.bookings);

            output.close();

        } catch (IOException e) {

            System.out.println("Error saving bookings.");

        }
    }

    public static void migrateBookingsFromText() {

    if (new File("bookings.dat").exists()) return;

    try {
        Scanner fileInput = new Scanner(new File("bookings.txt"));

        while (fileInput.hasNextLine()) {
            String[] data = fileInput.nextLine().split(",");

            Booking booking = new Booking(
                Integer.parseInt(data[0]),
                data[1],
                Double.parseDouble(data[2]),
                data[3],
                Integer.parseInt(data[4]),
                data[5]
            );

            Main.bookings.add(booking);
        }

        fileInput.close();
        saveBookings();

        System.out.println("Bookings migrated successfully!");

    } catch (FileNotFoundException e) {
        System.out.println("Bookings text file not found.");
    }
}

    public static void loadSeats() {

        try {

            ObjectInputStream input = new ObjectInputStream(
                new FileInputStream("seats.dat")
            );

            Main.seats = (ArrayList<Seat>) input.readObject();

            input.close();

        } catch (FileNotFoundException e) {

            System.out.println("Seats binary file not found.");

        } catch (IOException e) {

            System.out.println("Error loading seats.");

        } catch (ClassNotFoundException e) {

            System.out.println("Seat class not found.");

        }
    }

    public static void saveSeats() {

        try {

            ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream("seats.dat")
            );

            output.writeObject(Main.seats);

            output.close();

        } catch (IOException e) {

            System.out.println("Error saving seats.");

        }
    }

    public static void migrateSeatsFromText() {

    if (new File("seats.dat").exists()) return;

    try {
        Scanner fileInput = new Scanner(new File("seats.txt"));

        while (fileInput.hasNextLine()) {
            String[] data = fileInput.nextLine().split(",");

            Seat seat = new Seat(
                Integer.parseInt(data[0]),
                Integer.parseInt(data[1]),
                data[2]
            );

            Main.seats.add(seat);
        }

        fileInput.close();
        saveSeats();

        System.out.println("Seats migrated successfully!");

    } catch (FileNotFoundException e) {
        System.out.println("Seats text file not found.");
    }
}

    public static void loadPayments() {

    try {

        ObjectInputStream input = new ObjectInputStream(
            new FileInputStream("payments.dat")
        );

        Main.payments = (ArrayList<Payment>) input.readObject();

        input.close();

    } catch (FileNotFoundException e) {

        System.out.println("Payments binary file not found.");

    } catch (IOException e) {

        System.out.println("Error loading payments.");

    } catch (ClassNotFoundException e) {

        System.out.println("Payment class not found.");

    }
}

    public static void savePayments() {

    try {

        ObjectOutputStream output = new ObjectOutputStream(
            new FileOutputStream("payments.dat")
        );

        output.writeObject(Main.payments);

        output.close();

    } catch (IOException e) {

        System.out.println("Error saving payments.");

    }
}

    public static void migratePaymentsFromText() {

    if (new File("payments.dat").exists()) return;

    try {
        Scanner fileInput = new Scanner(new File("payments.txt"));

        while (fileInput.hasNextLine()) {
            String[] data = fileInput.nextLine().split(",");

            int id = Integer.parseInt(data[0]);
            double amount = Double.parseDouble(data[1]);
            String date = data[2];

            if (data[3].equalsIgnoreCase("Cash")) {

                CashPayment payment = new CashPayment(
                    id,
                    amount,
                    date,
                    Double.parseDouble(data[4])
                );

                Main.payments.add(payment);

            } else if (data[3].equalsIgnoreCase("Visa")) {

                VisaPayment payment = new VisaPayment(
                    id,
                    amount,
                    date,
                    data[4]
                );

                Main.payments.add(payment);
            }
        }

        fileInput.close();
        savePayments();

        System.out.println("Payments migrated successfully!");

    } catch (FileNotFoundException e) {
        System.out.println("Payments text file not found.");
    }
}

    public static void loadTickets() {

        try {

            ObjectInputStream input = new ObjectInputStream(
                new FileInputStream("tickets.dat")
            );

            Main.tickets = (ArrayList<Ticket>) input.readObject();

            input.close();

        } catch (FileNotFoundException e) {

            System.out.println("Tickets binary file not found.");

        } catch (IOException e) {

            System.out.println("Error loading tickets.");

        } catch (ClassNotFoundException e) {

            System.out.println("Ticket class not found.");

        }
    }

    public static void saveTickets() {

        try {

            ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream("tickets.dat")
            );

            output.writeObject(Main.tickets);

            output.close();

        } catch (IOException e) {

            System.out.println("Error saving tickets.");

        }
    }

    public static void migrateTicketsFromText() {

    if (new File("tickets.dat").exists()) return;

    try {
        Scanner fileInput = new Scanner(new File("tickets.txt"));

        while (fileInput.hasNextLine()) {
            String[] data = fileInput.nextLine().split(",");

            Ticket ticket = new Ticket(
                Integer.parseInt(data[0]),
                data[1],
                Double.parseDouble(data[2]),
                Integer.parseInt(data[3])
            );

            Main.tickets.add(ticket);
        }

        fileInput.close();
        saveTickets();

        System.out.println("Tickets migrated successfully!");

    } catch (FileNotFoundException e) {
        System.out.println("Tickets text file not found.");
    }
}

    public static void loadInvoices() {

        try {

            ObjectInputStream input = new ObjectInputStream(
                new FileInputStream("invoices.dat")
            );

            Main.invoices = (ArrayList<Invoice>) input.readObject();

            input.close();

        } catch (FileNotFoundException e) {

            System.out.println("Invoices binary file not found.");

        } catch (IOException e) {

            System.out.println("Error loading invoices.");

        } catch (ClassNotFoundException e) {

            System.out.println("Invoice class not found.");

        }
    }

    public static void saveInvoices() {

        try {

            ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream("invoices.dat")
            );

            output.writeObject(Main.invoices);

            output.close();

        } catch (IOException e) {

            System.out.println("Error saving invoices.");

        }
    }

    public static void migrateInvoicesFromText() {

    if (new File("invoices.dat").exists()) return;

    try {
        Scanner fileInput = new Scanner(new File("invoices.txt"));

        while (fileInput.hasNextLine()) {
            String[] data = fileInput.nextLine().split(",");

            Invoice invoice = new Invoice(
                Integer.parseInt(data[0]),
                Double.parseDouble(data[1]),
                data[2]
            );

            Main.invoices.add(invoice);
        }

        fileInput.close();
        saveInvoices();

        System.out.println("Invoices migrated successfully!");

    } catch (FileNotFoundException e) {
        System.out.println("Invoices text file not found.");
    }
}

    public static void loadShows() {

        try {

            ObjectInputStream input = new ObjectInputStream(
                new FileInputStream("shows.dat")
            );

            Main.shows = (ArrayList<Show>) input.readObject();

            input.close();

        } catch (FileNotFoundException e) {

            System.out.println("Shows binary file not found.");

        } catch (IOException e) {

            System.out.println("Error loading shows.");

        } catch (ClassNotFoundException e) {

            System.out.println("Show class not found.");

        }
    }

    public static void saveShows() {

        try {

            ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream("shows.dat")
            );

            output.writeObject(Main.shows);

            output.close();

        } catch (IOException e) {

            System.out.println("Error saving shows.");

        }
    }

    public static void migrateShowsFromText() {

    if (new File("shows.dat").exists()) return;

    try {
        Scanner fileInput = new Scanner(new File("shows.txt"));

        while (fileInput.hasNextLine()) {
            String[] data = fileInput.nextLine().split(",");

            Show show = new Show(
                Integer.parseInt(data[0]),
                Integer.parseInt(data[1]),
                Integer.parseInt(data[2]),
                data[3],
                data[4],
                Double.parseDouble(data[5]),
                data[6]
            );

            Main.shows.add(show);
        }

        fileInput.close();
        saveShows();

        System.out.println("Shows migrated successfully!");

    } catch (FileNotFoundException e) {
        System.out.println("Shows text file not found.");
    }
}

    public static void loadEmployees() {

        try {

            ObjectInputStream input = new ObjectInputStream(
                new FileInputStream("employees.dat")
            );

            Main.employees = (ArrayList<Employee>) input.readObject();

            input.close();

        } catch (FileNotFoundException e) {

            System.out.println("Employees binary file not found.");

        } catch (IOException e) {

            System.out.println("Error loading employees.");

        } catch (ClassNotFoundException e) {

            System.out.println("Employee class not found.");

        }
    }

    public static void saveEmployees() {

        try {

            ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream("employees.dat")
            );

            output.writeObject(Main.employees);

            output.close();

        } catch (IOException e) {

            System.out.println("Error saving employees.");

        }
    }

    public static void migrateEmployeesFromText() {

    if (new File("employees.dat").exists()) return;

    try {
        Scanner fileInput = new Scanner(new File("employees.txt"));

        while (fileInput.hasNextLine()) {
            String[] data = fileInput.nextLine().split(",");

            int id = Integer.parseInt(data[0]);
            String name = data[1];
            String email = data[2];
            String password = data[3];
            double salary = Double.parseDouble(data[4]);
            String hireDate = data[5];

            if (data[6].equalsIgnoreCase("Admin")) {

                Main.employees.add(new Admin(
                    id, name, email, password, salary, hireDate
                ));

            } else if (data[6].equalsIgnoreCase("Manager")) {

                Main.employees.add(new Manager(
                    id, name, email, password, salary, hireDate
                ));

            } else if (data[6].equalsIgnoreCase("Cashier")) {

                Main.employees.add(new Cashier(
                    id, name, email, password, salary, hireDate
                ));
            }
        }

        fileInput.close();
        saveEmployees();

        System.out.println("Employees migrated successfully!");

    } catch (FileNotFoundException e) {
        System.out.println("Employees text file not found.");
    }
}

    public static void loadPromotions() {

        try {

            ObjectInputStream input = new ObjectInputStream(
                new FileInputStream("promotions.dat")
            );

            Main.promotions = (ArrayList<Promotion>) input.readObject();

            input.close();

        } catch (FileNotFoundException e) {

            System.out.println("Promotions binary file not found.");

        } catch (IOException e) {

            System.out.println("Error loading promotions.");

        } catch (ClassNotFoundException e) {

            System.out.println("Promotion class not found.");

        }
    }

    public static void savePromotions() {

        try {

            ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream("promotions.dat")
            );

            output.writeObject(Main.promotions);

            output.close();

        } catch (IOException e) {

            System.out.println("Error saving promotions.");

        }
    }

    public static void migratePromotionsFromText() {

    if (new File("promotions.dat").exists()) return;

    try {
        Scanner fileInput = new Scanner(new File("promotions.txt"));

        while (fileInput.hasNextLine()) {
            String[] data = fileInput.nextLine().split(",");

            Promotion promotion = new Promotion(
                Integer.parseInt(data[0]),
                data[1],
                Double.parseDouble(data[2]),
                data[3],
                data[4]
            );

            Main.promotions.add(promotion);
        }

        fileInput.close();
        savePromotions();

        System.out.println("Promotions migrated successfully!");

    } catch (FileNotFoundException e) {
        System.out.println("Promotions text file not found.");
    }
}
}
