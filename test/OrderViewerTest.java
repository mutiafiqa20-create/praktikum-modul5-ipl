
import model.Movie;
import model.MovieCatalog;
import model.Order;
import model.StandardCinema;
import view.OrderViewer;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class OrderViewerTest {

    public static void main(String[] args) {
        testMovieDisplay();
        testCinemaDisplay();
        testInput();
        testReceiptDetails();
        testPaymentDetails();
        testErrorDisplay();

        System.out.println(
            "\nSemua pengujian OrderViewer berhasil."
        );
    }

    private static OrderViewer createViewer(
            String input, ByteArrayOutputStream output) {

        return new OrderViewer(
            new Scanner(input),
            new PrintStream(output)
        );
    }

    private static Order createOrder() {
        return new Order(
            "ORD001",
            new StandardCinema(),
            new Movie("M001", "Interstellar"),
            3,
            new Date(1000000L)
        );
    }

    private static void testMovieDisplay() {
        ByteArrayOutputStream output =
            new ByteArrayOutputStream();

        OrderViewer viewer = createViewer("", output);

        viewer.showMovies(new MovieCatalog().getMovies());

        String result = output.toString();

        check(result.contains("1. Interstellar"), "Film pertama salah.");
        check(result.contains("2. Inception"), "Film kedua salah.");

        System.out.println("[PASS] Tampilan katalog film.");
    }

    private static void testCinemaDisplay() {
        ByteArrayOutputStream output =
            new ByteArrayOutputStream();

        OrderViewer viewer = createViewer("", output);

        viewer.showCinemaOptions(List.of(new StandardCinema()));

        String result = output.toString();

        check(result.contains("Standard"), "Kategori tidak tampil.");
        check(result.contains("35.000"), "Harga tidak sesuai.");

        System.out.println("[PASS] Tampilan kategori bioskop.");
    }

    private static void testInput() {
        ByteArrayOutputStream output =
            new ByteArrayOutputStream();

        OrderViewer viewer = createViewer("2\n1\n3\n", output);

        check(viewer.readMovieChoice() == 2, "Input film salah.");
        check(viewer.readCinemaChoice() == 1, "Input kategori salah.");
        check(viewer.readQuantity() == 3, "Input jumlah salah.");

        System.out.println("[PASS] Pembacaan input pengguna.");
    }

    private static void testReceiptDetails() {
        ByteArrayOutputStream output =
            new ByteArrayOutputStream();

        createViewer("", output).showReceipt(createOrder());

        String result = output.toString();

        check(result.contains("STRUK PEMESANAN"), "Struk tidak tampil.");
        check(result.contains("ORD001"), "ID tidak tampil.");
        check(result.contains("Waktu"), "Waktu tidak tampil.");
        check(result.contains("Interstellar"), "Film tidak tampil.");
        check(result.contains("Standard"), "Kategori tidak tampil.");
        check(result.contains("Harga Tiket"), "Harga tidak tampil.");
        check(result.contains("Jumlah Tiket  : 3"), "Jumlah salah.");

        System.out.println("[PASS] Kelengkapan informasi struk.");
    }

    private static void testPaymentDetails() {
        ByteArrayOutputStream output =
            new ByteArrayOutputStream();

        createViewer("", output).showReceipt(createOrder());

        String result = output.toString();

        check(result.contains("Rp"), "Format rupiah tidak tampil.");
        check(result.contains("35.000"), "Harga dasar salah.");
        check(result.contains("105.000"), "Subtotal salah.");
        check(result.contains("10%"), "Tarif admin salah.");
        check(result.contains("10.500"), "Biaya admin salah.");
        check(result.contains("115.500"), "Total pembayaran salah.");
        check(!result.contains("115.500,00"), "Format pecahan salah.");

        System.out.println("[PASS] Format dan nominal pembayaran.");
    }

    private static void testErrorDisplay() {
        ByteArrayOutputStream output =
            new ByteArrayOutputStream();

        createViewer("", output).showError("Input tidak valid.");

        check(
            output.toString().contains("Error: Input tidak valid."),
            "Pesan error tidak tampil."
        );

        System.out.println("[PASS] Tampilan pesan error.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
