package com.instrumentService.instrument.entities;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "instruments")
public class Instrument {
    @Id
    @Column(columnDefinition = "UUID")
    private UUID id = UUID.randomUUID();

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    private boolean is_available;

    public Instrument() {}

    public Instrument(String name, String type, String brand, boolean is_available) {
        this.name = name;
        this.type = type;
        this.brand = brand;
        this.is_available = is_available;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getBrand() {
        return brand;
    }

    public boolean getIs_available() {
        return is_available;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setIs_available(boolean is_available) {
        this.is_available = is_available;
    }
}
