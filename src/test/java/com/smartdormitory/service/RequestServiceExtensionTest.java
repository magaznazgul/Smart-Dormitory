package com.smartdormitory.service;

import com.smartdormitory.domain.Request;
import com.smartdormitory.domain.RequestRepository;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class RequestServiceExtensionTest {

    @Test
    void newFactoryCanBeRegisteredWithoutChangingService() {
        List<Request> requests = new ArrayList<>();

        RequestRepository repository = new RequestRepository() {
            @Override
            public void save(Request request) {
                requests.add(request);
            }

            @Override
            public List<Request> findAll() {
                return requests;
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
        };

        RequestService service = new RequestService(repository);

        service.registerFactory("cleaning", new CleaningRequestFactory());

        service.createRequest(
                1,
                "Аружан",
                "101",
                "Бөлмені тазалау қажет",
                "cleaning"
        );

        assertEquals(1, requests.size());
        assertEquals("cleaning", requests.get(0).getCategory());
    }
}