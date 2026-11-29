package com.smartdormitory.domain;

public class RejectedRequestState implements RequestState {

    @Override
    public void accept(Request request) {
        throw new IllegalStateException("Қабылданбаған өтінімді қабылдау мүмкін емес!");
    }

    @Override
    public void startProgress(Request request) {
        throw new IllegalStateException("Қабылданбаған өтінімді орындау мүмкін емес!");
    }

    @Override
    public void complete(Request request) {
        throw new IllegalStateException("Қабылданбаған өтінімді аяқтау мүмкін емес!");
    }

    @Override
    public void reject(Request request) {
        throw new IllegalStateException("Өтінім қабылданбаған!");
    }

    @Override
    public RequestStatus getStatus() {
        return RequestStatus.REJECTED;
    }
}