import model.Cinema;
import model.StandardCinema;
import model.Movie;
import model.Order;

import java.util.Date;

public class OrderTest {

    public static void main(String[] args) {
        testValidOrder();
        testSingleTicket();
        testMultipleTickets();
        testInvalidOrderId();
        testInvalidCinema();
        testInvalidMovie();
        testInvalidQuantity();
        testInvalidDate();
        testConstructorDateProtection();
        testGetterDateProtection();
        testInvalidPrice();
        testInvalidCalculation();
        testPolymorphism();

        System.out.println(
            "\nSemua pengujian Order berhasil."
        );
    }

    private static Order createOrder(int quantity) {
        return new Order(
            "ORD001",
            new StandardCinema(),
            new Movie("M001", "Interstellar"),
            quantity,
            new Date()
        );
    }

    private static void testValidOrder() {
        Date date = new Date();
        Cinema cinema = new StandardCinema();
        Movie movie = new Movie("M001", "Interstellar");

        Order order = new Order(
            "ORD001", cinema, movie, 2, date
        );

        check(order.getOrderId().equals("ORD001"), "ID salah.");
        check(order.getCinema() == cinema, "Cinema salah.");
        check(order.getMovie() == movie, "Movie salah.");
        check(order.getQuantity() == 2, "Jumlah salah.");
        check(order.getCreatedAt().equals(date), "Waktu salah.");

        System.out.println("[PASS] Order dan atribut valid.");
    }

    private static void testSingleTicket() {
        Order order = createOrder(1);

        check(order.getSubtotal() == 35000.0, "Subtotal salah.");
        check(order.getAdminFee() == 3500.0, "Admin salah.");
        check(order.getTotalPay() == 38500.0, "Total salah.");

        System.out.println("[PASS] Perhitungan 1 tiket.");
    }

    private static void testMultipleTickets() {
        Order order = createOrder(3);

        check(order.getSubtotal() == 105000.0, "Subtotal salah.");
        check(order.getAdminFee() == 10500.0, "Admin salah.");
        check(order.getTotalPay() == 115500.0, "Total salah.");

        System.out.println("[PASS] Perhitungan 3 tiket.");
    }

    private static void testInvalidOrderId() {
        Cinema cinema = new StandardCinema();
        Movie movie = new Movie("M001", "Interstellar");

        expectException(() ->
            new Order(null, cinema, movie, 1, new Date()));
        expectException(() ->
            new Order("", cinema, movie, 1, new Date()));
        expectException(() ->
            new Order("   ", cinema, movie, 1, new Date()));

        System.out.println("[PASS] Validasi ID pesanan.");
    }

    private static void testInvalidCinema() {
        Movie movie = new Movie("M001", "Interstellar");

        expectException(() ->
            new Order("ORD001", null, movie, 1, new Date()));

        System.out.println("[PASS] Validasi referensi Cinema.");
    }

    private static void testInvalidMovie() {
        Cinema cinema = new StandardCinema();

        expectException(() ->
            new Order("ORD001", cinema, null, 1, new Date()));

        System.out.println("[PASS] Validasi referensi Movie.");
    }

    private static void testInvalidQuantity() {
        expectException(() -> createOrder(0));
        expectException(() -> createOrder(-1));

        System.out.println("[PASS] Validasi jumlah tiket.");
    }

    private static void testInvalidDate() {
        Cinema cinema = new StandardCinema();
        Movie movie = new Movie("M001", "Interstellar");

        expectException(() ->
            new Order("ORD001", cinema, movie, 1, null));

        System.out.println("[PASS] Validasi waktu pemesanan.");
    }

    private static void testConstructorDateProtection() {
        Date originalDate = new Date(1000000L);

        Order order = new Order(
            "ORD001", new StandardCinema(),
            new Movie("M001", "Interstellar"),
            1, originalDate
        );

        originalDate.setTime(2000000L);

        check(order.getCreatedAt().getTime() == 1000000L,
            "Date internal berubah dari constructor.");

        System.out.println("[PASS] Defensive copy constructor.");
    }

    private static void testGetterDateProtection() {
        Order order = createOrder(1);
        long originalTime = order.getCreatedAt().getTime();

        Date returnedDate = order.getCreatedAt();
        returnedDate.setTime(0);

        check(order.getCreatedAt().getTime() == originalTime,
            "Date internal berubah melalui getter.");

        System.out.println("[PASS] Defensive copy getter.");
    }

    private static void testInvalidPrice() {
        Double[] invalidPrices = {
            null, 0.0, -1000.0, Double.NaN,
            Double.POSITIVE_INFINITY,
            Double.NEGATIVE_INFINITY
        };

        for (Double price : invalidPrices) {
            expectException(() ->
                createOrderWithCinema(invalidPriceCinema(price), 1));
        }

        System.out.println("[PASS] Validasi harga Cinema.");
    }

    private static Cinema invalidPriceCinema(Double price) {
        return new Cinema("TEST", "Test Cinema", 35000.0) {
            @Override
            public Double getPrice() {
                return price;
            }

            @Override
            public Double calculateAdminFee(Double subtotal) {
                return subtotal * 0.10;
            }
        };
    }

    private static Cinema createTestCinema(
            Double price, Double adminFee) {

        return new Cinema("TEST", "Test Cinema", price) {
            @Override
            public Double calculateAdminFee(Double subtotal) {
                return adminFee;
            }
        };
    }

    private static Order createOrderWithCinema(
            Cinema cinema, int quantity) {

        return new Order(
            "ORD001", cinema,
            new Movie("M001", "Interstellar"),
            quantity, new Date()
        );
    }

    private static void testInvalidCalculation() {
        Double[] invalidFees = {
            null, -1000.0, Double.NaN,
            Double.POSITIVE_INFINITY,
            Double.NEGATIVE_INFINITY
        };

        for (Double fee : invalidFees) {
            expectException(() ->
                createOrderWithCinema(
                    createTestCinema(35000.0, fee), 1));
        }

        testCalculationOverflow();

        System.out.println("[PASS] Validasi hasil perhitungan.");
    }

    private static void testCalculationOverflow() {
        expectException(() ->
            createOrderWithCinema(
                createTestCinema(Double.MAX_VALUE, 0.0), 2));

        expectException(() ->
            createOrderWithCinema(
                createTestCinema(
                    Double.MAX_VALUE, Double.MAX_VALUE), 1));
    }

    private static void testPolymorphism() {
        Cinema cinema = new Cinema(
                "TEST", "Test Cinema", 40000.0) {

            @Override
            public Double calculateAdminFee(Double subtotal) {
                return subtotal * 0.15;
            }
        };

        Order order = createOrderWithCinema(cinema, 2);

        check(order.getSubtotal() == 80000.0, "Subtotal salah.");
        check(order.getAdminFee() == 12000.0, "Admin salah.");
        check(order.getTotalPay() == 92000.0, "Total salah.");

        System.out.println("[PASS] Polymorphism Cinema.");
    }

    private static void expectException(Runnable action) {
        try {
            action.run();

            throw new AssertionError(
                "Seharusnya IllegalArgumentException."
            );
        } catch (IllegalArgumentException expected) {
            // Exception sesuai dengan kontrak pengujian.
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
