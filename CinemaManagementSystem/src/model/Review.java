
package model;
import java.io.Serializable;


public class Review implements Serializable{

    private int reviewID;
    private int rating;
    private String comment;
    private String reviewDate;
    private Movie movie;
    private Customer customer;

    public Review(int reviewID, int rating, String comment,
                  String reviewDate, Movie movie, Customer customer) {

        this.reviewID = reviewID;
        this.rating = rating;
        this.comment = comment;
        this.reviewDate = reviewDate;
        this.movie = movie;
        this.customer = customer;
    }

    public void submitReview() {
        System.out.println("Review submitted successfully!");
    }

    public int getReviewID() {
        return reviewID;
    }

    public int getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }

    public String getReviewDate() {
        return reviewDate;
    }

    public Movie getMovie() {
        return movie;
    }

    public Customer getCustomer() {
        return customer;
    }
}
