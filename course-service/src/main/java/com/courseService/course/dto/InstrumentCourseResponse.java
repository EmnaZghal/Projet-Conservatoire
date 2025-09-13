package com.courseService.course.dto;

import java.util.UUID;

public class InstrumentCourseResponse {
    private UUID id;
    private String name;
    private String instrument;
    private Integer maxStudents;
    private double price;

    public InstrumentCourseResponse() {
    }

    public InstrumentCourseResponse(UUID id, String name, String instrument, Integer maxStudents, double price) {
        this.id = id;
        this.name = name;
        this.instrument = instrument;
        this.maxStudents = maxStudents;
        this.price = price;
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

    public String getInstrument() {
        return instrument;
    }

    public void setInstrument(String instrument) {
        this.instrument = instrument;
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
}
