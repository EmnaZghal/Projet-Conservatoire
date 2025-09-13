package com.courseService.course.dao;

import com.courseService.course.entities.TheoryCourse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TheoryCourseRepository extends JpaRepository<TheoryCourse, UUID> {
}
