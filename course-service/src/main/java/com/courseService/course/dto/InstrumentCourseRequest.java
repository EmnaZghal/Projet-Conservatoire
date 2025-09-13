package com.courseService.course.dto;

import jakarta.validation.constraints.*;

public class InstrumentCourseRequest {

    @NotBlank(message = "Course name is required")
    private String name;

    @NotBlank(message = "Instrument is required")
    private String instrument;

    @NotNull(message = "Max students is required")
    @Min(value = 1, message = "Max students must be at least 1")
    private Integer maxStudents;

    @NotNull(message = "Price is required")
    @PositiveOrZero(message = "Price must be a positive value or zero")
    private double price;

    public InstrumentCourseRequest() {
    }

    public InstrumentCourseRequest(String name, String instrument, Integer maxStudents, double price) {
        this.name = name;
        this.instrument = instrument;
        this.maxStudents = maxStudents;
        this.price = price;
    }

    // Getters and setters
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
