package com.smartdormitory.service;

import com.smartdormitory.domain.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RequestService {

    private final RequestRepository repository;
    private final List<RequestObserver> observers = new ArrayList<>();
    private final Map<String, RequestFactory> factories = new HashMap<>();

    private final RequestPriorityContext priorityContext;

    public RequestService(RequestRepository repository) {
        this.repository = repository;

        registerFactory("repair", new RepairRequestFactory());
        registerFactory("other", new GeneralRequestFactory());

        priorityContext = new RequestPriorityContext(
                new GeneralPriorityStrategy()
        );
    }

    public void registerFactory(String category, RequestFactory factory) {
        factories.put(category.toLowerCase(), factory);
    }

    public void addObserver(RequestObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(Request request) {
        for (RequestObserver observer : observers) {
            observer.onStatusChanged(request);
        }
    }

    // Builder және Factory Method арқылы өтінім құру
    public Request createRequest(
            String residentName,
            String roomNumber,
            String description,
            String category
    ) {
        RequestFactory factory = factories.get(category.toLowerCase());

        if (factory == null) {
            throw new IllegalArgumentException(
                    "Өтінім санаты табылмады!"
            );
        }

        RequestBuilder builder = new RequestBuilder()
                .id(0)
                .residentName(residentName)
                .roomNumber(roomNumber)
                .description(description)
                .category(category);

        Request builtRequest = builder.build();

        Request request = factory.createRequest(
                builtRequest.getId(),
                builtRequest.getResidentName(),
                builtRequest.getRoomNumber(),
                builtRequest.getDescription(),
                builtRequest.getCategory()
        );

        return repository.saveNew(request);
    }

    // Ескі шақырулармен үйлесімділік
    public void createRequest(
            int id,
            String residentName,
            String roomNumber,
            String description,
            String category
    ) {
        createRequest(
                residentName,
                roomNumber,
                description,
                category
        );
    }

    public List<Request> getAllRequests() {
        return repository.findAll();
    }

    // Strategy арқылы өтінім басымдығын есептеу
    public int calculatePriority(Request request) {

        if (request instanceof RepairRequest) {
            priorityContext.setStrategy(
                    new RepairPriorityStrategy()
            );
        } else {
            priorityContext.setStrategy(
                    new GeneralPriorityStrategy()
            );
        }

        return priorityContext.calculatePriority(request);
    }

    public void updateStatus(int id, RequestStatus status) {

        Request request = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Өтінім табылмады!"
                        )
                );

        switch (status) {
            case ACCEPTED -> request.accept();
            case IN_PROGRESS -> request.startProgress();
            case COMPLETED -> request.complete();
            case REJECTED -> request.reject();
            case NEW -> throw new IllegalArgumentException(
                    "Өтінімнің бастапқы күйіне қайтару мүмкін емес!"
            );
        }

        repository.save(request);
        notifyObservers(request);
    }

    public void deleteRequest(int id) {

        Request request = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Өтінім табылмады!"
                        )
                );

        repository.deleteById(request.getId());
    }
}