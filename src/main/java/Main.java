import data.ComedyMovie;
import data.DramaMovie;
import data.HorrorMovie;
import data.ActionMovie;
import storage.ComedyMovieStorage;
import storage.DramaMovieStorage;
import storage.HorrorMovieStorage;
import storage.ActionMovieStorage;

import java.io.IOException;
import java.nio.file.Path;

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
    }

}
