package model;

public abstract class Cinema {

    private String id;
    private String name;
    private Double price;

    public Cinema(String id, String name, Double price) {
        validateId(id);
        validateName(name);
        validatePrice(price);

        this.id = id;
        this.name = name;
        this.price = price;
    }

    private void validateId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Cinema ID tidak boleh kosong.");
        }
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Cinema name tidak boleh kosong.");
        }
    }

    private void validatePrice(Double price) {
        if (price == null || !Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException(
                "Cinema price harus berupa angka positif dan finite."
            );
        }
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public abstract Double calculateAdminFee(Double subtotal);
}