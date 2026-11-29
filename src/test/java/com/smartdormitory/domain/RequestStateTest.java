package com.smartdormitory.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RequestStateTest {

    @Test
    void newRequestCanBeAccepted() {
        Request request = new Request(
                1, "Аружан", "101", "Жарық жоқ", "repair"
        );

        request.accept();

        assertEquals(RequestStatus.ACCEPTED, request.getStatus());
    }

    @Test
    void acceptedRequestCanStartProgress() {
        Request request = new Request(
                1, "Аружан", "101", "Жарық жоқ", "repair"
        );

        request.accept();
        request.startProgress();

        assertEquals(RequestStatus.IN_PROGRESS, request.getStatus());
    }

    @Test
    void inProgressRequestCanBeCompleted() {
        Request request = new Request(
                1, "Аружан", "101", "Жарық жоқ", "repair"
        );

        request.accept();
        request.startProgress();
        request.complete();

        assertEquals(RequestStatus.COMPLETED, request.getStatus());
    }

    @Test
    void newRequestCanBeRejected() {
        Request request = new Request(
                1, "Аружан", "101", "Жарық жоқ", "repair"
        );

        request.reject();

        assertEquals(RequestStatus.REJECTED, request.getStatus());
    }

    @Test
    void completedRequestCannotBeAcceptedAgain() {
        Request request = new Request(
                1, "Аружан", "101", "Жарық жоқ", "repair"
        );

        request.accept();
        request.startProgress();
        request.complete();

        assertThrows(
                IllegalStateException.class,
                request::accept
        );
    }
}