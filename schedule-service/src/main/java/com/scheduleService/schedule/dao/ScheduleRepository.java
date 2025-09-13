package com.scheduleService.schedule.dao;

import com.scheduleService.schedule.entities.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

public interface ScheduleRepository extends JpaRepository<Schedule, UUID> {

    List<Schedule> findByClassroomIdAndDate(UUID classroomId, LocalDate date);
    List<Schedule> findByTeacherIdAndDate(UUID teacherId, LocalDate date);

}
