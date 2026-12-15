package service;

import java.util.*;
import model.*;
import app.Main;
import data.FileManager;

public class TicketManager {

    public static void issueTicket(Scanner input) {

    System.out.println("\n======= ISSUE TICKET =======");

    if (Main.bookings.isEmpty()) {
        System.out.println("No bookings available.");
        return;
    }

    System.out.print("Enter booking ID: ");
    int bookingID = input.nextInt();

    Booking selectedBooking = null;

    for (Booking booking : Main.bookings) {

        if (booking.getBookingID() == bookingID &&
            booking.getStatus().equalsIgnoreCase("Paid")) {

            selectedBooking = booking;
            break;
        }
    }

    if (selectedBooking == null) {
        System.out.println("Paid booking not found.");
        return;
    }

    for (Ticket existingTicket : Main.tickets) {

        if (existingTicket.getBookingID() == bookingID) {
            System.out.println("A ticket has already been issued for this booking.");
            return;
        }
    }

    int ticketID = Main.tickets.size() + 1;

    Ticket ticket = new Ticket(
        ticketID,
        "02/11/2026",
        selectedBooking.getTotalPrice(),
        bookingID
    );

    Main.tickets.add(ticket);
    FileManager.saveTickets();

    System.out.println("\n======= TICKET DETAILS =======");
    System.out.println("Ticket ID: " + ticketID);
    System.out.println("Booking ID: " + bookingID);

    for (Show show : Main.shows) {

        if (show.getShowID() == selectedBooking.getShowID()) {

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

    System.out.println("Seat: " + selectedBooking.getSeatNumber());
    System.out.println("Price: " + ticket.getPrice() + " EGP");
    System.out.println("Ticket issued successfully!");
}

    public static ArrayList<Booking> getBookingsWithoutTicket() {

        ArrayList<Booking> list = new ArrayList<>();

        for (Booking booking : Main.bookings) {

            if (!booking.getStatus().equalsIgnoreCase("Paid")) {
                continue;
            }

            boolean issued = false;

            for (Ticket ticket : Main.tickets) {
                if (ticket.getBookingID() == booking.getBookingID()) {
                    issued = true;
                    break;
                }
            }

            if (!issued) {
                list.add(booking);
            }
        }

        return list;
    }

    public static Ticket issueTicket(int bookingID) throws InvalidBookingException {

        Booking booking = BookingManager.findBooking(bookingID);

        if (booking == null || !booking.getStatus().equalsIgnoreCase("Paid")) {
            throw new InvalidBookingException("Paid booking not found.");
        }

        for (Ticket existing : Main.tickets) {
            if (existing.getBookingID() == bookingID) {
                throw new InvalidBookingException(
                    "A ticket has already been issued for this booking.");
            }
        }

        Ticket ticket = new Ticket(
            Main.tickets.size() + 1,
            Main.today(),
            booking.getTotalPrice(),
            bookingID
        );

        Main.tickets.add(ticket);
        FileManager.saveTickets();

        return ticket;
    }

    public static String getTicketText(Ticket ticket) {

        Booking booking = BookingManager.findBooking(ticket.getBookingID());

        return "======= TICKET DETAILS =======\n"
             + "Ticket ID: " + ticket.getTicketID() + "\n"
             + "Issue Date: " + ticket.getIssueDate() + "\n"
             + BookingManager.describeBooking(booking);
    }
}
