
package model;
import java.io.Serializable;


public class Show implements Serializable{

    private static final double STANDARD_PRICE = 150;
    private static final double PREMIERE_PRICE = 200;
    private static final double SCREENX_PRICE = 230;
    private static final double FOURDX_PRICE = 260;

    private int showID;
    private int movieID;
    private int hallID;
    private String showTime;
    private String showDate;
    private double timeMultiplier;
    private String experienceType;

    public Show(int showID, int movieID, int hallID, String showTime,
                String showDate, double timeMultiplier, String experienceType) {

        this.showID = showID;
        this.movieID = movieID;
        this.hallID = hallID;
        this.showTime = showTime;
        this.showDate = showDate;
        this.timeMultiplier = timeMultiplier;
        this.experienceType = experienceType;
    }

    public int getShowID() {
        return showID;
    }

    public int getMovieID() {
        return movieID;
    }

    public int getHallID() {
        return hallID;
    }

    public String getShowTime() {
        return showTime;
    }

    public String getShowDate() {
        return showDate;
    }

    public double getTimeMultiplier() {
        return timeMultiplier;
    }

    public String getExperienceType() {
        return experienceType;
    }

    public double calculatePrice() {

        double basePrice = 0;

        switch (experienceType.toLowerCase()) {

            case "standard":
                basePrice = STANDARD_PRICE;
                break;

            case "premiere":
                basePrice = PREMIERE_PRICE;
                break;

            case "screenx":
                basePrice = SCREENX_PRICE;
                break;

            case "4dx":
                basePrice = FOURDX_PRICE;
                break;
        }

        return basePrice * timeMultiplier;
    }

    public void setMovieID(int movieID) {
        this.movieID = movieID;
    }

    public void setHallID(int hallID) {
        this.hallID = hallID;
    }

    public void setShowTime(String showTime) {
        this.showTime = showTime;
    }

    public void setShowDate(String showDate) {
        this.showDate = showDate;
    }

    public void setTimeMultiplier(double timeMultiplier) {
        this.timeMultiplier = timeMultiplier;
    }

    public void setExperienceType(String experienceType) {
        this.experienceType = experienceType;
    }
}
