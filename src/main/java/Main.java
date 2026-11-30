import data.*;
import storage.ComedyMovieStorage;
import storage.DramaMovieStorage;
import storage.HorrorMovieStorage;
import storage.ActionMovieStorage;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {
        var horrorStorage = new HorrorMovieStorage(Path.of("data", "horror-movies.json"));
        var dramaStorage = new DramaMovieStorage(Path.of("data", "drama-movies.json"));
        var comedyStorage = new ComedyMovieStorage(Path.of("data", "comedy-movies.json"));
        var actionStorage = new ActionMovieStorage(Path.of("data", "action-movies.json"));

        horrorStorage.save(new HorrorMovie(1, "The Shining"));
        horrorStorage.save(new HorrorMovie(2, "Hereditary"));
        horrorStorage.save(new HorrorMovie(3, "Alien"));
        horrorStorage.save(new HorrorMovie(4, "The Exorcist"));
        horrorStorage.save(new HorrorMovie(5, "Midsommar"));

        dramaStorage.save(new DramaMovie(1, "The Shawshank Redemption"));
        dramaStorage.save(new DramaMovie(2, "Forrest Gump"));
        dramaStorage.save(new DramaMovie(3, "Fight Club"));
        dramaStorage.save(new DramaMovie(4, "Parasite"));
        dramaStorage.save(new DramaMovie(5, "Whiplash"));

        comedyStorage.save(new ComedyMovie(1, "Superbad"));
        comedyStorage.save(new ComedyMovie(2, "The Hangover"));
        comedyStorage.save(new ComedyMovie(3, "Monty Python and the Holy Grail"));
        comedyStorage.save(new ComedyMovie(4, "Airplane!"));
        comedyStorage.save(new ComedyMovie(5, "Step Brothers"));

        actionStorage.save(new ActionMovie(1, "Die Hard"));
        actionStorage.save(new ActionMovie(2, "Mad Max: Fury Road"));
        actionStorage.save(new ActionMovie(3, "John Wick"));
        actionStorage.save(new ActionMovie(4, "The Dark Knight"));
        actionStorage.save(new ActionMovie(5, "Gladiator"));


        var scanner = new Scanner(System.in);
        var running = true;

        while (running) {
            System.out.println();
            System.out.println("1. Visa filmer i en viss kategori");
            System.out.println("2. Visa alla filmer");
            System.out.println("0. Avsluta");
            System.out.print("Val: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.println();
                    System.out.println("1. Skräck");
                    System.out.println("2. Drama");
                    System.out.println("3. Komedi");
                    System.out.println("4. Action");
                    System.out.print("Kategori: ");
                    String category = scanner.nextLine().trim();

                    List<? extends Movie> movies = switch (category) {
                        case "1" -> horrorStorage.findAll();
                        case "2" -> dramaStorage.findAll();
                        case "3" -> comedyStorage.findAll();
                        case "4" -> actionStorage.findAll();
                        default -> null;
                    };

                    if (movies == null) {
                        System.out.println("Ogiltigt kategorival, försök igen.");
                    } else {
                        printMovies(movies);
                    }
                }
                case "2" -> {
                    var all = new ArrayList<Movie>();
                    all.addAll(horrorStorage.findAll());
                    all.addAll(dramaStorage.findAll());
                    all.addAll(comedyStorage.findAll());
                    all.addAll(actionStorage.findAll());
                    printMovies(all);
                }
                case "0" -> {
                    System.out.println("Hej då!");
                    running = false;
                }
                default -> System.out.println("Ogiltigt val, försök igen.");
            }
        }
    }

    private static void printMovies(List<? extends Movie> movies) {
        System.out.println();
        for (Movie movie : movies) {
            System.out.println(movie.getId() + " | " + movie.getTitle() + " | " + movie.category());
        }
    }
}
