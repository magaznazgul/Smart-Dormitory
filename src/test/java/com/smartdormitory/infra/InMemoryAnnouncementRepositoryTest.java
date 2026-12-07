package com.smartdormitory.infra;

import com.smartdormitory.domain.Announcement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryAnnouncementRepositoryTest {

    private InMemoryAnnouncementRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryAnnouncementRepository();
    }

    @Test
    void saveAndFindAll() {
        Announcement announcement = new Announcement("Test title", "Test message");

        repository.save(announcement);

        List<Announcement> result = repository.findAll();

        assertEquals(1, result.size());
        assertEquals(announcement, result.get(0));
    }

    @Test
    void findAllReturnsCopy() {
        Announcement announcement = new Announcement("Title", "Message");
        repository.save(announcement);

        List<Announcement> result = repository.findAll();
        result.clear();

        assertEquals(1, repository.findAll().size());
    }

    @Test
    void deleteByIndexRemovesAnnouncement() {
        repository.save(new Announcement("First", "Message 1"));
        repository.save(new Announcement("Second", "Message 2"));

        repository.deleteByIndex(0);

        assertEquals(1, repository.findAll().size());
        assertEquals("Second", repository.findAll().get(0).getTitle());
    }

    @Test
    void deleteByIndexThrowsForInvalidIndex() {
        assertThrows(
                IllegalArgumentException.class,
                () -> repository.deleteByIndex(0)
        );
    }

    @Test
    void deleteByIndexThrowsForNegativeIndex() {
        repository.save(new Announcement("Title", "Message"));

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.deleteByIndex(-1)
        );
    }

    @Test
    void deleteByIndexThrowsForIndexGreaterThanSize() {
        repository.save(new Announcement("Title", "Message"));

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.deleteByIndex(1)
        );
    }
}