
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Class representing a Movie
class Movie implements Comparable<Movie> {

    private final String title;
    private final int releaseYear;
    private final double rating;

    // Constructor
    public Movie(String title, int releaseYear, double rating) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.rating = rating;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public double getRating() {
        return rating;
    }

    // Defining natural sorting order
    @Override
    public int compareTo(Movie other) {

        int result = Double.compare(this.rating, other.rating);

        // If ratings are equal, sort by movie title
        if (result == 0) {
            return this.title.compareToIgnoreCase(other.title);
            // compareToIgnoreCase() compares strings without considering uppercase and lowercase differences.
        }

        return result;
    }

    // String representation of Movie
    @Override
    public String toString() {
        return "Movie: " + title
                + " | Year: " + releaseYear
                + " | Rating: " + rating;
    }
}

// Class responsible for managing movies
class MovieManager {

    private final List<Movie> movies = new ArrayList<>();

    // Method to add a movie
    public boolean addMovie(String title, int releaseYear, double rating) {

        if (title == null || title.trim().isEmpty()) {
            System.out.println("Invalid movie title.");
            return false;
        }

        if (releaseYear <= 0) {
            System.out.println("Invalid release year.");
            return false;
        }

        if (!Double.isFinite(rating) || rating < 0 || rating > 10) {
            System.out.println("Invalid rating. Use 0 to 10.");
            return false;
        }

        Movie movie = new Movie(
                title.trim(), releaseYear, rating
        );

        movies.add(movie);
        return true;
    }

    // Method to sort movies by natural ordering
    public void sortMoviesByRating() {

        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        Collections.sort(movies);
    }

    // Method to display all movies
    public void displayMovies() {

        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        System.out.println("\nMovies:");

        for (Movie movie : movies) {
            System.out.println(movie);
        }

        System.out.println("Total movies: " + movies.size());
    }

    // Method to return total movies
    public int getMovieCount() {
        return movies.size();
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        MovieManager manager = new MovieManager();

        // Adding movies
        manager.addMovie("Avengers", 2019, 8.5);
        manager.addMovie("Inception", 2010, 9.0);
        manager.addMovie("Interstellar", 2014, 8.7);
        manager.addMovie("Joker", 2019, 7.5);
        manager.addMovie("Batman", 2022, 8.5);

        // Testing invalid inputs
        manager.addMovie(null, 2020, 8.0);
        manager.addMovie("Invalid Movie", -2020, 7.0);
        manager.addMovie("Invalid Rating", 2020, 11.0);

        // Display original list
        System.out.println("Before sorting:");
        manager.displayMovies();

        // Sort movies by rating
        manager.sortMoviesByRating();

        // Display sorted list
        System.out.println("\nAfter sorting by rating:");
        manager.displayMovies();

        // Total movie count
        System.out.println(
            "\nTotal movies: " + manager.getMovieCount()
        );
    }
}
