package model;

import java.util.Date;

public final class Order {

    private final String orderId;
    private final Cinema cinema;
    private final Movie movie;
    private final int quantity;
    private final Double subtotal;
    private final Double adminFee;
    private final Double totalPay;
    private final Date createdAt;

    public Order(String orderId, Cinema cinema, Movie movie,
                 int quantity, Date createdAt) {

        validateOrderId(orderId);
        validateReferences(cinema, movie, createdAt);
        validateQuantity(quantity);

        this.orderId = orderId;
        this.cinema = cinema;
        this.movie = movie;
        this.quantity = quantity;
        this.createdAt = new Date(createdAt.getTime());

        this.subtotal = calculateSubtotal();
        this.adminFee = calculateAdminFee();
        this.totalPay = calculateTotalPay();
    }

    private void validateOrderId(String orderId) {
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException(
                "ID pesanan tidak boleh kosong."
            );
        }
    }

    private void validateReferences(Cinema cinema, Movie movie,
                                    Date createdAt) {
        if (cinema == null) {
            throw new IllegalArgumentException(
                "Cinema tidak boleh null."
            );
        }

        if (movie == null) {
            throw new IllegalArgumentException(
                "Movie tidak boleh null."
            );
        }

        if (createdAt == null) {
            throw new IllegalArgumentException(
                "Waktu pemesanan tidak boleh null."
            );
        }
    }

    private void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Jumlah tiket harus lebih besar dari nol."
            );
        }
    }

    private void validatePositiveAmount(Double amount,
                                        String message) {
        if (amount == null || !Double.isFinite(amount)
                || amount <= 0) {
            throw new IllegalArgumentException(message);
        }
    }

    private Double calculateSubtotal() {
        Double price = cinema.getPrice();

        validatePositiveAmount(price, "Harga tiket tidak valid.");

        Double result = price * quantity;

        validatePositiveAmount(result, "Subtotal tidak valid.");

        return result;
    }

    private Double calculateAdminFee() {
        Double result = cinema.calculateAdminFee(subtotal);

        if (result == null || !Double.isFinite(result)
                || result < 0) {
            throw new IllegalArgumentException(
                "Biaya admin tidak valid."
            );
        }

        return result;
    }

    private Double calculateTotalPay() {
        Double result = subtotal + adminFee;

        validatePositiveAmount(
            result, "Total pembayaran tidak valid."
        );

        return result;
    }

    public String getOrderId() {
        return orderId;
    }

    public Cinema getCinema() {
        return cinema;
    }

    public Movie getMovie() {
        return movie;
    }

    public int getQuantity() {
        return quantity;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public Double getAdminFee() {
        return adminFee;
    }

    public Double getTotalPay() {
        return totalPay;
    }

    public Date getCreatedAt() {
        return new Date(createdAt.getTime());
    }
}
