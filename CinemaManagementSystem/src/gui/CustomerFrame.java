package gui;

import java.io.IOException;
import java.util.ArrayList;
import javax.swing.*;
import app.Main;
import model.*;
import network.CinemaClient;
import service.*;

public class CustomerFrame extends RoleFrame {

    private Customer customer;
    private JButton btnMovies;
    private JButton btnShows;
    private JButton btnBook;
    private JButton btnMyBookings;
    private JButton btnCancel;
    private JButton btnReview;
    private JButton btnReviews;
    private JButton btnOnline;

    public CustomerFrame(Customer customer) {

        super("Customer Menu", customer);

        this.customer = customer;

        btnMovies = addButton("View Movies");
        btnShows = addButton("View Shows");
        btnBook = addButton("Book Ticket");
        btnMyBookings = addButton("My Bookings");
        btnCancel = addButton("Cancel Booking");
        btnReview = addButton("Review Movie");
        btnReviews = addButton("Movie Reviews");
        btnOnline = addButton("Online Movies (Network)");

        showText("Welcome! Choose an option from the left.");
    }

    protected void handle(Object source) {

        if (source == btnMovies) {
            showText(MovieManager.getMoviesText());
        }
        else if (source == btnShows) {
            showText(ShowManager.getShowsText());
        }
        else if (source == btnBook) {
            bookTicket();
        }
        else if (source == btnMyBookings) {
            showMyBookings();
        }
        else if (source == btnCancel) {
            cancelBooking();
        }
        else if (source == btnReview) {
            reviewMovie();
        }
        else if (source == btnReviews) {
            showReviews();
        }
        else if (source == btnOnline) {
            onlineMovies();
        }
    }

    private void bookTicket() {

        if (Main.movies.isEmpty()) {
            info("No movies available.");
            return;
        }

        BookingDialog dialog = new BookingDialog(this, customer);
        dialog.setVisible(true);
        showMyBookings();
    }

    private void showMyBookings() {
        showText(BookingManager.getBookingsText(
            BookingManager.getCustomerBookings(customer.getUserID())));
    }

    private void cancelBooking() {

        ArrayList<Booking> pending = new ArrayList<>();

        for (Booking booking : BookingManager.getCustomerBookings(customer.getUserID())) {
            if (booking.getStatus().equalsIgnoreCase("Pending")) {
                pending.add(booking);
            }
        }

        if (pending.isEmpty()) {
            info("You have no pending bookings to cancel.");
            return;
        }

        String[] labels = new String[pending.size()];

        for (int i = 0; i < pending.size(); i++) {
            labels[i] = BookingManager.bookingLabel(pending.get(i));
        }

        int index = chooseIndex("Cancel Booking", "Choose the booking to cancel:", labels);

        if (index < 0) {
            return;
        }

        boolean done = BookingManager.cancelBooking(
            pending.get(index).getBookingID(), customer.getUserID());

        if (done) {
            info("Booking cancelled successfully!");
            showMyBookings();
        }
        else {
            error("Pending booking not found.");
        }
    }

    private Movie chooseMovie(String title) {

        ArrayList<Movie> movies = new ArrayList<>(Main.movies);

        int index = chooseIndex(title, "Choose a movie:", movieLabels(movies));

        if (index < 0) {
            return null;
        }

        return movies.get(index);
    }

    private void reviewMovie() {

        Movie movie = chooseMovie("Review Movie");

        if (movie == null) {
            return;
        }

        JComboBox<Integer> cboRating = new JComboBox<>();

        for (int i = 1; i <= 10; i++) {
            cboRating.addItem(i);
        }

        cboRating.setSelectedItem(5);

        JTextField txtComment = new JTextField(25);

        Object[] fields = {
            "Movie: " + movie.getTitle(),
            "Rating (1-10):", cboRating,
            "Comment:", txtComment
        };

        while (askForm("Review Movie", fields)) {

            try {

                ReviewManager.addReview(movie.getMovieID(),
                    (Integer) cboRating.getSelectedItem(),
                    txtComment.getText(), customer);

                info("Your review has been submitted successfully!");
                showText(ReviewManager.getReviewsText(movie.getMovieID()));
                return;

            } catch (InvalidReviewException e) {

                error(e.getMessage());
            }
        }
    }

    private void showReviews() {

        Movie movie = chooseMovie("Movie Reviews");

        if (movie != null) {
            showText(ReviewManager.getReviewsText(movie.getMovieID()));
        }
    }

    private void onlineMovies() {

        try {
            showText("Movies received from the cinema server:\n\n"
                + CinemaClient.send("MOVIES"));
        } catch (IOException e) {
            error("Cannot reach the cinema server.");
        }
    }
}
