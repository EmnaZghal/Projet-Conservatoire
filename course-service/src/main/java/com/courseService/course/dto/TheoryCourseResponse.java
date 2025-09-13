package com.courseService.course.dto;


import java.util.UUID;

public class TheoryCourseResponse {
    private UUID id;
    private String name;
    private Integer maxStudents;
    private double price;
    private String description;
    private Boolean active;

    public TheoryCourseResponse() {
    }

    public TheoryCourseResponse(UUID id, String name, Integer maxStudents, double price, String description, Boolean active) {
        this.id = id;
        this.name = name;
        this.maxStudents = maxStudents;
        this.price = price;
        this.description = description;
        this.active = active;

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getMaxStudents() {
        return maxStudents;
    }

    public void setMaxStudents(Integer maxStudents) {
        this.maxStudents = maxStudents;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}
