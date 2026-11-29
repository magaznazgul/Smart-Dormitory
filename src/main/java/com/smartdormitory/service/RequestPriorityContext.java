package com.smartdormitory.service;

import com.smartdormitory.domain.Request;

public class RequestPriorityContext {

    private RequestPriorityStrategy strategy;

    public RequestPriorityContext(RequestPriorityStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(RequestPriorityStrategy strategy) {
        this.strategy = strategy;
    }

    public int calculatePriority(Request request) {
        return strategy.calculatePriority(request);
    }
}