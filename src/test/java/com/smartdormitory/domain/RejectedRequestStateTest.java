package com.smartdormitory.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RejectedRequestStateTest {

    private final RejectedRequestState state = new RejectedRequestState();

    @Test
    void acceptShouldThrowException() {
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> state.accept(null)
        );

        assertEquals(
                "Қабылданбаған өтінімді қабылдау мүмкін емес!",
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
                "Қабылданбаған өтінімді орындау мүмкін емес!",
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
                "Қабылданбаған өтінімді аяқтау мүмкін емес!",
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
                "Өтінім қабылданбаған!",
                exception.getMessage()
        );
    }

    @Test
    void getStatusShouldReturnRejected() {
        assertEquals(RequestStatus.REJECTED, state.getStatus());
    }
}