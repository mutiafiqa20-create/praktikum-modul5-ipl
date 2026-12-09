
package view;

import java.io.PrintStream;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;
import model.Cinema;
import model.Movie;
import model.Order;

public class OrderViewer {

    private final Scanner scanner;
    private final PrintStream output;
    private final NumberFormat currencyFormat;

    public OrderViewer(Scanner scanner, PrintStream output) {
        this.scanner = Objects.requireNonNull(scanner);
        this.output = Objects.requireNonNull(output);

        currencyFormat = NumberFormat.getCurrencyInstance(
            Locale.forLanguageTag("id-ID")
        );

        currencyFormat.setMaximumFractionDigits(0);
        currencyFormat.setMinimumFractionDigits(0);
    }

    public void showWelcome() {
        output.println("==============================");
        output.println("    CINEMA BOOKING SYSTEM");
        output.println("==============================");
    }

    public void showMovies(List<Movie> movies) {
        output.println("\nDAFTAR FILM");

        for (int i = 0; i < movies.size(); i++) {
            output.println(
                (i + 1) + ". " + movies.get(i).getTitle()
            );
        }
    }

    public void showCinemaOptions(List<Cinema> cinemas) {
        output.println("\nKATEGORI BIOSKOP");

        for (int i = 0; i < cinemas.size(); i++) {
            Cinema cinema = cinemas.get(i);

            output.println((i + 1) + ". " + cinema.getName()
                + " - " + formatRupiah(cinema.getPrice()));
        }
    }

    public int readMovieChoice() {
        return readInteger("Pilih film: ");
    }

    public int readCinemaChoice() {
        return readInteger("Pilih kategori: ");
    }

    public int readQuantity() {
        return readInteger("Masukkan jumlah tiket: ");
    }

    private int readInteger(String prompt) {
        output.print(prompt);

        if (!scanner.hasNextLine()) {
            throw new IllegalArgumentException(
                "Input tidak tersedia."
            );
        }

        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(
                "Input harus berupa bilangan bulat."
            );
        }
    }

    public void showReceipt(Order order) {
        output.println("\n==============================");
        output.println("       STRUK PEMESANAN");
        output.println("==============================");

        showOrderDetails(order);
        showPaymentDetails(order);

        output.println("==============================");
        output.println("Ringkasan tagihan, bukan bukti pembayaran.");
    }

    private void showOrderDetails(Order order) {
        SimpleDateFormat dateFormat =
            new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        output.println("ID Pesanan    : " + order.getOrderId());
        output.println("Waktu         : "
            + dateFormat.format(order.getCreatedAt()));
        output.println("Film          : " + order.getMovie().getTitle());
        output.println("Kategori      : " + order.getCinema().getName());
        output.println("Harga Tiket   : "
            + formatRupiah(order.getCinema().getPrice()));
        output.println("Jumlah Tiket  : " + order.getQuantity());
    }

    private void showPaymentDetails(Order order) {
        NumberFormat percentFormat = NumberFormat.getPercentInstance(
            Locale.forLanguageTag("id-ID")
        );
        percentFormat.setMaximumFractionDigits(2);

        String adminRate = percentFormat.format(
            order.getAdminFee() / order.getSubtotal()
        );

        output.println("Subtotal      : "
            + formatRupiah(order.getSubtotal()));
        output.println("Tarif Admin   : " + adminRate);
        output.println("Biaya Admin   : "
            + formatRupiah(order.getAdminFee()));
        output.println("------------------------------");
        output.println("Total Bayar   : "
            + formatRupiah(order.getTotalPay()));
    }

    public void showError(String message) {
        output.println("\nError: " + message);
    }

    private String formatRupiah(Double amount) {
        return currencyFormat.format(amount);
    }
}
