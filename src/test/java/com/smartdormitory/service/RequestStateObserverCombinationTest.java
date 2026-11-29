package com.smartdormitory.service;

import com.smartdormitory.domain.Request;
import com.smartdormitory.domain.RequestRepository;
import com.smartdormitory.domain.RequestStatus;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class RequestStateObserverCombinationTest {

    @Test
    void stateAndObserverWorkTogether() {
        RequestRepository repository = new RequestRepository() {
            private final Request request =
                    new Request(1, "Аружан", "101", "Жарық жоқ", "repair");

            @Override
            public Optional<Request> findById(int id) {
                return Optional.of(request);
            }

            @Override
            public void save(Request request) {
            }

            @Override
            public java.util.List<Request> findAll() {
                return java.util.List.of(request);
            }
        };

        RequestService service = new RequestService(repository);

        RequestObserver observer = request ->
                assertEquals(RequestStatus.ACCEPTED, request.getStatus());

        service.addObserver(observer);
        service.updateStatus(1, RequestStatus.ACCEPTED);

        assertEquals(RequestStatus.ACCEPTED,
                repository.findById(1).orElseThrow().getStatus());
    }
}