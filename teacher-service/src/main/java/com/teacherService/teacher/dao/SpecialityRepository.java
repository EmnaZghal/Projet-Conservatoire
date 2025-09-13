package com.teacherService.teacher.dao;

import com.teacherService.teacher.entities.Specialty;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpecialityRepository extends JpaRepository<Specialty, UUID> {
}
