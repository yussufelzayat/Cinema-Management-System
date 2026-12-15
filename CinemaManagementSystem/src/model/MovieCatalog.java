
package model;

import java.util.HashMap;
import java.util.ArrayList;

public class MovieCatalog {

    private HashMap<Integer, Movie> movies;

    public MovieCatalog() {
        movies = new HashMap<>();
    }

    public void addMovie(Movie movie) {
        movies.put(movie.getMovieID(), movie);
    }

    public Movie getMovie(int movieID) {
        return movies.get(movieID);
    }

    public void removeMovie(int movieID) {
        movies.remove(movieID);
    }

    public ArrayList<Movie> getAllMovies() {
        return new ArrayList<>(movies.values());
    }
}
