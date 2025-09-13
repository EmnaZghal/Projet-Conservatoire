package com.courseService.course.entities;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "instrument_course")
public class InstrumentCourse {

    @Id
    @Column(columnDefinition = "UUID")
    private UUID id = UUID.randomUUID();

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String instrument;

    @Column(nullable = false)
    private Integer maxStudents;

    @Column(nullable = false)
    private double price;

    public InstrumentCourse() {
    }

    public InstrumentCourse(String name, String instrument, Integer maxStudents, double price) {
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
