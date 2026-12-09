import controller.OrderController;
import model.Cinema;
import model.MovieCatalog;
import model.StandardCinema;
import view.OrderViewer;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            MovieCatalog movieCatalog = new MovieCatalog();

            List<Cinema> cinemas = List.of(
                new StandardCinema()
            );

            OrderViewer viewer = new OrderViewer(
                scanner, System.out
            );

            OrderController controller = new OrderController(
                viewer, movieCatalog, cinemas
            );

            controller.start();
        }
    }
}
