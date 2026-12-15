package gui;

import java.util.ArrayList;
import javax.swing.*;
import app.Main;
import model.*;
import service.*;

public class AdminFrame extends RoleFrame {

    private JButton btnViewMovies;
    private JButton btnAddMovie;
    private JButton btnUpdateMovie;
    private JButton btnDeleteMovie;
    private JButton btnSearchMovie;
    private JButton btnViewShows;
    private JButton btnAddShow;
    private JButton btnUpdateShow;
    private JButton btnDeleteShow;

    public AdminFrame(Employee admin) {

        super("Admin Menu", admin);

        btnViewMovies = addButton("View Movies");
        btnAddMovie = addButton("Add Movie");
        btnUpdateMovie = addButton("Update Movie");
        btnDeleteMovie = addButton("Delete Movie");
        btnSearchMovie = addButton("Search Movie");
        btnViewShows = addButton("View Shows");
        btnAddShow = addButton("Add Show");
        btnUpdateShow = addButton("Update Show");
        btnDeleteShow = addButton("Delete Show");

        showText("Welcome! Choose an option from the left.");
    }

    protected void handle(Object source) {

        if (source == btnViewMovies) {
            showText(MovieManager.getMoviesText());
        }
        else if (source == btnAddMovie) {
            addMovie();
        }
        else if (source == btnUpdateMovie) {
            updateMovie();
        }
        else if (source == btnDeleteMovie) {
            deleteMovie();
        }
        else if (source == btnSearchMovie) {
            searchMovie();
        }
        else if (source == btnViewShows) {
            showText(ShowManager.getShowsText());
        }
        else if (source == btnAddShow) {
            addShow();
        }
        else if (source == btnUpdateShow) {
            updateShow();
        }
        else if (source == btnDeleteShow) {
            deleteShow();
        }
    }

    private void addMovie() {

        JTextField txtTitle = new JTextField(20);
        JTextField txtDuration = new JTextField(20);

        Object[] fields = {
            "Title:", txtTitle,
            "Duration (minutes):", txtDuration
        };

        while (askForm("Add Movie", fields)) {

            String title = txtTitle.getText().trim();
            int duration = toInt(txtDuration.getText());

            if (title.isEmpty() || duration <= 0) {
                error("Enter a title and a duration greater than 0.");
                continue;
            }

            Movie movie = MovieManager.addMovie(title, duration);
            showText("Movie added successfully!\n\n" + MovieManager.getMovieText(movie));
            return;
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

    private void updateMovie() {

        Movie movie = chooseMovie("Update Movie");

        if (movie == null) {
            return;
        }

        JTextField txtTitle = new JTextField(movie.getTitle(), 20);
        JTextField txtDuration = new JTextField("" + movie.getDuration(), 20);

        Object[] fields = {
            "Title:", txtTitle,
            "Duration (minutes):", txtDuration
        };

        while (askForm("Update Movie", fields)) {

            String title = txtTitle.getText().trim();
            int duration = toInt(txtDuration.getText());

            if (title.isEmpty() || duration <= 0) {
                error("Enter a title and a duration greater than 0.");
                continue;
            }

            MovieManager.updateMovie(movie.getMovieID(), title, duration);
            showText("Movie updated successfully!\n\n"
                + MovieManager.getMovieText(MovieManager.findMovie(movie.getMovieID())));
            return;
        }
    }

    private void deleteMovie() {

        Movie movie = chooseMovie("Delete Movie");

        if (movie == null) {
            return;
        }

        if (MovieManager.hasActiveBookings(movie.getMovieID())) {
            error("This movie has active bookings and cannot be deleted.");
            return;
        }

        if (!confirm("Delete \"" + movie.getTitle() + "\" and all of its shows?")) {
            return;
        }

        MovieManager.deleteMovie(movie.getMovieID());
        showText("Movie deleted successfully!");
    }

    private void searchMovie() {

        String text = JOptionPane.showInputDialog(this, "Enter movie ID to search:");

        if (text == null) {
            return;
        }

        Movie movie = MovieManager.findMovie(toInt(text));

        if (movie == null) {
            showText("Movie not found.");
        }
        else {
            showText("Movie Found!\n\n" + MovieManager.getMovieText(movie));
        }
    }

    private Show askShow(String title, Show old) {

        ArrayList<Movie> movies = new ArrayList<>(Main.movies);

        if (movies.isEmpty()) {
            error("No movies available. Add a movie first.");
            return null;
        }

        JComboBox<String> cboMovie = new JComboBox<>(movieLabels(movies));
        JComboBox<Integer> cboHall = new JComboBox<>();

        for (int i = 1; i <= 8; i++) {
            cboHall.addItem(i);
        }

        JTextField txtDate = new JTextField(Main.today(), 20);
        JTextField txtTime = new JTextField("12:00", 20);
        JTextField txtMultiplier = new JTextField("1.0", 20);

        JComboBox<String> cboExperience = new JComboBox<>(
            new String[]{"Standard", "Premiere", "SCREENX", "4DX"});

        if (old != null) {

            for (int i = 0; i < movies.size(); i++) {
                if (movies.get(i).getMovieID() == old.getMovieID()) {
                    cboMovie.setSelectedIndex(i);
                }
            }

            cboHall.setSelectedItem(old.getHallID());
            txtDate.setText(old.getShowDate());
            txtTime.setText(old.getShowTime());
            txtMultiplier.setText("" + old.getTimeMultiplier());
            cboExperience.setSelectedItem(old.getExperienceType());
        }

        Object[] fields = {
            "Movie:", cboMovie,
            "Hall:", cboHall,
            "Date (dd/MM/yyyy):", txtDate,
            "Time (HH:mm):", txtTime,
            "Experience:", cboExperience,
            "Time multiplier:", txtMultiplier
        };

        while (askForm(title, fields)) {

            String date = txtDate.getText().trim();
            String time = txtTime.getText().trim();
            double multiplier = toDouble(txtMultiplier.getText());

            if (!date.matches("\\d{2}/\\d{2}/\\d{4}")) {
                error("Date must look like 03/11/2026.");
                continue;
            }

            if (!time.matches("\\d{1,2}:\\d{2}")) {
                error("Time must look like 19:00.");
                continue;
            }

            if (multiplier <= 0) {
                error("Time multiplier must be a number greater than 0.");
                continue;
            }

            int showID = ShowManager.nextShowID();

            if (old != null) {
                showID = old.getShowID();
            }

            return new Show(
                showID,
                movies.get(cboMovie.getSelectedIndex()).getMovieID(),
                (Integer) cboHall.getSelectedItem(),
                time,
                date,
                multiplier,
                (String) cboExperience.getSelectedItem()
            );
        }

        return null;
    }

    private Show chooseShow(String title) {

        ArrayList<Show> shows = new ArrayList<>(Main.shows);
        String[] labels = new String[shows.size()];

        for (int i = 0; i < shows.size(); i++) {

            Movie movie = MovieManager.findMovie(shows.get(i).getMovieID());
            String name = "Unknown movie";

            if (movie != null) {
                name = movie.getTitle();
            }

            labels[i] = name + " | " + ShowManager.describeShow(shows.get(i));
        }

        int index = chooseIndex(title, "Choose a show:", labels);

        if (index < 0) {
            return null;
        }

        return shows.get(index);
    }

    private void addShow() {

        Show show = askShow("Add Show", null);

        if (show == null) {
            return;
        }

        ShowManager.addShow(show);
        showText("Show added successfully!\n\n" + ShowManager.getShowsText());
    }

    private void updateShow() {

        Show show = chooseShow("Update Show");

        if (show == null) {
            return;
        }

        if (BookingManager.showHasActiveBookings(show.getShowID())) {
            error("This show already has bookings and cannot be changed.");
            return;
        }

        Show updated = askShow("Update Show", show);

        if (updated == null) {
            return;
        }

        ShowManager.updateShow(updated);
        showText("Show updated successfully!\n\n" + ShowManager.getShowsText());
    }

    private void deleteShow() {

        Show show = chooseShow("Delete Show");

        if (show == null) {
            return;
        }

        if (BookingManager.showHasActiveBookings(show.getShowID())) {
            error("This show already has bookings and cannot be deleted.");
            return;
        }

        if (!confirm("Delete show " + show.getShowID() + "?")) {
            return;
        }

        ShowManager.deleteShow(show.getShowID());
        showText("Show deleted successfully!\n\n" + ShowManager.getShowsText());
    }
}
