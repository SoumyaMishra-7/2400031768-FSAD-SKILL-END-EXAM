package com.klef.fsad.exam;

import java.time.LocalDate;

public class Hospital {

    private int id;
    private String name;
    private String description;
    private LocalDate date;
    private String status;
    private String location;
    private String contactNumber;
    private int totalBeds;

    public Hospital() {
    }

    public Hospital(String name, String description, LocalDate date, String status,
                    String location, String contactNumber, int totalBeds) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.status = status;
        this.location = location;
        this.contactNumber = contactNumber;
        this.totalBeds = totalBeds;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public int getTotalBeds() {
        return totalBeds;
    }

    public void setTotalBeds(int totalBeds) {
        this.totalBeds = totalBeds;
    }
}
