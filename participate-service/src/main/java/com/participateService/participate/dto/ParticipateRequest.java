package com.participateService.participate.dto;

import com.participateService.participate.enums.CourseType;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.UUID;

public class ParticipateRequest {

    @NotNull(message = "Student ID cannot be null")
    private UUID studentId;

    @NotNull(message = "Course ID cannot be null")
    private UUID courseId;

    @NotNull(message = "Course type cannot be null")
    private CourseType courseType;

    @NotNull(message = "Start date cannot be null")
    @FutureOrPresent(message = "Start date must be today or in the future")
    private LocalDate startDate;

    @NotNull(message = "Duration cannot be null")
    private Integer duration;

    public ParticipateRequest() {
    }


    public ParticipateRequest(LocalDate startDate, UUID studentId, UUID courseId, CourseType courseType, Integer duration) {
        this.startDate = startDate;
        this.studentId = studentId;
        this.courseId = courseId;
        this.courseType = courseType;
        this.duration = duration;
    }

    public UUID getStudentId() {
        return studentId;
    }

    public void setStudentId(UUID studentId) {
        this.studentId = studentId;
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

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }
}
