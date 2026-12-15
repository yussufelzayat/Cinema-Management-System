package service;

import java.util.*;
import model.*;
import app.Main;
import data.FileManager;

public class ReviewManager {

    public static void addReview(Scanner input, Customer customer) {

    System.out.println("\n======= REVIEW A MOVIE =======");

    try {

        for (Movie movie : Main.movies) {
            movie.getDetails();
            System.out.println("--------------------");
        }

        System.out.print("Enter Movie ID: ");
        int movieID = input.nextInt();

        Movie selectedMovie = null;

        for (Movie movie : Main.movies) {
            if (movie.getMovieID() == movieID) {
                selectedMovie = movie;
                break;
            }
        }

        if (selectedMovie == null) {
            throw new InvalidReviewException("Movie not found.");
        }

        System.out.print("Enter your rating (1-10): ");
        int rating = input.nextInt();
        input.nextLine();

        if (rating < 1 || rating > 10) {
            throw new InvalidReviewException("Rating must be between 1 and 10.");
        }

        System.out.print("Write your comment: ");
        String comment = input.nextLine();

        if (comment.trim().isEmpty()) {
            throw new InvalidReviewException("Review comment cannot be empty.");
        }

        Review review = new Review(
            Main.reviews.size() + 1,
            rating,
            comment,
            "2026-11-03",
            selectedMovie,
            customer
        );

        Main.reviews.add(review);
        FileManager.saveReviews();

        System.out.println("Your review has been submitted successfully!");

    } catch (InvalidReviewException e) {
        System.out.println(e.getMessage());
    }
}

    public static Review addReview(int movieID, int rating, String comment,
            Customer customer) throws InvalidReviewException {

        Movie movie = Main.movieCatalog.getMovie(movieID);

        if (movie == null) {
            throw new InvalidReviewException("Movie not found.");
        }

        if (rating < 1 || rating > 10) {
            throw new InvalidReviewException("Rating must be between 1 and 10.");
        }

        if (comment.trim().isEmpty()) {
            throw new InvalidReviewException("Review comment cannot be empty.");
        }

        Review review = new Review(
            Main.reviews.size() + 1,
            rating,
            comment.trim(),
            Main.today(),
            movie,
            customer
        );

        review.submitReview();

        Main.reviews.add(review);
        FileManager.saveReviews();

        return review;
    }

    public static String getReviewsText(int movieID) {

        Movie movie = Main.movieCatalog.getMovie(movieID);
        String text = "";
        int count = 0;
        int sum = 0;

        for (Review review : Main.reviews) {

            if (review.getMovie().getMovieID() != movieID) {
                continue;
            }

            text += "Rating: " + review.getRating() + "/10\n"
                  + "By: " + review.getCustomer().getName() + "\n"
                  + "Date: " + review.getReviewDate() + "\n"
                  + "Comment: " + review.getComment() + "\n"
                  + "-------------------------------\n";

            count++;
            sum += review.getRating();
        }

        if (count == 0) {
            return "No reviews for " + movie.getTitle() + " yet.";
        }

        double average = (double) sum / count;

        return "Reviews for " + movie.getTitle() + "\n"
             + "Average rating: " + String.format("%.1f", average) + "/10 ("
             + count + " reviews)\n"
             + "-------------------------------\n" + text;
    }
}
