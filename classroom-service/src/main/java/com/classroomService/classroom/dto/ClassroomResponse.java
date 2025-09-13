package com.classroomService.classroom.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Id;

import java.util.UUID;

public class ClassroomResponse {


    private UUID id;
    private String name;
    private int capacity;
    private boolean available;

    public ClassroomResponse() {
    }

    public ClassroomResponse(UUID id, String name, int capacity, boolean available) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.available = available;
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
