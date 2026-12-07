package com.smartdormitory.infra;

import com.smartdormitory.domain.Visitor;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryVisitorRepositoryTest {

    @Test
    void saveAndFindAll() {
        InMemoryVisitorRepository repository =
                new InMemoryVisitorRepository();

        Visitor visitor = new Visitor("Test Visitor", "Test Resident", "101");

        repository.save(visitor);

        List<Visitor> result = repository.findAll();

        assertEquals(1, result.size());
        assertEquals(visitor, result.get(0));
    }

    @Test
    void findAllReturnsCopy() {
        InMemoryVisitorRepository repository =
                new InMemoryVisitorRepository();

        repository.save(new Visitor("Test Visitor", "Test Resident", "101"));

        List<Visitor> result = repository.findAll();
        result.clear();

        assertEquals(1, repository.findAll().size());
    }

    @Test
    void deleteByIndexRemovesVisitor() {
        InMemoryVisitorRepository repository =
                new InMemoryVisitorRepository();

        repository.save(new Visitor("First", "Resident 1", "101"));
        repository.save(new Visitor("Second", "Resident 2", "102"));

        repository.deleteByIndex(0);

        assertEquals(1, repository.findAll().size());
        assertEquals("Second", repository.findAll().get(0).getVisitorName());
    }

    @Test
    void deleteByIndexThrowsForEmptyRepository() {
        InMemoryVisitorRepository repository =
                new InMemoryVisitorRepository();

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.deleteByIndex(0)
        );
    }

    @Test
    void deleteByIndexThrowsForNegativeIndex() {
        InMemoryVisitorRepository repository =
                new InMemoryVisitorRepository();

        repository.save(new Visitor("Test", "Resident", "101"));

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.deleteByIndex(-1)
        );
    }

    @Test
    void deleteByIndexThrowsForIndexGreaterThanSize() {
        InMemoryVisitorRepository repository =
                new InMemoryVisitorRepository();

        repository.save(new Visitor("Test", "Resident", "101"));

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.deleteByIndex(1)
        );
    }
}