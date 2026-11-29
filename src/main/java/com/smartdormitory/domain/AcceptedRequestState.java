package com.smartdormitory.domain;

public class AcceptedRequestState implements RequestState {

    @Override
    public void accept(Request request) {
        throw new IllegalStateException("Өтінім қабылданып қойған!");
    }

    @Override
    public void startProgress(Request request) {
        request.setState(new InProgressRequestState());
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
        return RequestStatus.ACCEPTED;
    }
}