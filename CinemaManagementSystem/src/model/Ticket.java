
package model;
import java.io.Serializable;

public class Ticket  implements Serializable{
    private int ticketID;
    private String issueDate;
    private double price;
    private int bookingID;

    public Ticket(int ticketID, String issueDate, double price, int bookingID) {
        this.ticketID = ticketID;
        this.issueDate = issueDate;
        this.price = price;
        this.bookingID = bookingID;
    }

    public void generateTicket() {
        System.out.println("Ticket ID: " + ticketID);
        System.out.println("Issue Date: " + issueDate);
        System.out.println("Price: " + price);
        System.out.println("Booking ID: " + bookingID);
    }

    public double getPrice() {
        return price;
    }

    public int getBookingID() {
        return bookingID;
    }

    public int getTicketID() {
        return ticketID;
    }

    public String getIssueDate() {
        return issueDate;
    }
}
