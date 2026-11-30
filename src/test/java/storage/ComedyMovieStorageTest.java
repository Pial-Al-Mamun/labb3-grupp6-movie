package storage;

import data.ComedyMovie;

import java.nio.file.Path;

public class ComedyMovieStorageTest extends AbstractMovieStorageTest<ComedyMovie> {
    @Override
    protected MovieStorage<ComedyMovie> createStorage(Path file) {
        return new ComedyMovieStorage(file);
    }

    @Override
    protected ComedyMovie createMovie(int id, String title) {
        return new ComedyMovie(id, title);
    }
}
