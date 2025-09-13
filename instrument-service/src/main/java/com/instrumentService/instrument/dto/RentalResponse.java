package com.instrumentService.instrument.dto;

import com.instrumentService.instrument.enums.UserType;
import com.instrumentService.instrument.enums.Status;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public class RentalResponse {
    private UUID id;
    private UUID userId;
    private UserType userType;
    private UUID instrumentId;
    private LocalTime startTime;
    private LocalTime endTime;
    private LocalDate date;
    private Status status;

    public RentalResponse() {
    }

    public RentalResponse(UUID id, UUID userId, UserType userType, UUID instrumentId, LocalTime startTime, LocalTime endTime, LocalDate date, Status status) {
        this.id = id;
        this.userId = userId;
        this.userType = userType;
        this.instrumentId = instrumentId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.date = date;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public UserType getUserType() {
        return userType;
    }

    public void setUserType(UserType userType) {
        this.userType = userType;
    }

    public UUID getInstrumentId() {
        return instrumentId;
    }

    public void setInstrumentId(UUID instrumentId) {
        this.instrumentId = instrumentId;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
