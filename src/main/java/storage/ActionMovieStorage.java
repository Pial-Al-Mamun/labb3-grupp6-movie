package storage;

import data.ActionMovie;

import java.nio.file.Path;

public class ActionMovieStorage extends AbstractMovieStorage<ActionMovie> {
    public ActionMovieStorage(Path file) {
        super(file, ActionMovie.class);
    }
}
