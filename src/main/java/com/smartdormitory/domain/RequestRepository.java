package com.smartdormitory.domain;

import java.util.List;
import java.util.Optional;

public interface RequestRepository {

    default Request saveNew(Request request) {
        save(request);
        return request;
    }

    void save(Request request);

    List<Request> findAll();

    Optional<Request> findById(int id);

    void deleteById(int id);
}