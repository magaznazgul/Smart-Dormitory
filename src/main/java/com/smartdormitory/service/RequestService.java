package com.smartdormitory.service;

import com.smartdormitory.domain.Request;
import com.smartdormitory.domain.RequestRepository;
import com.smartdormitory.domain.RequestStatus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RequestService {

    private final RequestRepository repository;
    private final List<RequestObserver> observers = new ArrayList<>();
    private final Map<String, RequestFactory> factories = new HashMap<>();

    public RequestService(RequestRepository repository) {
        this.repository = repository;

        registerFactory("repair", new RepairRequestFactory());
        registerFactory("other", new GeneralRequestFactory());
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

    public void createRequest(
            int id,
            String residentName,
            String roomNumber,
            String description,
            String category
    ) {
        RequestFactory factory = factories.get(category.toLowerCase());

        if (factory == null) {
            throw new IllegalArgumentException("Өтінім санаты табылмады!");
        }

        Request request = factory.createRequest(
                id, residentName, roomNumber, description, category
        );

        repository.save(request);
    }

    public List<Request> getAllRequests() {
        return repository.findAll();
    }

    public void updateStatus(int id, RequestStatus status) {

        Request request = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Өтінім табылмады!")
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

        notifyObservers(request);
    }

    public void deleteRequest(int id) {
        Request request = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Өтінім табылмады!")
                );

        repository.deleteById(request.getId());
    }
}