package com.smartdormitory.service;

import com.smartdormitory.domain.Request;

public interface RequestPriorityStrategy {
    int calculatePriority(Request request);
}