package com.classroomService.classroom.service;


import com.classroomService.classroom.dao.ClassroomRepository;
import com.classroomService.classroom.dto.ClassroomRequest;
import com.classroomService.classroom.dto.ClassroomResponse;
import com.classroomService.classroom.entities.Classroom;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ClassroomService {

    private final ClassroomRepository classroomRepository;

    public ClassroomService(ClassroomRepository classroomRepository) {
        this.classroomRepository = classroomRepository;
    }

    public Classroom addClassroom(ClassroomRequest classroomRequest) {
        Classroom classroom = new Classroom(
                classroomRequest.getName(),
                classroomRequest.getCapacity(),
                classroomRequest.getAvailable()
        );
        classroomRepository.save(classroom);

        return classroom;

    }

    public List<ClassroomResponse> getAllClassrooms() {
        List<Classroom> classrooms = classroomRepository.findAll();
        return classrooms.stream().map(this::mapToClassroomResponse).toList();
    }

    private ClassroomResponse mapToClassroomResponse(Classroom classroom) {
        return new ClassroomResponse(
                classroom.getId(),
                classroom.getName(),
                classroom.getCapacity(),
                classroom.getAvailable()
        );
    }

    public void updateClassroom(UUID id, ClassroomRequest classroomRequest) {
        Classroom classroom = classroomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Classroom not found with id: " + id));
        classroom.setName(classroomRequest.getName());
        classroom.setCapacity(classroomRequest.getCapacity());
        classroom.setAvailable(classroomRequest.getAvailable());

        classroomRepository.save(classroom);
    }

    public void deleteClassroom(UUID id) {
        Classroom classroom = classroomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Classroom not found with id: " + id));
        classroomRepository.delete(classroom);
    }

    public boolean doesClassroomExist(UUID id) {
        return classroomRepository.existsById(id);
    }

    public boolean doesClassroomIsAvailable(UUID id) {
        Classroom classroom = classroomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Classroom not found with id: " + id));
        return classroom.getAvailable();  
    }
}
