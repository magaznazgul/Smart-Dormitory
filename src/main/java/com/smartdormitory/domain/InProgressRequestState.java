package com.smartdormitory.domain;

public class InProgressRequestState implements RequestState {

    @Override
    public void accept(Request request) {
        throw new IllegalStateException("Өтінім қабылданып қойған!");
    }

    @Override
    public void startProgress(Request request) {
        throw new IllegalStateException("Өтінім орындалып жатыр!");
    }

    @Override
    public void complete(Request request) {
        request.setState(new CompletedRequestState());
    }

    @Override
    public void reject(Request request) {
        request.setState(new RejectedRequestState());
    }

    @Override
    public RequestStatus getStatus() {
        return RequestStatus.IN_PROGRESS;
    }
}