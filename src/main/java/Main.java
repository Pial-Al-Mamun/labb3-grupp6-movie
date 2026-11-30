import data.DramaMovie;
import data.HorrorMovie;
import storage.DramaMovieStorage;
import storage.HorrorMovieStorage;

import java.io.IOException;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws IOException {
        var horrorStorage = new HorrorMovieStorage(Path.of("data", "horror-movies.json"));
        var dramaStorage = new DramaMovieStorage(Path.of("data", "drama-movies.json"));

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
    }

}
