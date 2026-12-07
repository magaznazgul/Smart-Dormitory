package com.smartdormitory.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NewRequestStateTest {

    private final NewRequestState state = new NewRequestState();

    private Request createRequest() {
        return new Request(
                1,
                "Test Resident",
                "101",
                "Жөндеу қажет",
                "Жөндеу"
        );
    }

    @Test
    void acceptShouldChangeStateToAccepted() {
        Request request = createRequest();

        state.accept(request);

        assertEquals(RequestStatus.ACCEPTED, request.getStatus());
    }

    @Test
    void startProgressShouldThrowException() {
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> state.startProgress(null)
        );

        assertEquals(
                "Алдымен өтінімді қабылдау қажет!",
                exception.getMessage()
        );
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
        Request request = createRequest();

        state.reject(request);

        assertEquals(RequestStatus.REJECTED, request.getStatus());
    }

    @Test
    void getStatusShouldReturnNew() {
        assertEquals(RequestStatus.NEW, state.getStatus());
    }
}