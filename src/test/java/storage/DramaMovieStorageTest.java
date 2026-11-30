package storage;

import data.DramaMovie;

import java.nio.file.Path;

public class DramaMovieStorageTest extends AbstractMovieStorageTest<DramaMovie> {
    @Override
    protected MovieStorage<DramaMovie> createStorage(Path file) {
        return new DramaMovieStorage(file);
    }

    @Override
    protected DramaMovie createMovie(int id, String title) {
        return new DramaMovie(id, title);
    }
}
