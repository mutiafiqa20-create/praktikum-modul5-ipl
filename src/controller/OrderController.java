
package controller;

import model.Cinema;
import model.Movie;
import model.MovieCatalog;
import model.Order;
import view.OrderViewer;

import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class OrderController {

    private final OrderViewer viewer;
    private final MovieCatalog movieCatalog;
    private final List<Cinema> cinemas;

    public OrderController(OrderViewer viewer,
                           MovieCatalog movieCatalog,
                           List<Cinema> cinemas) {

        this.viewer = Objects.requireNonNull(viewer);
        this.movieCatalog = Objects.requireNonNull(movieCatalog);
        this.cinemas = List.copyOf(cinemas);

        if (this.cinemas.isEmpty()) {
            throw new IllegalArgumentException(
                "Kategori bioskop tidak tersedia."
            );
        }
    }

    public void start() {
        viewer.showWelcome();

        try {
            Movie movie = selectMovie();
            Cinema cinema = selectCinema();
            int quantity = selectQuantity();

            Order order = createOrder(movie, cinema, quantity);

            viewer.showReceipt(order);

        } catch (IllegalArgumentException exception) {
            viewer.showError(exception.getMessage());
        }
    }

    private Movie selectMovie() {
        List<Movie> movies = movieCatalog.getMovies();

        viewer.showMovies(movies);

        int choice = viewer.readMovieChoice();

        validateChoice(choice, movies.size(), "film");

        return movies.get(choice - 1);
    }

    private Cinema selectCinema() {
        viewer.showCinemaOptions(cinemas);

        int choice = viewer.readCinemaChoice();

        validateChoice(choice, cinemas.size(), "kategori");

        return cinemas.get(choice - 1);
    }

    private int selectQuantity() {
        int quantity = viewer.readQuantity();

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Jumlah tiket harus lebih besar dari nol."
            );
        }

        return quantity;
    }

    private void validateChoice(int choice, int size,
                                String option) {

        if (choice < 1 || choice > size) {
            throw new IllegalArgumentException(
                "Pilihan " + option + " tidak valid."
            );
        }
    }

    private Order createOrder(Movie movie, Cinema cinema,
                              int quantity) {

        String orderId = UUID.randomUUID().toString();

        return new Order(
            orderId,
            cinema,
            movie,
            quantity,
            new Date()
        );
    }
}
