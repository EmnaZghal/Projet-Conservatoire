package com.teacherService.teacher.entities;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table (name = "specialty")
public class Specialty {

    @Id
    @Column(columnDefinition = "UUID")
    private UUID id = UUID.randomUUID();

    @Column(nullable = false, unique = true)
    private String name;

    public Specialty() {

    }
    public Specialty(String name) {
        this.name = name;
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
}
