package com.smartdormitory.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InProgressRequestStateTest {

    private final InProgressRequestState state = new InProgressRequestState();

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
    void startProgressShouldThrowException() {
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> state.startProgress(null)
        );

        assertEquals(
                "Өтінім орындалып жатыр!",
                exception.getMessage()
        );
    }

    @Test
    void completeShouldChangeStateToCompleted() {
        Request request = createRequest();

        state.complete(request);

        assertEquals(RequestStatus.COMPLETED, request.getStatus());
    }

    @Test
    void rejectShouldChangeStateToRejected() {
        Request request = createRequest();

        state.reject(request);

        assertEquals(RequestStatus.REJECTED, request.getStatus());
    }

    @Test
    void getStatusShouldReturnInProgress() {
        assertEquals(RequestStatus.IN_PROGRESS, state.getStatus());
    }
}