package storage;

import data.HorrorMovie;

import java.nio.file.Path;

public class HorrorMovieStorage extends AbstractMovieStorage<HorrorMovie> {
    public HorrorMovieStorage(Path file) {
        super(file, HorrorMovie.class);
    }
}
