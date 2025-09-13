package com.classroomService.classroom.controller;


import com.classroomService.classroom.dto.ClassroomRequest;
import com.classroomService.classroom.dto.ClassroomResponse;
import com.classroomService.classroom.entities.Classroom;
import com.classroomService.classroom.service.ClassroomService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/classroom")
public class ClassroomController {

    private final ClassroomService classroomService;

    public ClassroomController(ClassroomService classroomService) {
        this.classroomService = classroomService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Classroom addClassroom(@Valid @RequestBody ClassroomRequest classroomRequest) {
        return classroomService.addClassroom(classroomRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ClassroomResponse> getAllClassrooms() {
        return classroomService.getAllClassrooms();
    }
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateClassroom(@PathVariable UUID id, @Valid @RequestBody ClassroomRequest classroomRequest) {
        classroomService.updateClassroom(id, classroomRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteClassroom(@PathVariable UUID id) {

        classroomService.deleteClassroom(id);
    }

    @GetMapping("/exists/{id}")
    @ResponseStatus(HttpStatus.OK)
    public boolean doesClassroomExist(@PathVariable UUID id) {
        return classroomService.doesClassroomExist(id);
    }

    @GetMapping("/available/{id}")
    @ResponseStatus(HttpStatus.OK)
    public boolean doesClassroomIsAvailable(@PathVariable UUID id) {
        return classroomService.doesClassroomIsAvailable(id);
    }

}
