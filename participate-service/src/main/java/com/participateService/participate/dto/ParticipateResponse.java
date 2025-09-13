package com.participateService.participate.dto;

import com.participateService.participate.enums.CourseType;

import java.time.LocalDate;
import java.util.UUID;

public class ParticipateResponse {

    private UUID id;
    private UUID studentId;
    private UUID courseId;
    private CourseType courseType;
    private LocalDate startDate;
    private Integer duration;
    private Double price;

    public ParticipateResponse() {
    }

    public ParticipateResponse(UUID id, UUID studentId, UUID courseId,CourseType courseType, LocalDate startDate, Integer duration, Double price) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.courseType = courseType;
        this.startDate = startDate;
        this.duration = duration;
        this.price = price;
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getStudentId() {
        return studentId;
    }

    public void setStudentId(UUID studentId) {
        this.studentId = studentId;
    }

    public UUID getScheduleId() {
        return courseId;
    }

    public void setScheduleId(UUID courseId) {
        this.courseId = courseId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public UUID getCourseId() {
        return courseId;
    }

    public void setCourseId(UUID courseId) {
        this.courseId = courseId;
    }

    public CourseType getCourseType() {
        return courseType;
    }

    public void setCourseType(CourseType courseType) {
        this.courseType = courseType;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
