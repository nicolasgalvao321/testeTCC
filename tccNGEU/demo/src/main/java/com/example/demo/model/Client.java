package com.example.demo.model;

public class Client {

    private Long id;
    private String name;
    private int lastVisitDays;
    private int points;
    private String level;

    // Construtor completo
    public Client(Long id, String name, int lastVisitDays, int points, String level) {
        this.id = id;
        this.name = name;
        this.lastVisitDays = lastVisitDays;
        this.points = points;
        this.level = level;
    }

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public int getLastVisitDays() { return lastVisitDays; }
    public int getPoints() { return points; }
    public String getLevel() { return level; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setLastVisitDays(int lastVisitDays) { this.lastVisitDays = lastVisitDays; }
    public void setPoints(int points) { this.points = points; }
    public void setLevel(String level) { this.level = level; }
}