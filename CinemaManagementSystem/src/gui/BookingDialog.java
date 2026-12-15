package gui;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import app.Main;
import model.*;
import service.*;

public class BookingDialog extends JDialog {

    private Customer customer;
    private ArrayList<Movie> movieList;
    private ArrayList<Show> showList = new ArrayList<>();
    private ArrayList<String> seatList = new ArrayList<>();
    private JComboBox<String> cboMovie;
    private JComboBox<String> cboShow;
    private JComboBox<String> cboSeat;
    private JLabel lblPrice;
    private JButton btnBook;
    private JButton btnClose;
    private boolean loading;

    public BookingDialog(JFrame owner, Customer customer) {

        super(owner, "Book Ticket", true);

        this.customer = customer;
        movieList = new ArrayList<>(Main.movies);

        setSize(780, 280);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));

        cboMovie = new JComboBox<>();
        cboShow = new JComboBox<>();
        cboSeat = new JComboBox<>();
        lblPrice = new JLabel("Price: -");

        for (Movie movie : movieList) {
            cboMovie.addItem(movie.getMovieID() + " - " + movie.getTitle());
        }

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.add(new JLabel("  Movie:"));
        form.add(cboMovie);
        form.add(new JLabel("  Show:"));
        form.add(cboShow);
        form.add(new JLabel("  Seat:"));
        form.add(cboSeat);
        form.add(new JLabel("  Ticket price:"));
        form.add(lblPrice);
        add(form, BorderLayout.CENTER);

        btnBook = new JButton("Book");
        btnClose = new JButton("Close");

        JPanel buttons = new JPanel();
        buttons.add(btnBook);
        buttons.add(btnClose);
        add(buttons, BorderLayout.SOUTH);

        BookingHandler handler = new BookingHandler();
        cboMovie.addActionListener(handler);
        cboShow.addActionListener(handler);
        btnBook.addActionListener(handler);
        btnClose.addActionListener(handler);

        fillShows();
    }

    private class BookingHandler implements ActionListener {

        public void actionPerformed(ActionEvent event) {

            if (loading) {
                return;
            }

            Object source = event.getSource();

            if (source == cboMovie) {
                fillShows();
            }
            else if (source == cboShow) {
                fillSeats();
            }
            else if (source == btnBook) {
                book();
            }
            else if (source == btnClose) {
                dispose();
            }
        }
    }

    private void fillShows() {

        loading = true;

        cboShow.removeAllItems();
        showList = new ArrayList<>();

        int index = cboMovie.getSelectedIndex();

        if (index >= 0) {

            showList = ShowManager.getShowsForMovie(movieList.get(index).getMovieID());

            for (Show show : showList) {
                cboShow.addItem(ShowManager.describeShow(show));
            }
        }

        loading = false;

        fillSeats();
    }

    private void fillSeats() {

        cboSeat.removeAllItems();
        seatList = new ArrayList<>();

        int index = cboShow.getSelectedIndex();

        if (index < 0) {
            lblPrice.setText("No shows for this movie");
            return;
        }

        Show show = showList.get(index);
        seatList = BookingManager.getFreeSeats(show.getShowID());

        for (String seat : seatList) {
            cboSeat.addItem(seat);
        }

        lblPrice.setText(show.calculatePrice() + " EGP");
    }

    private void book() {

        int showIndex = cboShow.getSelectedIndex();
        int seatIndex = cboSeat.getSelectedIndex();

        if (showIndex < 0 || seatIndex < 0) {
            JOptionPane.showMessageDialog(this,
                "Please choose a movie, a show and a free seat.");
            return;
        }

        try {

            Booking booking = BookingManager.createBooking(
                customer.getUserID(),
                showList.get(showIndex).getShowID(),
                seatList.get(seatIndex)
            );

            JOptionPane.showMessageDialog(this,
                "BOOKING CONFIRMATION\n\n" + BookingManager.describeBooking(booking)
                + "\nPlease pay at the cashier.");

        } catch (InvalidBookingException e) {

            JOptionPane.showMessageDialog(this, e.getMessage(), "Error",
                JOptionPane.ERROR_MESSAGE);
        }

        fillSeats();
    }
}
