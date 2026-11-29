package com.smartdormitory.service;

import com.smartdormitory.domain.Request;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CleaningRequestFactoryTest {

    @Test
    void cleaningFactoryCreatesCleaningRequest() {
        RequestFactory factory = new CleaningRequestFactory();

        Request request = factory.createRequest(
                1,
                "Аружан",
                "101",
                "Бөлмені тазалау қажет",
                "cleaning"
        );

        assertEquals("cleaning", request.getCategory());
        assertEquals("Аружан", request.getResidentName());
        assertEquals("101", request.getRoomNumber());
    }
}