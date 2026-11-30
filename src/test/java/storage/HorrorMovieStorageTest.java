package storage;

import data.HorrorMovie;

import java.nio.file.Path;

class HorrorMovieStorageTest extends AbstractMovieStorageTest<HorrorMovie> {

    @Override
    protected MovieStorage<HorrorMovie> createStorage(Path file) {
        return new HorrorMovieStorage(file);
    }

    @Override
    protected HorrorMovie createMovie(int id, String title) {
        return new HorrorMovie(id, title);
    }
}
