package com.example.endpoint.model;

public class Employee {
    private int id;
    private String name;
    private String role;

    // Constructor
    public Employee(int id, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }

    // Getters (needed for JSON serialization)
    public int getId() { return id; }
    public String getName() { return name; }
    public String getRole() { return role; }
}
