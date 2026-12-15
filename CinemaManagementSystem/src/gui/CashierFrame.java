package gui;

import java.util.ArrayList;
import javax.swing.*;
import app.Main;
import model.*;
import service.*;

public class CashierFrame extends RoleFrame {

    private JButton btnPending;
    private JButton btnPayment;
    private JButton btnTicket;

    public CashierFrame(Employee cashier) {

        super("Cashier Menu", cashier);

        btnPending = addButton("View Pending Bookings");
        btnPayment = addButton("Process Payment");
        btnTicket = addButton("Issue Ticket");

        showText("Welcome! Choose an option from the left.");
    }

    protected void handle(Object source) {

        if (source == btnPending) {
            showText(BookingManager.getBookingsText(
                BookingManager.getBookingsByStatus("Pending")));
        }
        else if (source == btnPayment) {
            processPayment();
        }
        else if (source == btnTicket) {
            issueTicket();
        }
    }

    private String[] labelsOf(ArrayList<Booking> bookings) {

        String[] labels = new String[bookings.size()];

        for (int i = 0; i < bookings.size(); i++) {
            labels[i] = BookingManager.bookingLabel(bookings.get(i));
        }

        return labels;
    }

    private void processPayment() {

        ArrayList<Booking> pending = BookingManager.getBookingsByStatus("Pending");

        if (pending.isEmpty()) {
            info("No pending bookings available.");
            return;
        }

        int index = chooseIndex("Process Payment", "Choose the booking to pay:",
            labelsOf(pending));

        if (index < 0) {
            return;
        }

        Booking booking = pending.get(index);

        JComboBox<String> cboMethod = new JComboBox<>(new String[]{"Cash", "Visa"});
        JTextField txtDetail = new JTextField(15);

        Object[] fields = {
            "Amount to pay: " + booking.getTotalPrice() + " EGP",
            "Payment method:", cboMethod,
            "Cash received  OR  last 4 card digits:", txtDetail
        };

        while (askForm("Process Payment", fields)) {

            try {

                Payment payment = BookingManager.processPayment(
                    booking.getBookingID(),
                    (String) cboMethod.getSelectedItem(),
                    txtDetail.getText()
                );

                Invoice invoice = Main.invoices.get(Main.invoices.size() - 1);

                String text = "Payment successful!\n\n"
                    + "Payment ID: " + payment.getPaymentID() + "\n"
                    + "Amount: " + payment.getAmount() + " EGP\n"
                    + "Invoice ID: " + invoice.getInvoiceID() + "\n";

                if (payment instanceof CashPayment) {
                    text += "Change: " + ((CashPayment) payment).getChange() + " EGP\n";
                }

                showText(text);
                info("Payment successful!");
                return;

            } catch (InvalidPaymentException e) {

                error(e.getMessage());
            }
        }
    }

    private void issueTicket() {

        ArrayList<Booking> paid = TicketManager.getBookingsWithoutTicket();

        if (paid.isEmpty()) {
            info("No paid bookings are waiting for a ticket.");
            return;
        }

        int index = chooseIndex("Issue Ticket", "Choose the paid booking:",
            labelsOf(paid));

        if (index < 0) {
            return;
        }

        try {

            Ticket ticket = TicketManager.issueTicket(paid.get(index).getBookingID());
            showText(TicketManager.getTicketText(ticket) + "\nTicket issued successfully!");

        } catch (InvalidBookingException e) {

            error(e.getMessage());
        }
    }
}
