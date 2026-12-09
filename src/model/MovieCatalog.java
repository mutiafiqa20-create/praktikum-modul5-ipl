
package model;

import java.util.List;

public class MovieCatalog {

    private final List<Movie> movies;

    public MovieCatalog() {
        movies = List.of(
            new Movie("M001", "Interstellar"),
            new Movie("M002", "Inception")
        );
    }

    public List<Movie> getMovies() {
        return movies;
    }
}
