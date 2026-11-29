package com.smartdormitory.domain;

public interface RequestState {

    void accept(Request request);

    void startProgress(Request request);

    void complete(Request request);

    void reject(Request request);

    RequestStatus getStatus();
}