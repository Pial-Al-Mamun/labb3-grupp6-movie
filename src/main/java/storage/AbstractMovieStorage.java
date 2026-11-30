package storage;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import data.Movie;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractMovieStorage<T extends Movie> implements MovieStorage<T> {

    private final Path file;
    private final Class<T> type;
    private final ObjectMapper mapper = new ObjectMapper();

    protected AbstractMovieStorage(Path file, Class<T> type) {
        this.file = file;
        this.type = type;
    }

    @Override
    public List<T> findAll() throws IOException {
        if (!Files.exists(file)) {
            return new ArrayList<>();
        }
        CollectionType listType = mapper.getTypeFactory()
                .constructCollectionType(List.class, type);
        return mapper.readValue(file.toFile(), listType);
    }

    @Override
    public T findById(int id) throws IOException {
        for (T movie : findAll()) {
            if (movie.getId() == id) {
                return movie;
            }
        }
        return null;
    }

    @Override
    public void save(T movie) throws IOException {
        if (findById(movie.getId()) != null) {
            return;
        }
        List<T> movies = findAll();
        movies.add(movie);
        if (file.getParent() != null) {
            Files.createDirectories(file.getParent());
        }
        mapper.writerWithDefaultPrettyPrinter().writeValue(file.toFile(), movies);
    }
}
