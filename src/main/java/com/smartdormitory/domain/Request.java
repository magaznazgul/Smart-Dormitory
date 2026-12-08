package com.smartdormitory.domain;

public class Request {

    private int id;
    private String residentName;
    private String roomNumber;
    private String description;
    private String category;
    private RequestStatus status;
    private RequestState state = new NewRequestState();

    // Ескі конструктор
    public Request(int id, String residentName,
                   String roomNumber, String description,
                   String category) {

        this.id = id;
        this.residentName = residentName;
        this.roomNumber = roomNumber;
        this.description = description;
        this.category = category;
        this.status = state.getStatus();
    }

    // ID-сіз жаңа конструктор
    public Request(String residentName, String roomNumber,
                   String description, String category) {
        this(0, residentName, roomNumber, description, category);
    }

    public int getId() {
        return id;
    }

    // Репозиторий ID тағайындайды
    public void assignId(int id) {
        if (this.id != 0 || id <= 0) {
            throw new IllegalArgumentException("ID тағайындау мүмкін емес!");
        }
        this.id = id;
    }

    public String getResidentName() {
        return residentName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public void setState(RequestState state) {
        this.state = state;
        this.status = state.getStatus();
    }

    public void accept() {
        state.accept(this);
    }

    public void startProgress() {
        state.startProgress(this);
    }

    public void complete() {
        state.complete(this);
    }

    public void reject() {
        state.reject(this);
    }

    @Override
    public String toString() {
        return "Өтінім №" + id +
                " | Тұрғын: " + residentName +
                " | Бөлме: " + roomNumber +
                " | Сипаттама: " + description +
                " | Санат: " + category +
                " | Күйі: " + status;
    }
}