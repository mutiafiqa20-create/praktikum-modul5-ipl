
import model.Movie;

public class MovieTest {

    public static void main(String[] args) {
        testValidMovie();
        testInvalidId();
        testInvalidTitle();

        System.out.println(
            "\nSemua pengujian Movie berhasil."
        );
    }

    private static void testValidMovie() {
        Movie movie = new Movie("M001", "Interstellar");

        check(
            movie.getId().equals("M001"),
            "ID film tidak sesuai."
        );

        check(
            movie.getTitle().equals("Interstellar"),
            "Judul film tidak sesuai."
        );

        System.out.println("[PASS] Movie dengan atribut valid.");
    }

    private static void testInvalidId() {
        expectException(() -> new Movie(null, "Interstellar"));
        expectException(() -> new Movie("", "Interstellar"));
        expectException(() -> new Movie("   ", "Interstellar"));

        System.out.println("[PASS] Validasi ID film.");
    }

    private static void testInvalidTitle() {
        expectException(() -> new Movie("M001", null));
        expectException(() -> new Movie("M001", ""));
        expectException(() -> new Movie("M001", "   "));

        System.out.println("[PASS] Validasi judul film.");
    }

    private static void expectException(Runnable action) {
        try {
            action.run();
            throw new AssertionError(
                "Seharusnya IllegalArgumentException."
            );
        } catch (IllegalArgumentException expected) {
            // Exception sesuai dengan hasil yang diharapkan.
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
