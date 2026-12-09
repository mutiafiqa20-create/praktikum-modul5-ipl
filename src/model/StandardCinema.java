package model;

public class StandardCinema extends Cinema {

    private static final Double BASE_PRICE = 35000.0;
    private static final Double ADMIN_RATE = 0.10;

    public StandardCinema() {
        super("STD", "Standard", BASE_PRICE);
    }

    @Override
    public Double calculateAdminFee(Double subtotal) {
        if (subtotal == null || !Double.isFinite(subtotal)
                || subtotal <= 0) {
            throw new IllegalArgumentException(
                "Subtotal harus berupa angka positif dan finite."
            );
        }

        return subtotal * ADMIN_RATE;
    }
}
