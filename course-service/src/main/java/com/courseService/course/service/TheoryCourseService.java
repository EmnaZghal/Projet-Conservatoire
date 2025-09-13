package com.courseService.course.service;

import com.courseService.course.dao.TheoryCourseRepository;
import com.courseService.course.dto.TheoryCourseRequest;
import com.courseService.course.dto.TheoryCourseResponse;
import com.courseService.course.entities.TheoryCourse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TheoryCourseService {

    private final TheoryCourseRepository theoryCourseRepository;

    public TheoryCourseService(TheoryCourseRepository theoryCourseRepository) {
        this.theoryCourseRepository = theoryCourseRepository;
    }

    public TheoryCourse addTheoryCourse(TheoryCourseRequest theoryCourseRequest){
        TheoryCourse theoryCourse = new TheoryCourse(
                theoryCourseRequest.getName(),
                theoryCourseRequest.getMaxStudents(),
                theoryCourseRequest.getPrice(),
                theoryCourseRequest.getDescription(),
                theoryCourseRequest.getActive()
        );
        theoryCourseRepository.save(theoryCourse);
        return theoryCourse;
    }
    public List<TheoryCourseResponse> getAllTheoryCourses(){
        List<TheoryCourse> theoryCourses = theoryCourseRepository.findAll();
        return theoryCourses.stream().map(this::mapToTheoryCourseResponse).toList();
    }

    private TheoryCourseResponse mapToTheoryCourseResponse(TheoryCourse theoryCourse){
        return new TheoryCourseResponse(
                theoryCourse.getId(),
                theoryCourse.getName(),
                theoryCourse.getMaxStudents(),
                theoryCourse.getPrice(),
                theoryCourse.getDescription(),
                theoryCourse.getActive()
        );
    }

    public void updateTheoryCourse(UUID id, TheoryCourseRequest theoryCourseRequest) {
        TheoryCourse theoryCourse = theoryCourseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theory course not found with id: " + id));

        theoryCourse.setName(theoryCourseRequest.getName());
        theoryCourse.setMaxStudents(theoryCourseRequest.getMaxStudents());
        theoryCourse.setPrice(theoryCourseRequest.getPrice());
        theoryCourse.setDescription(theoryCourseRequest.getDescription());
        theoryCourse.setActive(theoryCourseRequest.getActive());

        theoryCourseRepository.save(theoryCourse);
    }

    public void deleteTheoryCourse(UUID id) {
        TheoryCourse theoryCourse = theoryCourseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theory course not found with id: " + id));
        theoryCourseRepository.delete(theoryCourse);
    }

    public boolean doesTheoryCourseExist(UUID id) {
        return theoryCourseRepository.existsById(id);
    }

    public boolean doesTheoryCourseActive(UUID id) {
        TheoryCourse theoryCourse = theoryCourseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theory course not found with id: " + id));
        return theoryCourse.getActive();
    }

    public double theoryCoursePrice(UUID id) {
        TheoryCourse theoryCourse = theoryCourseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theory course not found with id: " + id));
        return theoryCourse.getPrice();
    }

    public TheoryCourseResponse getTheoryCourseById(UUID id) {
        TheoryCourse theoryCourse = theoryCourseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theory course not found with id: " + id));

        return mapToTheoryCourseResponse(theoryCourse);
    }
}
