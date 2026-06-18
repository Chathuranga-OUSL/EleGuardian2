package com.s22010243.eleguardian.models;

public class Report {

    int id;
    String type, location, description, status;

    public Report(int id, String type, String location, String description, String status) {
        this.id = id;
        this.type = type;
        this.location = location;
        this.description = description;
        this.status = status;
    }

    public int getId() { return id; }
    public String getType() { return type; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }

    public void setType(String type) { this.type = type; }
    public void setLocation(String location) { this.location = location; }
    public void setDescription(String description) { this.description = description; }
    public void setStatus(String status) { this.status = status; }
}