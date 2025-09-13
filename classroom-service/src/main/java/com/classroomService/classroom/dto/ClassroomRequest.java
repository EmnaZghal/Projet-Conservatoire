package com.classroomService.classroom.dto;

import jakarta.validation.constraints.*;
import java.util.UUID;

public class ClassroomRequest {
    @NotBlank(message = "Name is required")
    private String name;

    @Min(value = 1, message = "Capacity must be greater than or equal to 2")
    @Max(value = 100, message = "Capacity must be less than or equal to 100")
    @NotBlank(message = "Capacity is required")
    private int capacity;

    @NotBlank(message = "Available is required")
    private boolean available;

    public ClassroomRequest() {
    }

    public ClassroomRequest(String name, int capacity, boolean available) {
        this.name = name;
        this.capacity = capacity;
        this.available = available;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean getAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
