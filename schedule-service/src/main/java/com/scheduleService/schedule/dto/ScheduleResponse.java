package com.scheduleService.schedule.dto;

import com.scheduleService.schedule.enums.CourseType;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public class ScheduleResponse {
    private UUID id;
    private UUID teacherId;
    private UUID courseId;
    private UUID classroomId;
    private CourseType courseType;
    private LocalTime startTime;
    private LocalTime endTime;
    private LocalDate date;

    public ScheduleResponse(UUID id, UUID teacherId, UUID courseId, UUID classroomId, CourseType courseType, LocalTime startTime, LocalTime endTime, LocalDate date) {
        this.id = id;
        this.teacherId = teacherId;
        this.courseId = courseId;
        this.classroomId = classroomId;
        this.courseType = courseType;
        this.startTime = startTime;
        this.endTime = endTime;
        this.date = date;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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
