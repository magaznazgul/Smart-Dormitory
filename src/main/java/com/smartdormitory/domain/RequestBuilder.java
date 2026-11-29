package com.smartdormitory.domain;

public class RequestBuilder {

    private int id;
    private String residentName;
    private String roomNumber;
    private String description;
    private String category;

    public RequestBuilder id(int id) {
        this.id = id;
        return this;
    }

    public RequestBuilder residentName(String residentName) {
        this.residentName = residentName;
        return this;
    }

    public RequestBuilder roomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
        return this;
    }

    public RequestBuilder description(String description) {
        this.description = description;
        return this;
    }

    public RequestBuilder category(String category) {
        this.category = category;
        return this;
    }

    public Request build() {
        return new Request(
                id,
                residentName,
                roomNumber,
                description,
                category
        );
    }
}