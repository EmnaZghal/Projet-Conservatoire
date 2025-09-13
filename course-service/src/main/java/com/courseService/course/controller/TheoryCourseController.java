package com.courseService.course.controller;

import com.courseService.course.dto.TheoryCourseRequest;
import com.courseService.course.dto.TheoryCourseResponse;
import com.courseService.course.entities.TheoryCourse;
import com.courseService.course.service.TheoryCourseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/theorycourse")
public class TheoryCourseController {

    private final TheoryCourseService theoryCourseService;

    public TheoryCourseController(TheoryCourseService theoryCourseService) {
        this.theoryCourseService = theoryCourseService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TheoryCourse addTheoryCourse(@Valid @RequestBody TheoryCourseRequest theoryCourseRequest){
        return theoryCourseService.addTheoryCourse(theoryCourseRequest);
    }

    @GetMapping("/{id}")
    public TheoryCourseResponse getCourseById(@PathVariable UUID id) {
        return theoryCourseService.getTheoryCourseById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<TheoryCourseResponse> getAllTheoryCourses() {
        return theoryCourseService.getAllTheoryCourses();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateTheoryCourse(@PathVariable UUID id, @Valid @RequestBody TheoryCourseRequest theoryCourseRequest) {
        theoryCourseService.updateTheoryCourse(id, theoryCourseRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTheoryCourse(@PathVariable UUID id){
        theoryCourseService.deleteTheoryCourse(id);
    }

    @GetMapping("/exists/{id}")
    @ResponseStatus(HttpStatus.OK)
    public boolean doesTheoryCourseExist(@PathVariable UUID id) {
        return theoryCourseService.doesTheoryCourseExist(id);
    }

    @GetMapping("/active/{id}")
    @ResponseStatus(HttpStatus.OK)
    public boolean doesTheoryCourseActive(@PathVariable UUID id) {
        return theoryCourseService.doesTheoryCourseActive(id);
    }

    @GetMapping("/price/{id}")
    @ResponseStatus(HttpStatus.OK)
    public double getTheoryCoursePrice(@PathVariable UUID id) {
        return theoryCourseService.theoryCoursePrice(id);
    }
}
