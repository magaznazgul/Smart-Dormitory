package com.smartdormitory.domain;

public class CompletedRequestState implements RequestState {

    @Override
    public void accept(Request request) {
        throw new IllegalStateException("Аяқталған өтінімді қабылдау мүмкін емес!");
    }

    @Override
    public void startProgress(Request request) {
        throw new IllegalStateException("Аяқталған өтінімді қайта бастау мүмкін емес!");
    }

    @Override
    public void complete(Request request) {
        throw new IllegalStateException("Өтінім аяқталып қойған!");
    }

    @Override
    public void reject(Request request) {
        throw new IllegalStateException("Аяқталған өтінімді қабылдамау мүмкін емес!");
    }

    @Override
    public RequestStatus getStatus() {
        return RequestStatus.COMPLETED;
    }
}