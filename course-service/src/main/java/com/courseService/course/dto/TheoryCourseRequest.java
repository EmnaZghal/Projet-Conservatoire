package com.courseService.course.dto;

import jakarta.validation.constraints.*;


public class TheoryCourseRequest {


    @NotBlank(message = "Course name is required")
    private String name;

    @NotNull(message = "Max students is required")
    @Min(value = 1, message = "Max students must be at least 1")
    private Integer maxStudents;

    @NotNull(message = "Price is required")
    @PositiveOrZero(message = "Price must be a positive value or zero")
    private double price;

    @NotNull(message = "Description is required")
    private String description;

    @NotNull(message = "Active is required")
    private Boolean active;




    public TheoryCourseRequest() {
    }

    public TheoryCourseRequest(String name, Integer maxStudents, double price, String description, Boolean active) {
        this.name = name;
        this.maxStudents = maxStudents;
        this.price = price;
        this.description = description;
        this.active = active;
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
