package com.smartdormitory.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AcceptedRequestStateTest {

    private final AcceptedRequestState state = new AcceptedRequestState();

    @Test
    void acceptShouldThrowException() {
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> state.accept(null)
        );

        assertEquals(
                "Өтінім қабылданып қойған!",
                exception.getMessage()
        );
    }

    @Test
    void startProgressShouldChangeStateToInProgress() {
        Request request = new Request(
                1, "Test Resident", "101",
                "Жөндеу қажет", "Жөндеу"
        );

        state.startProgress(request);

        assertEquals(RequestStatus.IN_PROGRESS, request.getStatus());
    }

    @Test
    void completeShouldThrowException() {
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> state.complete(null)
        );

        assertEquals(
                "Алдымен өтінімді орындау қажет!",
                exception.getMessage()
        );
    }

    @Test
    void rejectShouldChangeStateToRejected() {
        Request request = new Request(
                1, "Test Resident", "101",
                "Жөндеу қажет", "Жөндеу"
        );

        state.reject(request);

        assertEquals(RequestStatus.REJECTED, request.getStatus());
    }

    @Test
    void getStatusShouldReturnAccepted() {
        assertEquals(RequestStatus.ACCEPTED, state.getStatus());
    }
}