import model.Cinema;

public class CinemaTest {

    public static void main(String[] args) {

        testValidCinema();
        testInvalidId();
        testInvalidName();
        testInvalidPrice();

        System.out.println("\nSemua pengujian Cinema berhasil.");
    }

    private static void testValidCinema() {

        Cinema cinema = new Cinema("C001", "Standard", 35000.0) {
            @Override
            public Double calculateAdminFee(Double subtotal) {
                return subtotal * 0.10;
            }
        };

        check(cinema.getId().equals("C001"), "ID harus sesuai.");
        check(cinema.getName().equals("Standard"), "Nama harus sesuai.");
        check(cinema.getPrice().equals(35000.0), "Harga harus sesuai.");

        check(
            cinema.calculateAdminFee(35000.0).equals(3500.0),
            "Perhitungan admin harus sesuai."
        );

        System.out.println("[PASS] Cinema dengan atribut valid.");
    }

    private static void testInvalidId() {
        expectException(() -> createCinema(null, "Standard", 35000.0));
        expectException(() -> createCinema("", "Standard", 35000.0));
        expectException(() -> createCinema("   ", "Standard", 35000.0));

        System.out.println("[PASS] Validasi ID.");
    }

    private static void testInvalidName() {
        expectException(() -> createCinema("C001", null, 35000.0));
        expectException(() -> createCinema("C001", "", 35000.0));
        expectException(() -> createCinema("C001", "   ", 35000.0));

        System.out.println("[PASS] Validasi nama.");
    }

    private static void testInvalidPrice() {
        expectException(() -> createCinema("C001", "Standard", null));
        expectException(() -> createCinema("C001", "Standard", 0.0));
        expectException(() -> createCinema("C001", "Standard", -1000.0));
        expectException(() -> createCinema("C001", "Standard", Double.NaN));
        expectException(() -> createCinema(
            "C001", "Standard", Double.POSITIVE_INFINITY
        ));
        expectException(() -> createCinema(
            "C001", "Standard", Double.NEGATIVE_INFINITY
        ));

        System.out.println("[PASS] Validasi harga.");
    }

    private static Cinema createCinema(
        String id, String name, Double price
    ) {
        return new Cinema(id, name, price) {
            @Override
            public Double calculateAdminFee(Double subtotal) {
                return subtotal * 0.10;
            }
        };
    }

    private static void expectException(Runnable action) {
        try {
            action.run();
            throw new AssertionError("Seharusnya IllegalArgumentException.");
        } catch (IllegalArgumentException expected) {
            // Pengujian berhasil.
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}