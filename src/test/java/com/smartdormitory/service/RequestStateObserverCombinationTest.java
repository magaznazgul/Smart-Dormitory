package com.smartdormitory.service;

import com.smartdormitory.domain.Request;
import com.smartdormitory.domain.RequestRepository;
import com.smartdormitory.domain.RequestStatus;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.List;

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
            public List<Request> findAll() {
                return List.of(request);
            }

            @Override
            public void deleteById(int id) {
                // Тестілік репозиторийде жою қолданылмайды.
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