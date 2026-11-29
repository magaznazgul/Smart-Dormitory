package com.smartdormitory.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RequestBuilderTest {

    @Test
    void builderCreatesRequestCorrectly() {

        Request request = new RequestBuilder()
                .id(1)
                .residentName("Аружан")
                .roomNumber("101")
                .description("Жарық жоқ")
                .category("repair")
                .build();

        assertEquals(1, request.getId());
        assertEquals("Аружан", request.getResidentName());
        assertEquals("101", request.getRoomNumber());
        assertEquals("Жарық жоқ", request.getDescription());
        assertEquals("repair", request.getCategory());
        assertEquals(RequestStatus.NEW, request.getStatus());
    }
}