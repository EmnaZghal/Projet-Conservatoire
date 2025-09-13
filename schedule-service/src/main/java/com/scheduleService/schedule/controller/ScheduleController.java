package com.scheduleService.schedule.controller;

import com.scheduleService.schedule.dto.ScheduleRequest;
import com.scheduleService.schedule.dto.ScheduleResponse;
import com.scheduleService.schedule.entities.Schedule;
import com.scheduleService.schedule.service.ScheduleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/schedule")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Schedule addSchedule(@Valid @RequestBody ScheduleRequest scheduleRequest) {
        return scheduleService.addSchedule(scheduleRequest);

    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ScheduleResponse> getAllSchedules() {
        return scheduleService.getAllSchedules();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateSchedule(@PathVariable UUID id, @Valid @RequestBody ScheduleRequest scheduleRequest) {
        scheduleService.updateSchedule(id, scheduleRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSchedule(@PathVariable UUID id) {
        scheduleService.deleteSchedule(id);
    }

    @GetMapping("/exists/{id}")
    @ResponseStatus(HttpStatus.OK)
    public boolean doesScheduleExist(@PathVariable UUID id) {
        return scheduleService.doesScheduleExist(id);
    }

    @GetMapping("/list/{classroomId}/{date}/{startTime}/{endTime}")
    @ResponseStatus(HttpStatus.OK)
    public Boolean getAllScheduleByClassroom(@PathVariable UUID classroomId,@PathVariable LocalDate date, @PathVariable LocalTime startTime, @PathVariable LocalTime endTime) {

        return scheduleService.isClassroomAvailable(classroomId, date, startTime, endTime);
    }

}
