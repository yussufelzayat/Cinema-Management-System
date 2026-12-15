package service;

import java.util.*;
import model.*;
import app.Main;
import data.FileManager;

public class ShowManager {

    public static void viewShows() {

    System.out.println("\n======= AVAILABLE SHOWS =======");

    if (Main.shows.isEmpty()) {
        System.out.println("No shows available.");
        return;
    }

    for (Show show : Main.shows) {

        for (Movie movie : Main.movies) {

            if (movie.getMovieID() == show.getMovieID()) {

                double finalPrice = show.calculatePrice();

                System.out.println("Show ID: " + show.getShowID());
                System.out.println("Movie: " + movie.getTitle());
                System.out.println("Experience: " + show.getExperienceType());
                System.out.println("Hall: " + show.getHallID());
                System.out.println("Date: " + show.getShowDate());
                System.out.println("Time: " + show.getShowTime());
                System.out.println("Ticket Price: " + finalPrice + " EGP");

                System.out.println("-------------------------------");
            }
        }
    }
}

    public static void manageShows(Scanner input) {

        int choice = 0;

        while (choice != 4) {

            System.out.println("\n======= MANAGE SHOWS =======");
            System.out.println("1. Add Show");
            System.out.println("2. Update Show");
            System.out.println("3. Delete Show");
            System.out.println("4. Back");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            if (choice == 1) {
                addShow(input);
                FileManager.saveShows();
            }
            else if (choice == 2) {
                updateShow(input);
                FileManager.saveShows();
            }
            else if (choice == 3) {
                deleteShow(input);
                FileManager.saveShows();
            }
            else if (choice != 4) {
                System.out.println("Invalid choice.");
            }
        }
    }

    public static void addShow(Scanner input) {

    System.out.println("\n======= ADD SHOW =======");

    if (Main.movies.isEmpty()) {
        System.out.println("No movies available. Add a movie first.");
        return;
    }

    System.out.println("\nAvailable Movies:");

    for (Movie movie : Main.movies) {
        System.out.println(movie.getMovieID() + ". " + movie.getTitle());
    }

    System.out.print("Choose a movie ID: ");
    int movieID = input.nextInt();

    boolean movieExists = false;

    for (Movie movie : Main.movies) {
        if (movie.getMovieID() == movieID) {
            movieExists = true;
            break;
        }
    }

    if (!movieExists) {
        System.out.println("Movie not found.");
        return;
    }

    System.out.print("Enter show ID: ");
    int id = input.nextInt();

    System.out.println("\nAvailable Halls:");

    for (int i = 1; i <= 8; i++) {
        System.out.println("Hall " + i);
    }

    System.out.print("Choose hall ID (1-8): ");
    int hallID = input.nextInt();

    if (hallID < 1 || hallID > 8) {
        System.out.println("Invalid hall ID.");
        return;
    }

    input.nextLine();

    System.out.print("Enter show date: ");
    String date = input.nextLine();

    System.out.print("Enter show time: ");
    String time = input.nextLine();

    System.out.println("\nSelect Cinema Experience:");
    System.out.println("1. Standard");
    System.out.println("2. Premiere");
    System.out.println("3. SCREENX");
    System.out.println("4. 4DX");

    System.out.print("Choose experience: ");
    int choice = input.nextInt();

    String experienceType;

    switch (choice) {
        case 1:
            experienceType = "Standard";
            break;
        case 2:
            experienceType = "Premiere";
            break;
        case 3:
            experienceType = "SCREENX";
            break;
        case 4:
            experienceType = "4DX";
            break;
        default:
            System.out.println("Invalid experience.");
            return;
    }

    System.out.print("Enter time multiplier: ");
    double multiplier = input.nextDouble();

    Show show = new Show(
        id, movieID, hallID, time, date, multiplier, experienceType
    );

    Main.shows.add(show);
    FileManager.saveShows();

    System.out.println("Show added successfully!");
}

    public static void updateShow(Scanner input) {

    System.out.print("\nEnter show ID to update: ");
    int id = input.nextInt();
    input.nextLine();

    for (Show show : Main.shows) {

        if (show.getShowID() == id) {

            System.out.println("\nAvailable Movies:");

            for (Movie movie : Main.movies) {
                System.out.println(movie.getMovieID() + ". " + movie.getTitle());
            }

            System.out.print("Enter new movie ID: ");
            int movieID = input.nextInt();
            input.nextLine();

            boolean movieExists = false;

            for (Movie movie : Main.movies) {
                if (movie.getMovieID() == movieID) {
                    movieExists = true;
                    break;
                }
            }

            if (!movieExists) {
                System.out.println("Movie not found. Update cancelled.");
                return;
            }

            System.out.println("\nAvailable Halls:");

            for (int i = 1; i <= 8; i++) {
                System.out.println("Hall " + i);
            }

            System.out.print("Enter new hall ID (1-8): ");
            int hallID = input.nextInt();
            input.nextLine();

            if (hallID < 1 || hallID > 8) {
                System.out.println("Invalid hall ID.");
                return;
            }

            System.out.print("Enter new date: ");
            String date = input.nextLine();

            System.out.print("Enter new time: ");
            String time = input.nextLine();

            System.out.println("\nSelect New Cinema Experience:");
            System.out.println("1. Standard");
            System.out.println("2. Premiere");
            System.out.println("3. SCREENX");
            System.out.println("4. 4DX");

            System.out.print("Choose experience: ");
            int choice = input.nextInt();

            String experienceType;

            switch (choice) {
                case 1:
                    experienceType = "Standard";
                    break;
                case 2:
                    experienceType = "Premiere";
                    break;
                case 3:
                    experienceType = "SCREENX";
                    break;
                case 4:
                    experienceType = "4DX";
                    break;
                default:
                    System.out.println("Invalid experience.");
                    return;
            }

            System.out.print("Enter new time multiplier: ");
            double multiplier = input.nextDouble();

            show.setMovieID(movieID);
            show.setHallID(hallID);
            show.setShowDate(date);
            show.setShowTime(time);
            show.setTimeMultiplier(multiplier);
            show.setExperienceType(experienceType);

            FileManager.saveShows();

            System.out.println("Show updated successfully!");
            return;
        }
    }

    System.out.println("Show not found.");
}

    public static void deleteShow(Scanner input) {

        System.out.print("\nEnter show ID to delete: ");
        int id = input.nextInt();

        for (int i = 0; i < Main.shows.size(); i++) {

            if (Main.shows.get(i).getShowID() == id) {

                Main.shows.remove(i);

                System.out.println("Show deleted successfully!");
                return;
            }
        }

        System.out.println("Show not found.");
    }

    public static int nextShowID() {

        int max = 0;

        for (Show show : Main.shows) {
            if (show.getShowID() > max) {
                max = show.getShowID();
            }
        }

        return max + 1;
    }

    public static Show findShow(int id) {

        for (Show show : Main.shows) {
            if (show.getShowID() == id) {
                return show;
            }
        }

        return null;
    }

    public static void addShow(Show show) {
        Main.shows.add(show);
        FileManager.saveShows();
    }

    public static boolean updateShow(Show updated) {

        Show show = findShow(updated.getShowID());

        if (show == null) {
            return false;
        }

        show.setMovieID(updated.getMovieID());
        show.setHallID(updated.getHallID());
        show.setShowDate(updated.getShowDate());
        show.setShowTime(updated.getShowTime());
        show.setTimeMultiplier(updated.getTimeMultiplier());
        show.setExperienceType(updated.getExperienceType());

        FileManager.saveShows();

        return true;
    }

    public static boolean deleteShow(int id) {

        Show show = findShow(id);

        if (show == null) {
            return false;
        }

        Main.shows.remove(show);
        FileManager.saveShows();

        return true;
    }

    public static void deleteShowsOfMovie(int movieID) {

        for (int i = Main.shows.size() - 1; i >= 0; i--) {
            if (Main.shows.get(i).getMovieID() == movieID) {
                Main.shows.remove(i);
            }
        }

        FileManager.saveShows();
    }

    public static ArrayList<Show> getShowsForMovie(int movieID) {

        ArrayList<Show> list = new ArrayList<>();

        for (Show show : Main.shows) {
            if (show.getMovieID() == movieID) {
                list.add(show);
            }
        }

        return list;
    }

    public static String describeShow(Show show) {
        return "Show " + show.getShowID()
             + " | " + show.getShowDate() + " " + show.getShowTime()
             + " | " + show.getExperienceType()
             + " | Hall " + show.getHallID()
             + " | " + show.calculatePrice() + " EGP";
    }

    public static String getShowsText() {

        String text = "";

        for (Show show : new ArrayList<>(Main.shows)) {

            Movie movie = Main.movieCatalog.getMovie(show.getMovieID());

            if (movie == null) {
                continue;
            }

            text += "Show ID: " + show.getShowID() + "\n"
                  + "Movie: " + movie.getTitle() + "\n"
                  + "Experience: " + show.getExperienceType() + "\n"
                  + "Hall: " + show.getHallID() + "\n"
                  + "Date: " + show.getShowDate() + "\n"
                  + "Time: " + show.getShowTime() + "\n"
                  + "Ticket Price: " + show.calculatePrice() + " EGP\n"
                  + "-------------------------------\n";
        }

        if (text.isEmpty()) {
            return "No shows available.";
        }

        return text;
    }
}
