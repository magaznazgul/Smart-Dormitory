package com.smartdormitory.domain;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class VisitorCollection implements Iterable<Visitor> {

    private final VisitorRepository repository;

    public VisitorCollection() {
        this.repository = new VisitorRepository() {

            private final List<Visitor> visitors = new ArrayList<>();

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
                if (index < 0 || index >= visitors.size()) {
                    throw new IllegalArgumentException("Келуші табылмады!");
                }

                visitors.remove(index);
            }
        };
    }

    public VisitorCollection(VisitorRepository repository) {
        this.repository = repository;
    }

    public void addVisitor(Visitor visitor) {
        repository.save(visitor);
    }

    public void deleteVisitor(int index) {
        repository.deleteByIndex(index);
    }

    public int getSize() {
        return repository.findAll().size();
    }

    @Override
    public Iterator<Visitor> iterator() {
        return repository.findAll().iterator();
    }
}