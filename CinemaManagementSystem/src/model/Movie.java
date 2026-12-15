
package model;
import java.io.Serializable;


public class Movie implements Serializable{

    private int movieID;
    private String title;
    private int duration;

    public Movie(int movieID, String title, int duration) {
        this.movieID = movieID;
        this.title = title;
        this.duration = duration;
    }

    public void getDetails() {
        System.out.println("Movie ID: " + movieID);
        System.out.println("Title: " + title);
        System.out.println("Duration: " + duration + " minutes");
    }
    
    
    
public int getMovieID() {
    return movieID;
}

public String getTitle() {
    return title;
}

public int getDuration() {
    return duration;
}

public void setTitle(String title) {
    this.title = title;
}

public void setDuration(int duration) {
    this.duration = duration;
}

}






























