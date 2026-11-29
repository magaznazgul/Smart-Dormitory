package com.smartdormitory.service;

import com.smartdormitory.domain.Request;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RequestPriorityStrategyTest {

    @Test
    void repairRequestHasHighPriority() {
        Request request = new Request(
                1, "Аружан", "101", "Жарық жоқ", "repair"
        );

        RequestPriorityContext context =
                new RequestPriorityContext(new RepairPriorityStrategy());

        assertEquals(1, context.calculatePriority(request));
    }

    @Test
    void generalRequestHasNormalPriority() {
        Request request = new Request(
                2, "Аружан", "102", "Анықтама қажет", "general"
        );

        RequestPriorityContext context =
                new RequestPriorityContext(new GeneralPriorityStrategy());

        assertEquals(2, context.calculatePriority(request));
    }

    @Test
    void strategyCanBeChanged() {
        Request request = new Request(
                3, "Аружан", "103", "Мәселе", "general"
        );

        RequestPriorityContext context =
                new RequestPriorityContext(new GeneralPriorityStrategy());

        context.setStrategy(new RepairPriorityStrategy());

        assertEquals(1, context.calculatePriority(request));
    }
}