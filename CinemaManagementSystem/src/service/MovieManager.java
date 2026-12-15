package service;

import java.util.*;
import model.*;
import app.Main;
import data.FileManager;

public class MovieManager {

    public static void viewMovies() {

        System.out.println("\n======= AVAILABLE MOVIES =======");

        if (Main.movies.isEmpty()) {
            System.out.println("No movies available.");
        }
        else {
            for (Movie movie : Main.movies) {
                System.out.println("ID: " + movie.getMovieID());
                System.out.println("Title: " + movie.getTitle());
                System.out.println("Duration: " + movie.getDuration() + " minutes");
                System.out.println("-------------------------------");
            }
        }
    }

    public static void addMovie(Scanner input) {

    System.out.println("\n======= ADD MOVIE =======");

    System.out.print("Enter movie ID: ");
    int id = input.nextInt();
    input.nextLine();

    System.out.print("Enter movie title: ");
    String title = input.nextLine();

    System.out.print("Enter movie duration: ");
    int duration = input.nextInt();

    Movie movie = new Movie(id, title, duration);
    Main.movies.add(movie);
    Main.movieCatalog.addMovie(movie);
    FileManager.saveMovies();

    System.out.println("Movie added successfully!");
}

    public static void updateMovie(Scanner input) {

        System.out.print("Enter movie ID to update: ");
        int id = input.nextInt();
        input.nextLine();

        for (Movie movie : Main.movies) {

            if (movie.getMovieID() == id) {

                System.out.print("Enter new title: ");
                String title = input.nextLine();

                System.out.print("Enter new duration: ");
                int duration = input.nextInt();

                movie.setTitle(title);
                movie.setDuration(duration);
                FileManager.saveMovies();

                System.out.println("Movie updated successfully!");
                return;
            }
        }

        System.out.println("Movie not found.");
    }

    public static void deleteMovie(Scanner input) {

        System.out.print("Enter movie ID to delete: ");
        int id = input.nextInt();

        for (int i = 0; i < Main.movies.size(); i++) {

            if (Main.movies.get(i).getMovieID() == id) {
                Main.movies.remove(i);
                Main.movieCatalog.removeMovie(id);
                FileManager.saveMovies();

                System.out.println("Movie deleted successfully!");
                return;
            }
        }

        System.out.println("Movie not found.");
    }

    public static void searchMovie(Scanner input) {
    System.out.print("Enter movie ID to search: ");
    int id = input.nextInt();

    Movie movie = Main.movieCatalog.getMovie(id);

    if (movie != null) {
        System.out.println("\nMovie Found!");
        System.out.println("ID: " + movie.getMovieID());
        System.out.println("Title: " + movie.getTitle());
        System.out.println("Duration: " + movie.getDuration() + " minutes");
    } else {
        System.out.println("Movie not found.");
    }
}

    public static int nextMovieID() {

        int max = 0;

        for (Movie movie : Main.movies) {
            if (movie.getMovieID() > max) {
                max = movie.getMovieID();
            }
        }

        return max + 1;
    }

    public static Movie addMovie(String title, int duration) {

        Movie movie = new Movie(nextMovieID(), title, duration);

        Main.movies.add(movie);
        Main.movieCatalog.addMovie(movie);
        FileManager.saveMovies();

        return movie;
    }

    public static boolean updateMovie(int id, String title, int duration) {

        Movie movie = Main.movieCatalog.getMovie(id);

        if (movie == null) {
            return false;
        }

        movie.setTitle(title);
        movie.setDuration(duration);
        FileManager.saveMovies();

        return true;
    }

    public static boolean hasActiveBookings(int movieID) {

        for (Show show : Main.shows) {
            if (show.getMovieID() == movieID
                    && BookingManager.showHasActiveBookings(show.getShowID())) {
                return true;
            }
        }

        return false;
    }

    public static boolean deleteMovie(int id) {

        Movie movie = Main.movieCatalog.getMovie(id);

        if (movie == null) {
            return false;
        }

        Main.movies.remove(movie);
        Main.movieCatalog.removeMovie(id);
        FileManager.saveMovies();

        ShowManager.deleteShowsOfMovie(id);

        return true;
    }

    public static Movie findMovie(int id) {
        return Main.movieCatalog.getMovie(id);
    }

    public static String getMovieText(Movie movie) {
        return "ID: " + movie.getMovieID() + "\n"
             + "Title: " + movie.getTitle() + "\n"
             + "Duration: " + movie.getDuration() + " minutes\n";
    }

    public static String getMoviesText() {

        if (Main.movies.isEmpty()) {
            return "No movies available.";
        }

        String text = "";

        for (Movie movie : new ArrayList<>(Main.movies)) {
            text += getMovieText(movie) + "-------------------------------\n";
        }

        return text;
    }
}
