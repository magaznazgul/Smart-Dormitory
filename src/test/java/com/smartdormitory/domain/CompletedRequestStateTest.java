package com.smartdormitory.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompletedRequestStateTest {

    private final CompletedRequestState state = new CompletedRequestState();

    @Test
    void acceptShouldThrowException() {
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> state.accept(null)
        );

        assertEquals(
                "Аяқталған өтінімді қабылдау мүмкін емес!",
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
                "Аяқталған өтінімді қайта бастау мүмкін емес!",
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
                "Өтінім аяқталып қойған!",
                exception.getMessage()
        );
    }

    @Test
    void rejectShouldThrowException() {
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> state.reject(null)
        );

        assertEquals(
                "Аяқталған өтінімді қабылдамау мүмкін емес!",
                exception.getMessage()
        );
    }

    @Test
    void getStatusShouldReturnCompleted() {
        assertEquals(RequestStatus.COMPLETED, state.getStatus());
    }
}