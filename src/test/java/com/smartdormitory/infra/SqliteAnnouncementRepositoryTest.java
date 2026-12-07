package com.smartdormitory.infra;

import com.smartdormitory.domain.Announcement;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SqliteAnnouncementRepositoryTest {

    private SqliteAnnouncementRepository createRepository(Path tempDir) {
        String url = "jdbc:sqlite:" +
                tempDir.resolve("announcements.db").toAbsolutePath();

        return new SqliteAnnouncementRepository(url);
    }

    @Test
    void saveAndFindAll(@TempDir Path tempDir) {
        SqliteAnnouncementRepository repository =
                createRepository(tempDir);

        Announcement announcement =
                new Announcement("Test title", "Test message");

        repository.save(announcement);

        List<Announcement> result = repository.findAll();

        assertEquals(1, result.size());
        assertEquals("Test title", result.get(0).getTitle());
        assertEquals("Test message", result.get(0).getMessage());
    }

    @Test
    void findAllReturnsEmptyList(@TempDir Path tempDir) {
        SqliteAnnouncementRepository repository =
                createRepository(tempDir);

        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void saveMultipleAnnouncements(@TempDir Path tempDir) {
        SqliteAnnouncementRepository repository =
                createRepository(tempDir);

        repository.save(new Announcement("First", "Message 1"));
        repository.save(new Announcement("Second", "Message 2"));

        List<Announcement> result = repository.findAll();

        assertEquals(2, result.size());
        assertEquals("First", result.get(0).getTitle());
        assertEquals("Second", result.get(1).getTitle());
    }

    @Test
    void deleteByIndexRemovesAnnouncement(@TempDir Path tempDir) {
        SqliteAnnouncementRepository repository =
                createRepository(tempDir);

        repository.save(new Announcement("First", "Message 1"));
        repository.save(new Announcement("Second", "Message 2"));

        repository.deleteByIndex(0);

        List<Announcement> result = repository.findAll();

        assertEquals(1, result.size());
        assertEquals("Second", result.get(0).getTitle());
    }

    @Test
    void deleteByIndexThrowsForInvalidIndex(@TempDir Path tempDir) {
        SqliteAnnouncementRepository repository =
                createRepository(tempDir);

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.deleteByIndex(0)
        );
    }

    @Test
    void deleteByIndexThrowsForNegativeIndex(@TempDir Path tempDir) {
        SqliteAnnouncementRepository repository =
                createRepository(tempDir);

        repository.save(new Announcement("Test", "Message"));

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.deleteByIndex(-1)
        );
    }
}