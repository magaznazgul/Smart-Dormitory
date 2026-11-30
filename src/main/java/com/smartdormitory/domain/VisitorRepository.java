package com.smartdormitory.domain;

import java.util.List;

public interface VisitorRepository {

    void save(Visitor visitor);

    List<Visitor> findAll();

    void deleteByIndex(int index);
}