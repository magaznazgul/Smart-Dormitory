package com.smartdormitory.service;

import com.smartdormitory.domain.Request;

public class GeneralPriorityStrategy implements RequestPriorityStrategy {

    @Override
    public int calculatePriority(Request request) {
        return 2;
    }
}