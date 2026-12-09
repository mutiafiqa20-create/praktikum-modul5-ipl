
import controller.OrderController;
import model.MovieCatalog;
import model.StandardCinema;
import view.OrderViewer;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;

public class OrderControllerTest {

    public static void main(String[] args) {
        testSingleTicket();
        testMultipleTickets();
        testInvalidMovie();
        testInvalidCinema();
        testInvalidQuantity();
        testInvalidInput();

        System.out.println(
            "\nSemua pengujian OrderController berhasil."
        );
    }

    private static String runBooking(String input) {
        ByteArrayOutputStream output =
            new ByteArrayOutputStream();

        OrderViewer viewer = new OrderViewer(
            new Scanner(input),
            new PrintStream(output)
        );

        OrderController controller = new OrderController(
            viewer,
            new MovieCatalog(),
            List.of(new StandardCinema())
        );

        controller.start();

        return output.toString();
    }

    private static void testSingleTicket() {
        String result = runBooking("1\n1\n1\n");

        check(result.contains("STRUK PEMESANAN"), "Struk tidak tampil.");
        check(result.contains("Film          : Interstellar"),
            "Film salah.");
        check(result.contains("38.500"), "Total pembayaran salah.");

        System.out.println("[PASS] Pemesanan 1 tiket.");
    }

    private static void testMultipleTickets() {
        String result = runBooking("2\n1\n3\n");

        check(result.contains("STRUK PEMESANAN"), "Struk tidak tampil.");
        check(result.contains("Film          : Inception"),
            "Film salah.");
        check(result.contains("115.500"), "Total pembayaran salah.");

        System.out.println("[PASS] Pemesanan 3 tiket.");
    }

    private static void testInvalidMovie() {
        String result = runBooking("3\n");

        checkRejected(result, "Pilihan film tidak valid.");

        System.out.println("[PASS] Validasi pilihan film.");
    }

    private static void testInvalidCinema() {
        String result = runBooking("1\n2\n");

        checkRejected(result, "Pilihan kategori tidak valid.");

        System.out.println("[PASS] Validasi pilihan kategori.");
    }

    private static void testInvalidQuantity() {
        checkRejected(
            runBooking("1\n1\n0\n"),
            "Jumlah tiket harus lebih besar dari nol."
        );

        checkRejected(
            runBooking("1\n1\n-1\n"),
            "Jumlah tiket harus lebih besar dari nol."
        );

        System.out.println("[PASS] Validasi jumlah tiket.");
    }

    private static void testInvalidInput() {
        String result = runBooking("1\n1\nabc\n");

        checkRejected(
            result, "Input harus berupa bilangan bulat."
        );

        System.out.println("[PASS] Validasi input bukan angka.");
    }

    private static void checkRejected(String result, String message) {
        check(result.contains("Error: " + message),
            "Pesan error tidak sesuai.");

        check(!result.contains("STRUK PEMESANAN"),
            "Pesanan tidak valid menghasilkan struk.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
