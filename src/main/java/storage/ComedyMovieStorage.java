package storage;

import data.ComedyMovie;

import java.nio.file.Path;

public class ComedyMovieStorage extends AbstractMovieStorage<ComedyMovie> {
    public ComedyMovieStorage(Path file) {
        super(file, ComedyMovie.class);
    }
}
