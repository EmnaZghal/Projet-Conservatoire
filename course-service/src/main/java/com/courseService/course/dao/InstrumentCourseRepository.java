package com.courseService.course.dao;

import com.courseService.course.entities.InstrumentCourse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface InstrumentCourseRepository extends JpaRepository<InstrumentCourse, UUID> {
}
