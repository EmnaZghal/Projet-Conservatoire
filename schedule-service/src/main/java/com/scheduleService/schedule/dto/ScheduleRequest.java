package com.scheduleService.schedule.dto;


import java.util.UUID;

import com.scheduleService.schedule.enums.CourseType;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;


public class ScheduleRequest {
    @NotNull(message = "Teacher ID is required")
    private UUID teacherId;

    @NotNull(message = "Course ID is required")
    private UUID courseId;

    @NotNull(message = "Classroom ID is required")
    private UUID classroomId;

    @NotNull(message = "Course Type is required")
    private CourseType courseType;

    @NotNull(message = "Start Time is required")
    private LocalTime startTime;

    @NotNull(message = "End Time is required")
    private LocalTime endTime;

    @NotNull(message = "Date is required")
    private LocalDate date;

    public ScheduleRequest(UUID teacherId, UUID courseId, UUID classroomId, CourseType courseType, LocalTime startTime, LocalTime endTime, LocalDate date) {
        this.teacherId = teacherId;
        this.courseId = courseId;
        this.classroomId = classroomId;
        this.courseType = courseType;
        this.startTime = startTime;
        this.endTime = endTime;
        this.date = date;
    }

    public UUID getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(UUID teacherId) {
        this.teacherId = teacherId;
    }

    public UUID getCourseId() {
        return courseId;
    }

    public void setCourseId(UUID courseId) {
        this.courseId = courseId;
    }

    public UUID getClassroomId() {
        return classroomId;
    }

    public void setClassroomId(UUID classroomId) {
        this.classroomId = classroomId;
    }

    public CourseType getCourseType() {
        return courseType;
    }

    public void setCourseType(CourseType courseType) {
        this.courseType = courseType;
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
}
