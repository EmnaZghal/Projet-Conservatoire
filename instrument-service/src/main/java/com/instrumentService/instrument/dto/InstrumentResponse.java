package com.instrumentService.instrument.dto;

import java.util.UUID;

public class InstrumentResponse {

    private UUID id;
    private String name;
    private String type;
    private String brand;
    private boolean is_available;

    public InstrumentResponse() {

    }

    public InstrumentResponse(UUID id,String name, String type, String brand, boolean is_available) {
        this.id = id;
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
