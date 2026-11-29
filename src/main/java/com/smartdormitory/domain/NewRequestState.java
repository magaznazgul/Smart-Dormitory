package com.smartdormitory.domain;

public class NewRequestState implements RequestState {

    @Override
    public void accept(Request request) {
        request.setState(new AcceptedRequestState());
    }

    @Override
    public void startProgress(Request request) {
        throw new IllegalStateException("Алдымен өтінімді қабылдау қажет!");
    }

    @Override
    public void complete(Request request) {
        throw new IllegalStateException("Алдымен өтінімді орындау қажет!");
    }

    @Override
    public void reject(Request request) {
        request.setState(new RejectedRequestState());
    }

    @Override
    public RequestStatus getStatus() {
        return RequestStatus.NEW;
    }
}