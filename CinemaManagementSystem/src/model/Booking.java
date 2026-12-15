
package model;
import java.io.Serializable;


public class Booking implements Serializable{

    private static final long serialVersionUID = 1L;

    private int bookingID;
    private int customerID;
    private String bookingDate;
    private double totalPrice;
    private String status;
    private int showID;
    private String seatNumber;
    private static int bookingCount = 0;

    public Booking(int bookingID, String bookingDate, double totalPrice,
                   String status, int showID, String seatNumber) {

        this.bookingID = bookingID;
        this.customerID = 0;
        this.bookingDate = bookingDate;
        this.totalPrice = totalPrice;
        this.status = status;
        this.showID = showID;
        this.seatNumber = seatNumber;
        bookingCount++;
    }

    public Booking(int bookingID, int customerID, String bookingDate,
                   double totalPrice, String status, int showID,
                   String seatNumber) {

        this.bookingID = bookingID;
        this.customerID = customerID;
        this.bookingDate = bookingDate;
        this.totalPrice = totalPrice;
        this.status = status;
        this.showID = showID;
        this.seatNumber = seatNumber;
        bookingCount++;
    }

    public void confirmBooking() {
        status = "Confirmed";
    }

    public void cancelBooking() {
        status = "Cancelled";
    }

    public int getBookingID() {
        return bookingID;
    }

    public int getCustomerID() {
        return customerID;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public int getShowID() {
        return showID;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public static int getBookingCount() {
    return bookingCount;
}
    public static void setBookingCount(int count) {
    bookingCount = count;
}
}
