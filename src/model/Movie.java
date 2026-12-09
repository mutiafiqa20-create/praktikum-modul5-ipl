
package model;

public final class Movie {

    private final String id;
    private final String title;

    public Movie(String id, String title) {
        validateId(id);
        validateTitle(title);

        this.id = id;
        this.title = title;
    }

    private void validateId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException(
                "ID film tidak boleh kosong."
            );
        }
    }

    private void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException(
                "Judul film tidak boleh kosong."
            );
        }
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}
