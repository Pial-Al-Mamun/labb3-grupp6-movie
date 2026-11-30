import data.HorrorMovie;
import storage.HorrorMovieStorage;

import java.io.IOException;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws IOException {
        var horrorStorage = new HorrorMovieStorage(Path.of("data", "horror-movies.json"));

        horrorStorage.save(new HorrorMovie(1, "The Shining"));
        horrorStorage.save(new HorrorMovie(2, "Hereditary"));
        horrorStorage.save(new HorrorMovie(3, "Alien"));
        horrorStorage.save(new HorrorMovie(4, "The Exorcist"));
        horrorStorage.save(new HorrorMovie(5, "Midsommar"));
    }

}
