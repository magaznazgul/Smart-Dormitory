package com.smartdormitory.infra;

import com.smartdormitory.domain.Visitor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SqliteVisitorRepositoryTest {

    private SqliteVisitorRepository createRepository(Path tempDir) {
        String url = "jdbc:sqlite:" +
                tempDir.resolve("visitors.db").toAbsolutePath();

        return new SqliteVisitorRepository(url);
    }

    @Test
    void saveAndFindAll(@TempDir Path tempDir) {
        SqliteVisitorRepository repository =
                createRepository(tempDir);

        Visitor visitor =
                new Visitor("Test Visitor", "Test Resident", "101");

        repository.save(visitor);

        List<Visitor> result = repository.findAll();

        assertEquals(1, result.size());
        assertEquals("Test Visitor", result.get(0).getVisitorName());
        assertEquals("Test Resident", result.get(0).getResidentName());
        assertEquals("101", result.get(0).getRoomNumber());
    }

    @Test
    void findAllReturnsEmptyList(@TempDir Path tempDir) {
        SqliteVisitorRepository repository =
                createRepository(tempDir);

        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void saveMultipleVisitors(@TempDir Path tempDir) {
        SqliteVisitorRepository repository =
                createRepository(tempDir);

        repository.save(new Visitor("First", "Resident 1", "101"));
        repository.save(new Visitor("Second", "Resident 2", "102"));

        List<Visitor> result = repository.findAll();

        assertEquals(2, result.size());
        assertEquals("First", result.get(0).getVisitorName());
        assertEquals("Second", result.get(1).getVisitorName());
    }

    @Test
    void deleteByIndexRemovesVisitor(@TempDir Path tempDir) {
        SqliteVisitorRepository repository =
                createRepository(tempDir);

        repository.save(new Visitor("First", "Resident 1", "101"));
        repository.save(new Visitor("Second", "Resident 2", "102"));

        repository.deleteByIndex(0);

        List<Visitor> result = repository.findAll();

        assertEquals(1, result.size());
        assertEquals("Second", result.get(0).getVisitorName());
    }

    @Test
    void deleteByIndexThrowsForInvalidIndex(@TempDir Path tempDir) {
        SqliteVisitorRepository repository =
                createRepository(tempDir);

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.deleteByIndex(0)
        );
    }

    @Test
    void deleteByIndexThrowsForNegativeIndex(@TempDir Path tempDir) {
        SqliteVisitorRepository repository =
                createRepository(tempDir);

        repository.save(new Visitor("Test", "Resident", "101"));

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.deleteByIndex(-1)
        );
    }
}