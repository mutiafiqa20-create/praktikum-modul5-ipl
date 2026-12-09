
import model.Movie;
import model.MovieCatalog;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MovieCatalogTest {

    public static void main(String[] args) {
        testCatalogSize();
        testUniqueIds();
        testCatalogContent();
        testImmutableCatalog();

        System.out.println(
            "\nSemua pengujian MovieCatalog berhasil."
        );
    }

    private static void testCatalogSize() {
        MovieCatalog catalog = new MovieCatalog();

        check(
            catalog.getMovies().size() >= 2,
            "Katalog harus memiliki minimal dua film."
        );

        System.out.println("[PASS] Jumlah film dalam katalog.");
    }

    private static void testUniqueIds() {
        MovieCatalog catalog = new MovieCatalog();
        Set<String> ids = new HashSet<>();

        for (Movie movie : catalog.getMovies()) {
            check(
                ids.add(movie.getId()),
                "Terdapat ID film yang duplikat."
            );
        }

        System.out.println("[PASS] Keunikan ID film.");
    }

    private static void testCatalogContent() {
        List<Movie> movies = new MovieCatalog().getMovies();

        check(movies.get(0).getId().equals("M001"), "ID salah.");
        check(movies.get(0).getTitle().equals("Interstellar"),
            "Judul film pertama salah.");

        check(movies.get(1).getId().equals("M002"), "ID salah.");
        check(movies.get(1).getTitle().equals("Inception"),
            "Judul film kedua salah.");

        System.out.println("[PASS] Isi katalog film.");
    }

    private static void testImmutableCatalog() {
        List<Movie> movies = new MovieCatalog().getMovies();
        Movie newMovie = new Movie("M003", "Avatar");

        expectException(() -> movies.add(newMovie));
        expectException(() -> movies.remove(0));
        expectException(() -> movies.set(0, newMovie));

        System.out.println("[PASS] Perlindungan katalog film.");
    }

    private static void expectException(Runnable action) {
        try {
            action.run();
            throw new AssertionError(
                "Seharusnya UnsupportedOperationException."
            );
        } catch (UnsupportedOperationException expected) {
            // Exception sesuai dengan hasil yang diharapkan.
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
