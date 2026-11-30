package storage;

import data.Movie;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

abstract class AbstractMovieStorageTest<T extends Movie> {

    @TempDir
    Path tempDir;

    protected abstract MovieStorage<T> createStorage(Path file);

    protected abstract T createMovie(int id, String title);

    @Test
    void saveAndFindById() throws IOException {
        MovieStorage<T> storage = createStorage(tempDir.resolve("movies.json"));
        storage.save(createMovie(1, "First"));

        T found = storage.findById(1);

        assertNotNull(found);
        assertEquals(1, found.getId());
        assertEquals("First", found.getTitle());
    }

    @Test
    void duplicateIdIsNotSavedTwice() throws IOException {
        MovieStorage<T> storage = createStorage(tempDir.resolve("movies.json"));
        storage.save(createMovie(1, "First"));
        storage.save(createMovie(1, "Second"));

        List<T> movies = storage.findAll();

        assertEquals(1, movies.size());
        assertEquals("First", movies.get(0).getTitle());
    }

    @Test
    void findAllWithoutSaveReturnsEmptyList() throws IOException {
        MovieStorage<T> storage = createStorage(tempDir.resolve("movies.json"));

        assertTrue(storage.findAll().isEmpty());
    }

    @Test
    void findByIdWithMissingIdReturnsNull() throws IOException {
        MovieStorage<T> storage = createStorage(tempDir.resolve("movies.json"));
        storage.save(createMovie(1, "First"));

        assertNull(storage.findById(99));
    }
}