package com.smartdormitory.domain;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VisitorCollectionTest {

    private Visitor createVisitor() {
        return new Visitor(
                "Test Visitor",
                "Test Resident",
                "101"
        );
    }

    @Test
    void defaultConstructorShouldCreateEmptyCollection() {
        VisitorCollection collection = new VisitorCollection();

        assertEquals(0, collection.getSize());
    }

    @Test
    void addVisitorShouldIncreaseSize() {
        VisitorCollection collection = new VisitorCollection();

        collection.addVisitor(createVisitor());

        assertEquals(1, collection.getSize());
    }

    @Test
    void addMultipleVisitorsShouldIncreaseSize() {
        VisitorCollection collection = new VisitorCollection();

        collection.addVisitor(createVisitor());
        collection.addVisitor(createVisitor());

        assertEquals(2, collection.getSize());
    }

    @Test
    void iteratorShouldReturnAddedVisitors() {
        VisitorCollection collection = new VisitorCollection();
        Visitor visitor = createVisitor();

        collection.addVisitor(visitor);

        Iterator<Visitor> iterator = collection.iterator();

        assertTrue(iterator.hasNext());
        assertEquals(visitor, iterator.next());
        assertFalse(iterator.hasNext());
    }

    @Test
    void deleteVisitorShouldRemoveVisitor() {
        VisitorCollection collection = new VisitorCollection();

        collection.addVisitor(createVisitor());
        collection.addVisitor(createVisitor());

        collection.deleteVisitor(0);

        assertEquals(1, collection.getSize());
    }

    @Test
    void deleteVisitorShouldThrowExceptionForNegativeIndex() {
        VisitorCollection collection = new VisitorCollection();
        collection.addVisitor(createVisitor());

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> collection.deleteVisitor(-1)
        );

        assertEquals("Келуші табылмады!", exception.getMessage());
    }

    @Test
    void deleteVisitorShouldThrowExceptionForIndexGreaterThanSize() {
        VisitorCollection collection = new VisitorCollection();
        collection.addVisitor(createVisitor());

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> collection.deleteVisitor(5)
        );

        assertEquals("Келуші табылмады!", exception.getMessage());
    }

    @Test
    void injectedRepositoryShouldBeUsed() {
        List<Visitor> visitors = new ArrayList<>();

        VisitorRepository repository = new VisitorRepository() {
            @Override
            public void save(Visitor visitor) {
                visitors.add(visitor);
            }

            @Override
            public List<Visitor> findAll() {
                return new ArrayList<>(visitors);
            }

            @Override
            public void deleteByIndex(int index) {
                visitors.remove(index);
            }
        };

        VisitorCollection collection = new VisitorCollection(repository);
        collection.addVisitor(createVisitor());

        assertEquals(1, collection.getSize());

        collection.deleteVisitor(0);

        assertEquals(0, collection.getSize());
    }
}