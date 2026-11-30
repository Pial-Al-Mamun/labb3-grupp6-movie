package storage;

import data.DramaMovie;

import java.nio.file.Path;

public class DramaMovieStorage extends AbstractMovieStorage<DramaMovie> {

    public DramaMovieStorage(Path file) {
        super(file, DramaMovie.class);
    }
}
