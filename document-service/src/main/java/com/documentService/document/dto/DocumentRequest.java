package com.documentService.document.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.documentService.document.enums.CourseType;
import jakarta.validation.constraints.*;

public class DocumentRequest {

    @NotBlank(message = "The document is required")
    private String file;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Course Id is required")
    private UUID courseId;


    @NotBlank(message = "Course type is required")
    private CourseType courseType;

    @NotBlank(message = "Teacher Id is required")
    private UUID teacherId;

    @NotBlank(message = "Description is required")
    private String description;


    public DocumentRequest() {
    }

    public DocumentRequest(String file, String title, UUID courseId, CourseType courseType, UUID teacherId, String description) {
        this.file = file;
        this.title = title;
        this.courseId = courseId;
        this.courseType = courseType;
        this.teacherId = teacherId;
        this.description = description;
    }

    public String getFile() {
        return file;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

    public UUID getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(UUID teacherId) {
        this.teacherId = teacherId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
