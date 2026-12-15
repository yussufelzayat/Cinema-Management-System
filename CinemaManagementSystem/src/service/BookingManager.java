package service;

import java.util.*;
import model.*;
import app.Main;
import data.FileManager;
import service.MovieManager;

public class BookingManager {

    public static void bookTicket(Scanner input) {

    System.out.println("\n======= BOOK TICKET =======");

    try {

        MovieManager.viewMovies();

        System.out.print("Choose Movie ID: ");
        int movieID = input.nextInt();

        Movie selectedMovie = null;

        for (Movie movie : Main.movies) {
            if (movie.getMovieID() == movieID) {
                selectedMovie = movie;
                break;
            }
        }

        if (selectedMovie == null) {
            throw new InvalidBookingException("Invalid movie ID.");
        }

        ArrayList<String> experiences = new ArrayList<>();

        for (Show show : Main.shows) {
            if (show.getMovieID() == movieID &&
                !experiences.contains(show.getExperienceType())) {

                experiences.add(show.getExperienceType());
            }
        }

        if (experiences.isEmpty()) {
            throw new InvalidBookingException("No shows available for this movie.");
        }

        System.out.println("\n======= SELECT CINEMA EXPERIENCE =======");

        for (int i = 0; i < experiences.size(); i++) {
            System.out.println((i + 1) + ". " + experiences.get(i));
        }

        System.out.print("Choose experience: ");
        int experienceChoice = input.nextInt();

        if (experienceChoice < 1 || experienceChoice > experiences.size()) {
            throw new InvalidBookingException("Invalid experience.");
        }

        String selectedExperience = experiences.get(experienceChoice - 1);

        System.out.println("\n======= AVAILABLE SHOWS =======");

        for (Show show : Main.shows) {
            if (show.getMovieID() == movieID &&
                show.getExperienceType().equalsIgnoreCase(selectedExperience)) {

                System.out.println("Show ID: " + show.getShowID());
                System.out.println("Hall: " + show.getHallID());
                System.out.println("Date: " + show.getShowDate());
                System.out.println("Time: " + show.getShowTime());
                System.out.println("Experience: " + show.getExperienceType());
                System.out.println("-------------------------");
            }
        }

        System.out.print("Enter Show ID: ");
        int showID = input.nextInt();

        Show selectedShow = null;

        for (Show show : Main.shows) {
            if (show.getShowID() == showID &&
                show.getMovieID() == movieID &&
                show.getExperienceType().equalsIgnoreCase(selectedExperience)) {

                selectedShow = show;
                break;
            }
        }

        if (selectedShow == null) {
            throw new InvalidBookingException("Invalid show selection.");
        }

        int selectedHallID = selectedShow.getHallID();

        System.out.println("\n======= AVAILABLE SEATS =======");
        System.out.println("Hall: " + selectedHallID);

        boolean seatFound = false;

        for (Seat seat : Main.seats) {

            if (seat.getHallID() != selectedHallID) {
                continue;
            }

            boolean booked = false;

            for (Booking booking : Main.bookings) {
                if (booking.getShowID() == showID &&
                    booking.getSeatNumber().equalsIgnoreCase(seat.getSeatNumber()) &&
                    !booking.getStatus().equalsIgnoreCase("Cancelled")) {

                    booked = true;
                    break;
                }
            }

            if (!booked) {
                System.out.println(seat.getSeatNumber());
                seatFound = true;
            }
        }

        if (!seatFound) {
            throw new InvalidBookingException("No available seats.");
        }

        System.out.print("Choose Seat Number: ");
        String seatNumber = input.next();

        Seat selectedSeat = null;

        for (Seat seat : Main.seats) {
            if (seat.getHallID() == selectedHallID &&
                seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {

                selectedSeat = seat;
                break;
            }
        }

        if (selectedSeat == null) {
            throw new InvalidBookingException("Invalid seat number for this hall.");
        }

        for (Booking booking : Main.bookings) {
            if (booking.getShowID() == showID &&
                booking.getSeatNumber().equalsIgnoreCase(seatNumber) &&
                !booking.getStatus().equalsIgnoreCase("Cancelled")) {

                throw new InvalidBookingException("Sorry, this seat is already booked.");
            }
        }

        double finalPrice = selectedShow.calculatePrice();

        int bookingID = Main.bookings.size() + 1;

        Booking newBooking = new Booking(
            bookingID,
            "02/11/2026",
            finalPrice,
            "Pending",
            showID,
            seatNumber
        );

        Main.bookings.add(newBooking);
        FileManager.saveBookings();

        System.out.println("\n======= BOOKING CONFIRMATION =======");
        System.out.println("Booking ID: " + bookingID);
        System.out.println("Movie: " + selectedMovie.getTitle());
        System.out.println("Experience: " + selectedExperience);
        System.out.println("Hall: " + selectedHallID);
        System.out.println("Show Date: " + selectedShow.getShowDate());
        System.out.println("Show Time: " + selectedShow.getShowTime());
        System.out.println("Seat: " + seatNumber);
        System.out.println("Price: " + finalPrice + " EGP");
        System.out.println("Status: Pending");

    } catch (InvalidBookingException e) {
        System.out.println(e.getMessage());
    }
}

    public static void cancelBooking(Scanner input) {

    System.out.print("Enter Booking ID to cancel: ");
    int id = input.nextInt();

    for (Booking booking : Main.bookings) {

        if (booking.getBookingID() == id &&
            booking.getStatus().equalsIgnoreCase("Pending")) {

            booking.cancelBooking();
            FileManager.saveBookings();

            System.out.println("Booking cancelled successfully!");
            return;
        }
    }

    System.out.println("Pending booking not found.");
}

    public static void viewBookings() {

    System.out.println("\n======= MY BOOKINGS =======");
    System.out.println("Total Bookings: " + Booking.getBookingCount());

    if (Main.bookings.isEmpty()) {
        System.out.println("No bookings available.");
        return;
    }

    for (Booking booking : Main.bookings) {

        System.out.println("\nBooking ID: " + booking.getBookingID());

        for (Show show : Main.shows) {

            if (show.getShowID() == booking.getShowID()) {

                for (Movie movie : Main.movies) {
                    if (movie.getMovieID() == show.getMovieID()) {
                        System.out.println("Movie: " + movie.getTitle());
                    }
                }

                System.out.println("Experience: " + show.getExperienceType());
                System.out.println("Hall: " + show.getHallID());
                System.out.println("Date: " + show.getShowDate());
                System.out.println("Time: " + show.getShowTime());
            }
        }

        System.out.println("Seat: " + booking.getSeatNumber());
        System.out.println("Price: " + booking.getTotalPrice() + " EGP");
        System.out.println("Status: " + booking.getStatus());
    }
}

    public static void processPayment(Scanner input) {

    System.out.println("\n======= PROCESS PAYMENT =======");

    System.out.println("\nAvailable Bookings:");

    boolean found = false;

    for (Booking booking : Main.bookings) {

        if (booking.getStatus().equalsIgnoreCase("Pending")) {

            System.out.println("Booking ID: " + booking.getBookingID());
            System.out.println("Amount: " + booking.getTotalPrice() + " EGP");
            System.out.println("Seat: " + booking.getSeatNumber());
            System.out.println("-------------------------");

            found = true;
        }
    }

    if (!found) {
        System.out.println("No pending bookings available.");
        return;
    }

    System.out.print("Enter booking ID: ");
    int bookingID = input.nextInt();

    Booking selectedBooking = null;

    for (Booking booking : Main.bookings) {

        if (booking.getBookingID() == bookingID &&
            booking.getStatus().equalsIgnoreCase("Pending")) {

            selectedBooking = booking;
            break;
        }
    }

    if (selectedBooking == null) {
        System.out.println("Pending booking not found.");
        return;
    }

    double amount = selectedBooking.getTotalPrice();

    System.out.println("Amount to pay: " + amount + " EGP");
    System.out.println("1. Cash");
    System.out.println("2. Visa");
    System.out.print("Choose payment method: ");

    int choice = input.nextInt();

    int paymentID = Main.payments.size() + 1;
    Payment payment;

    try {

        if (choice == 1) {

            System.out.print("Enter cash received: ");
            double cashReceived = input.nextDouble();

            if (cashReceived < amount) {
                throw new InvalidPaymentException("Insufficient cash.");
            }

            payment = new CashPayment(
                paymentID, amount, "02/11/2026", cashReceived
            );

        }
        else if (choice == 2) {

            System.out.print("Enter last four card digits: ");
            String digits = input.next();

            payment = new VisaPayment(
                paymentID, amount, "02/11/2026", digits
            );

        }
        else {
            throw new InvalidPaymentException("Invalid payment method.");
        }

    } catch (InvalidPaymentException e) {

        System.out.println(e.getMessage());
        return;
    }
        Payable payable = payment;
        payable.pay();

        Main.payments.add(payment);
        FileManager.savePayments();

        selectedBooking.setStatus("Paid");
        FileManager.saveBookings();

        Invoice invoice = new Invoice(
            Main.invoices.size() + 1,
            selectedBooking.getTotalPrice(),
            "02/11/2026"
        );

        Main.invoices.add(invoice);
        FileManager.saveInvoices();

        System.out.println("Payment successful!");
        System.out.println("Payment ID: " + paymentID);
        System.out.println("Amount: " + amount + " EGP");
        System.out.println("Invoice ID: " + invoice.getInvoiceID());
    }

    public static void viewSalesReports() {

    System.out.println("\n======= SALES REPORT =======");

    int totalBookings = Main.bookings.size();
    int confirmedBookings = 0;
    double totalRevenue = 0;

    for (Booking booking : Main.bookings) {

        if (booking.getStatus().equalsIgnoreCase("Paid")) {

            confirmedBookings++;
            totalRevenue += booking.getTotalPrice();
        }
    }

    System.out.println("Total Bookings: " + totalBookings);
    System.out.println("Confirmed Bookings: " + confirmedBookings);
    System.out.println("Total Revenue: " + totalRevenue + " EGP");
    System.out.println("============================");
}

    public static boolean showHasActiveBookings(int showID) {

        for (Booking booking : Main.bookings) {
            if (booking.getShowID() == showID
                    && !booking.getStatus().equalsIgnoreCase("Cancelled")) {
                return true;
            }
        }

        return false;
    }

    private static boolean isSeatTaken(int showID, String seatNumber) {

        for (Booking booking : Main.bookings) {
            if (booking.getShowID() == showID
                    && booking.getSeatNumber().equalsIgnoreCase(seatNumber)
                    && !booking.getStatus().equalsIgnoreCase("Cancelled")) {
                return true;
            }
        }

        return false;
    }

    public static ArrayList<String> getFreeSeats(int showID) {

        ArrayList<String> free = new ArrayList<>();
        Show show = ShowManager.findShow(showID);

        if (show == null) {
            return free;
        }

        for (Seat seat : Main.seats) {
            if (seat.getHallID() == show.getHallID()
                    && !isSeatTaken(showID, seat.getSeatNumber())) {
                free.add(seat.getSeatNumber());
            }
        }

        return free;
    }

    public static synchronized Booking createBooking(int customerID, int showID,
            String seatNumber) throws InvalidBookingException {

        Show show = ShowManager.findShow(showID);

        if (show == null) {
            throw new InvalidBookingException("Invalid show selection.");
        }

        boolean seatExists = false;

        for (Seat seat : Main.seats) {
            if (seat.getHallID() == show.getHallID()
                    && seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                seatExists = true;
                break;
            }
        }

        if (!seatExists) {
            throw new InvalidBookingException("Invalid seat number for this hall.");
        }

        if (isSeatTaken(showID, seatNumber)) {
            throw new InvalidBookingException("Sorry, this seat is already booked.");
        }

        Booking booking = new Booking(
            Main.bookings.size() + 1,
            customerID,
            Main.today(),
            show.calculatePrice(),
            "Pending",
            showID,
            seatNumber
        );

        Main.bookings.add(booking);
        FileManager.saveBookings();

        return booking;
    }

    public static Booking findBooking(int bookingID) {

        for (Booking booking : Main.bookings) {
            if (booking.getBookingID() == bookingID) {
                return booking;
            }
        }

        return null;
    }

    public static synchronized boolean cancelBooking(int bookingID, int customerID) {

        for (Booking booking : Main.bookings) {

            if (booking.getBookingID() == bookingID
                    && booking.getCustomerID() == customerID
                    && booking.getStatus().equalsIgnoreCase("Pending")) {

                booking.cancelBooking();
                FileManager.saveBookings();

                return true;
            }
        }

        return false;
    }

    public static ArrayList<Booking> getCustomerBookings(int customerID) {

        ArrayList<Booking> list = new ArrayList<>();

        for (Booking booking : Main.bookings) {
            if (booking.getCustomerID() == customerID) {
                list.add(booking);
            }
        }

        return list;
    }

    public static ArrayList<Booking> getBookingsByStatus(String status) {

        ArrayList<Booking> list = new ArrayList<>();

        for (Booking booking : Main.bookings) {
            if (booking.getStatus().equalsIgnoreCase(status)) {
                list.add(booking);
            }
        }

        return list;
    }

    public static String describeBooking(Booking booking) {

        String text = "Booking ID: " + booking.getBookingID() + "\n";
        Show show = ShowManager.findShow(booking.getShowID());

        if (show == null) {
            text += "Movie: (show no longer available)\n";
        }
        else {
            Movie movie = Main.movieCatalog.getMovie(show.getMovieID());

            if (movie != null) {
                text += "Movie: " + movie.getTitle() + "\n";
            }

            text += "Experience: " + show.getExperienceType() + "\n"
                  + "Hall: " + show.getHallID() + "\n"
                  + "Date: " + show.getShowDate() + "\n"
                  + "Time: " + show.getShowTime() + "\n";
        }

        text += "Seat: " + booking.getSeatNumber() + "\n"
              + "Price: " + booking.getTotalPrice() + " EGP\n"
              + "Status: " + booking.getStatus() + "\n";

        return text;
    }

    public static String bookingLabel(Booking booking) {

        String title = "Unknown movie";
        Show show = ShowManager.findShow(booking.getShowID());

        if (show != null) {
            Movie movie = Main.movieCatalog.getMovie(show.getMovieID());

            if (movie != null) {
                title = movie.getTitle();
            }
        }

        return "Booking " + booking.getBookingID() + " | " + title
             + " | Seat " + booking.getSeatNumber()
             + " | " + booking.getTotalPrice() + " EGP";
    }

    public static String getBookingsText(ArrayList<Booking> list) {

        if (list.isEmpty()) {
            return "No bookings available.";
        }

        String text = "";

        for (Booking booking : list) {
            text += describeBooking(booking) + "-------------------------------\n";
        }

        return text;
    }

    public static synchronized Payment processPayment(int bookingID, String method, String detail)
            throws InvalidPaymentException {

        Booking booking = findBooking(bookingID);

        if (booking == null || !booking.getStatus().equalsIgnoreCase("Pending")) {
            throw new InvalidPaymentException("Pending booking not found.");
        }

        double amount = booking.getTotalPrice();
        int paymentID = Main.payments.size() + 1;
        Payment payment;

        if (method.equals("Cash")) {

            double cashReceived;

            try {
                cashReceived = Double.parseDouble(detail.trim());
            } catch (NumberFormatException e) {
                throw new InvalidPaymentException("Cash received must be a number.");
            }

            if (cashReceived < amount) {
                throw new InvalidPaymentException("Insufficient cash.");
            }

            payment = new CashPayment(paymentID, amount, Main.today(), cashReceived);
        }
        else if (method.equals("Visa")) {

            if (!detail.trim().matches("\\d{4}")) {
                throw new InvalidPaymentException("Enter exactly four card digits.");
            }

            payment = new VisaPayment(paymentID, amount, Main.today(), detail.trim());
        }
        else {
            throw new InvalidPaymentException("Invalid payment method.");
        }

        Payable payable = payment;
        payable.pay();

        Main.payments.add(payment);
        FileManager.savePayments();

        booking.setStatus("Paid");
        FileManager.saveBookings();

        Invoice invoice = new Invoice(
            Main.invoices.size() + 1,
            amount,
            Main.today()
        );

        Main.invoices.add(invoice);
        FileManager.saveInvoices();

        return payment;
    }

    public static synchronized String getSalesReportText() {

        int paid = getBookingsByStatus("Paid").size();
        int pending = getBookingsByStatus("Pending").size();
        int cancelled = getBookingsByStatus("Cancelled").size();
        double revenue = 0;

        for (Booking booking : Main.bookings) {
            if (booking.getStatus().equalsIgnoreCase("Paid")) {
                revenue += booking.getTotalPrice();
            }
        }

        return "======= SALES REPORT =======\n"
             + "Total Bookings: " + Main.bookings.size() + "\n"
             + "Confirmed (Paid) Bookings: " + paid + "\n"
             + "Pending Bookings: " + pending + "\n"
             + "Cancelled Bookings: " + cancelled + "\n"
             + "Total Revenue: " + revenue + " EGP\n";
    }

    public static LinkedHashMap<String, Double> revenueByMovie() {

        LinkedHashMap<String, Double> result = new LinkedHashMap<>();

        for (Booking booking : Main.bookings) {

            if (!booking.getStatus().equalsIgnoreCase("Paid")) {
                continue;
            }

            Show show = ShowManager.findShow(booking.getShowID());

            if (show == null) {
                continue;
            }

            Movie movie = Main.movieCatalog.getMovie(show.getMovieID());

            if (movie == null) {
                continue;
            }

            double old = result.getOrDefault(movie.getTitle(), 0.0);
            result.put(movie.getTitle(), old + booking.getTotalPrice());
        }

        return result;
    }

    public static LinkedHashMap<String, Double> revenueByExperience() {

        LinkedHashMap<String, Double> result = new LinkedHashMap<>();

        result.put("Standard", 0.0);
        result.put("Premiere", 0.0);
        result.put("SCREENX", 0.0);
        result.put("4DX", 0.0);

        for (Booking booking : Main.bookings) {

            if (!booking.getStatus().equalsIgnoreCase("Paid")) {
                continue;
            }

            Show show = ShowManager.findShow(booking.getShowID());

            if (show == null || !result.containsKey(show.getExperienceType())) {
                continue;
            }

            String type = show.getExperienceType();
            result.put(type, result.get(type) + booking.getTotalPrice());
        }

        return result;
    }

    public static LinkedHashMap<String, Double> bookingsByStatus() {

        LinkedHashMap<String, Double> result = new LinkedHashMap<>();

        result.put("Pending", (double) getBookingsByStatus("Pending").size());
        result.put("Paid", (double) getBookingsByStatus("Paid").size());
        result.put("Cancelled", (double) getBookingsByStatus("Cancelled").size());

        return result;
    }
}
