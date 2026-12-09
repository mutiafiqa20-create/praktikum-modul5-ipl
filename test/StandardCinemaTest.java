import model.Cinema;
import model.StandardCinema;

public class StandardCinemaTest {

    public static void main(String[] args) {
        testAttributes();
        testSingleTicket();
        testMultipleTickets();
        testInvalidSubtotal();
        testPolymorphism();

        System.out.println(
            "\nSemua pengujian StandardCinema berhasil."
        );
    }

    private static void testAttributes() {
        StandardCinema cinema = new StandardCinema();

        check(cinema.getId().equals("STD"), "ID tidak sesuai.");
        check(cinema.getName().equals("Standard"), "Nama tidak sesuai.");
        check(cinema.getPrice().equals(35000.0), "Harga tidak sesuai.");

        System.out.println("[PASS] Atribut StandardCinema.");
    }

    private static void testSingleTicket() {
        Cinema cinema = new StandardCinema();

        double subtotal = cinema.getPrice();
        double adminFee = cinema.calculateAdminFee(subtotal);
        double total = subtotal + adminFee;

        check(adminFee == 3500.0, "Admin 1 tiket salah.");
        check(total == 38500.0, "Total 1 tiket salah.");

        System.out.println("[PASS] Perhitungan 1 tiket.");
    }

    private static void testMultipleTickets() {
        Cinema cinema = new StandardCinema();

        double subtotal = cinema.getPrice() * 3;
        double adminFee = cinema.calculateAdminFee(subtotal);
        double total = subtotal + adminFee;

        check(adminFee == 10500.0, "Admin 3 tiket salah.");
        check(total == 115500.0, "Total 3 tiket salah.");

        System.out.println("[PASS] Perhitungan 3 tiket.");
    }

    private static void testInvalidSubtotal() {
        Cinema cinema = new StandardCinema();

        expectException(() -> cinema.calculateAdminFee(null));
        expectException(() -> cinema.calculateAdminFee(0.0));
        expectException(() -> cinema.calculateAdminFee(-1000.0));
        expectException(() -> cinema.calculateAdminFee(Double.NaN));
        expectException(() ->
            cinema.calculateAdminFee(Double.POSITIVE_INFINITY));
        expectException(() ->
            cinema.calculateAdminFee(Double.NEGATIVE_INFINITY));

        System.out.println("[PASS] Validasi subtotal.");
    }

    private static void testPolymorphism() {
        Cinema cinema = new StandardCinema();

        check(
            cinema.calculateAdminFee(70000.0).equals(7000.0),
            "Polymorphism gagal."
        );

        System.out.println("[PASS] Polymorphism Cinema.");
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
