package com.example.demo.model;

public class Appointment {

    private Long id;
    private Long clientId;
    private String date;

    public Appointment(Long id, Long clientId, String date) {
        this.id = id;
        this.clientId = clientId;
        this.date = date;
    }

    public Long getId() { return id; }
    public Long getClientId() { return clientId; }
    public String getDate() { return date; }
}