package com.teacherService.teacher.dao;

import com.teacherService.teacher.entities.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TeacherRepository extends JpaRepository<Teacher, UUID> {
    boolean existsByEmail(String email);
}
