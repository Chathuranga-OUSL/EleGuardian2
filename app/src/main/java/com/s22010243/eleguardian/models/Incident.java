package com.s22010243.eleguardian.models;

public class Incident {

    private int id;
    private String type;
    private String location;
    private String description;
    private String status;

    public Incident() {

    }

    public Incident(int id,
                    String type,
                    String location,
                    String description,
                    String status) {

        this.id = id;
        this.type = type;
        this.location = location;
        this.description = description;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}