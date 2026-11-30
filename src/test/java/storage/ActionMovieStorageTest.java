package storage;

import data.ActionMovie;

import java.nio.file.Path;

public class ActionMovieStorageTest extends AbstractMovieStorageTest<ActionMovie> {
    @Override
    protected MovieStorage<ActionMovie> createStorage(Path file) {
        return new ActionMovieStorage(file);
    }

    @Override
    protected ActionMovie createMovie(int id, String title) {
        return new ActionMovie(id, title);
    }
}
