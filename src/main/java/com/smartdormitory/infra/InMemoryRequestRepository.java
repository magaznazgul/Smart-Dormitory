package com.smartdormitory.infra;

import com.smartdormitory.domain.Request;
import com.smartdormitory.domain.RequestRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryRequestRepository implements RequestRepository {

    private final List<Request> requests = new ArrayList<>();
    private int nextId = 1;

    @Override
    public Request saveNew(Request request) {
        request.assignId(nextId++);
        requests.add(request);
        return request;
    }

    @Override
    public void save(Request request) {
        Optional<Request> existing = findById(request.getId());

        if (existing.isPresent()) {
            requests.removeIf(r -> r.getId() == request.getId());
        }

        requests.add(request);
    }

    @Override
    public List<Request> findAll() {
        return new ArrayList<>(requests);
    }

    @Override
    public Optional<Request> findById(int id) {
        return requests.stream()
                .filter(request -> request.getId() == id)
                .findFirst();
    }

    @Override
    public void deleteById(int id) {
        requests.removeIf(request -> request.getId() == id);
    }
}
