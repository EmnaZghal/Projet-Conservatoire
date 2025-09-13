package com.scheduleService.schedule.service;

import com.scheduleService.schedule.config.WebClientConfig;
import com.scheduleService.schedule.dao.ScheduleRepository;
import com.scheduleService.schedule.dto.ScheduleRequest;
import com.scheduleService.schedule.dto.ScheduleResponse;
import com.scheduleService.schedule.entities.Schedule;
import com.scheduleService.schedule.enums.CourseType;
import com.scheduleService.schedule.exception.ValidationException;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final WebClient.Builder webClientBuilder;

    public ScheduleService(ScheduleRepository scheduleRepository, WebClient.Builder webClientBuilder ) {
        this.scheduleRepository = scheduleRepository;
        this.webClientBuilder = webClientBuilder;
    }

    public Schedule addSchedule(ScheduleRequest scheduleRequest) {

        List<String> errors = new ArrayList<>();

        System.out.println("test");

        //check the classroom
            Boolean classroomExists = webClientBuilder.build().get()
                    .uri("http://classroom-service/api/classroom/exists/{id}", scheduleRequest.getClassroomId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();

            System.out.println("hhh");
        if (Boolean.FALSE.equals(classroomExists)) {
            errors.add("Classroom does not exist.");
        } else {
            // Check classroom availability
            Boolean classroomAvailable = webClientBuilder.build().get()
                    .uri("http://classroom-service/api/classroom/available/{id}", scheduleRequest.getClassroomId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();

            if (Boolean.FALSE.equals(classroomAvailable)) {
                errors.add("Classroom is not available.");

            } else {
                //check if the classroom is booked or not
                Boolean isReserved = isClassroomAvailable(scheduleRequest.getClassroomId(), scheduleRequest.getDate(), scheduleRequest.getStartTime(), scheduleRequest.getEndTime());
                if (Boolean.FALSE.equals(isReserved)) {
                    errors.add("The classroom is already booked.");
                }
            }
        }

        //check the course
        Boolean instrumentCourseExists = null;
        Boolean theoryCourseExists = null;
        if (scheduleRequest.getCourseType().name().equals("INSTRUMENTCOURSE")) {
            instrumentCourseExists = webClientBuilder.build().get()
                    .uri("http://course-service/api/instrumentcourse/exists/{id}", scheduleRequest.getCourseId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();
            if (Boolean.FALSE.equals(instrumentCourseExists)) {
                errors.add("Instrument course does not exist.");
            }
        } else if (scheduleRequest.getCourseType().name().equals("THEORYCOURSE")) {

            theoryCourseExists = webClientBuilder.build().get()
                    .uri("http://course-service/api/theorycourse/exists/{id}", scheduleRequest.getCourseId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();
            if (Boolean.FALSE.equals(theoryCourseExists)) {
                errors.add("Theory course does not exist.");
            }

        }else{
            errors.add("The course does not exist.");
        }

        // check the teacher
        Boolean teacherExists = webClientBuilder.build().get()
                .uri("http://teacher-service/api/teacher/exists/{id}", scheduleRequest.getTeacherId())
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();

        if (Boolean.FALSE.equals(teacherExists)) {
            errors.add("Teacher does not exist.");
        } else {
            Boolean teacherAvailable = webClientBuilder.build().get()
                    .uri("http://teacher-service/api/teacher/available/{id}", scheduleRequest.getTeacherId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();
            if (Boolean.FALSE.equals(teacherAvailable)) {
                errors.add("Teacher is not available.");
            }else {
                Boolean isTeaching = isTeacherAvailable(scheduleRequest.getTeacherId(), scheduleRequest.getDate(), scheduleRequest.getStartTime(), scheduleRequest.getEndTime());

                if (Boolean.FALSE.equals(isTeaching)) {
                    errors.add("The teacher is currently teaching.");
                }
            }
        }

        if (!errors.isEmpty()) {
            throw new ValidationException("Errors: " + String.join(", ", errors));
        }
        // create and save the schedule
        Schedule schedule = new Schedule(
                scheduleRequest.getTeacherId(),
                scheduleRequest.getCourseId(),
                scheduleRequest.getClassroomId(),
                scheduleRequest.getCourseType(),
                scheduleRequest.getStartTime(),
                scheduleRequest.getEndTime(),
                scheduleRequest.getDate()

        );
        scheduleRepository.save(schedule);
        return schedule;
    }


    public List<ScheduleResponse> getAllSchedules() {
        List<Schedule> schedules = scheduleRepository.findAll();
        return schedules.stream().map(this::mapToScheduleResponse).toList();
    }


    private ScheduleResponse mapToScheduleResponse(Schedule schedule) {
        return new ScheduleResponse(
                schedule.getId(),
                schedule.getTeacherId(),
                schedule.getCourseId(),
                schedule.getClassroomId(),
                schedule.getCourseType(),
                schedule.getStartTime(),
                schedule.getEndTime(),
                schedule.getDate()
        );

    }

    public void updateSchedule(UUID id, ScheduleRequest scheduleRequest) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found with id: " + id));

        List<String> errors = new ArrayList<>();

        UUID classroomId = scheduleRequest.getCourseId();
        UUID teacherId = scheduleRequest.getTeacherId();
        UUID courseId = scheduleRequest.getCourseId();
        CourseType courseType = scheduleRequest.getCourseType();
        LocalTime startTime = scheduleRequest.getStartTime();
        LocalTime endTime = scheduleRequest.getEndTime();
        LocalDate date = scheduleRequest.getDate();

        //check the classroom
        Boolean classroomExists = webClientBuilder.build().get()
                .uri("http://classroom-service/api/classroom/exists/{id}", scheduleRequest.getClassroomId())
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();

        if (Boolean.FALSE.equals(classroomExists)) {
            errors.add("Classroom does not exist.");
        } else {
            // Check classroom availability
            Boolean classroomAvailable = webClientBuilder.build().get()
                    .uri("http://classroom-service/api/classroom/available/{id}", scheduleRequest.getClassroomId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();

            if (Boolean.FALSE.equals(classroomAvailable)) {
                errors.add("Classroom is not available.");

            } else {
                //check if the classroom is booked or not
                Boolean isReserved = isClassroomAvailableForUpdate(schedule.getId(), scheduleRequest.getClassroomId(), scheduleRequest.getDate(), scheduleRequest.getStartTime(), scheduleRequest.getEndTime());
                if (Boolean.FALSE.equals(isReserved)) {
                    errors.add("The classroom is already booked.");
                }
            }
        }

        //check the course
        Boolean instrumentCourseExists = null;
        Boolean theoryCourseExists = null;
        if (scheduleRequest.getCourseType().name().equals("INSTRUMENTCOURSE")) {
            instrumentCourseExists = webClientBuilder.build().get()
                    .uri("http://course-service/api/instrumentcourse/exists/{id}", scheduleRequest.getCourseId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();
            if (Boolean.FALSE.equals(instrumentCourseExists)) {
                errors.add("Instrument course does not exist.");
            }
        } else if (scheduleRequest.getCourseType().name().equals("THEORYCOURSE")) {

            theoryCourseExists = webClientBuilder.build().get()
                    .uri("http://course-service/api/theorycourse/exists/{id}", scheduleRequest.getCourseId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();
            if (Boolean.FALSE.equals(theoryCourseExists)) {
                errors.add("Theory course does not exist.");
            }

        }else{
            errors.add("The course does not exist.");
        }

        // check the teacher
        Boolean teacherExists = webClientBuilder.build().get()
                .uri("http://teacher-service/api/teacher/exists/{id}", scheduleRequest.getTeacherId())
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();

        if (Boolean.FALSE.equals(teacherExists)) {
            errors.add("Teacher does not exist.");
        } else {
            Boolean teacherAvailable = webClientBuilder.build().get()
                    .uri("http://teacher-service/api/teacher/available/{id}", scheduleRequest.getTeacherId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();
            if (Boolean.FALSE.equals(teacherAvailable)) {
                errors.add("Teacher is not available.");
            }else {
                Boolean isTeaching = isTeacherAvailableForUpdate(schedule.getId(), scheduleRequest.getTeacherId(), scheduleRequest.getDate(), scheduleRequest.getStartTime(), scheduleRequest.getEndTime());

                if (Boolean.FALSE.equals(isTeaching)) {
                    errors.add("The teacher is currently teaching.");
                }
            }
        }

        if (!errors.isEmpty()) {
            throw new ValidationException("Errors: " + String.join(", ", errors));
        }

        schedule.setTeacherId(scheduleRequest.getTeacherId());
        schedule.setCourseId(scheduleRequest.getCourseId());
        schedule.setCourseType(scheduleRequest.getCourseType());
        schedule.setStartTime(scheduleRequest.getStartTime());
        schedule.setEndTime(scheduleRequest.getEndTime());
        schedule.setDate(scheduleRequest.getDate());
        scheduleRepository.save(schedule);
    }

    public void deleteSchedule(UUID id) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found with id: " + id));
        scheduleRepository.delete(schedule);
    }

    public boolean doesScheduleExist(UUID id) {
        return scheduleRepository.existsById(id);
    }

    public boolean isClassroomAvailable(UUID classroomId, LocalDate date, LocalTime startTime, LocalTime endTime) {
        List<Schedule> schedules = scheduleRepository.findByClassroomIdAndDate(classroomId, date);

        for (Schedule schedule : schedules) {

            if ((startTime.isBefore(schedule.getEndTime()) && endTime.isAfter(schedule.getStartTime()))
                    || startTime.equals(schedule.getStartTime()) && endTime.equals(schedule.getEndTime())) {
                return false;
            }
        }
        return true;
    }

    public boolean isClassroomAvailableForUpdate(UUID scheduleId, UUID classroomId, LocalDate date, LocalTime startTime, LocalTime endTime) {
        List<Schedule> schedules = scheduleRepository.findByClassroomIdAndDate(classroomId, date);

        for (Schedule schedule : schedules) {

            if (schedule.getId().equals(scheduleId)) {
                continue;
            }

            if ((startTime.isBefore(schedule.getEndTime()) && endTime.isAfter(schedule.getStartTime()))
                    || startTime.equals(schedule.getStartTime()) && endTime.equals(schedule.getEndTime())) {
                return false;
            }
        }
        return true;
    }

    public boolean isTeacherAvailable(UUID teacherId, LocalDate date, LocalTime startTime, LocalTime endTime) {
        List<Schedule> schedules = scheduleRepository.findByTeacherIdAndDate(teacherId, date);

        for (Schedule schedule : schedules) {

            if ((startTime.isBefore(schedule.getEndTime()) && endTime.isAfter(schedule.getStartTime()))
                    || startTime.equals(schedule.getStartTime()) && endTime.equals(schedule.getEndTime())) {
                return false;
            }
        }
        return true;
    }

    public boolean isTeacherAvailableForUpdate(UUID scheduleId, UUID teacherId, LocalDate date, LocalTime startTime, LocalTime endTime) {
        List<Schedule> schedules = scheduleRepository.findByTeacherIdAndDate(teacherId, date);

        for (Schedule schedule : schedules) {

            if (schedule.getId().equals(scheduleId)) {
                continue;
            }

            if ((startTime.isBefore(schedule.getEndTime()) && endTime.isAfter(schedule.getStartTime()))
                    || startTime.equals(schedule.getStartTime()) && endTime.equals(schedule.getEndTime())) {
                return false;
            }
        }
        return true;
    }

}
