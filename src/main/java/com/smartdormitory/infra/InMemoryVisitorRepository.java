package com.smartdormitory.infra;

import com.smartdormitory.domain.Visitor;
import com.smartdormitory.domain.VisitorRepository;

import java.util.ArrayList;
import java.util.List;

public class InMemoryVisitorRepository implements VisitorRepository {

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
}