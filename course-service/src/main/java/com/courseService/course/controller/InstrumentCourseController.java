package com.courseService.course.controller;

import com.courseService.course.dto.InstrumentCourseRequest;
import com.courseService.course.dto.InstrumentCourseResponse;
import com.courseService.course.dto.TheoryCourseResponse;
import com.courseService.course.entities.InstrumentCourse;
import com.courseService.course.service.InstrumentCourseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/instrumentcourse")
public class InstrumentCourseController {

    private final InstrumentCourseService instrumentCourseService;

    public InstrumentCourseController(InstrumentCourseService instrumentCourseService) {
        this.instrumentCourseService = instrumentCourseService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InstrumentCourse addInstrumentCourse(@Valid @RequestBody InstrumentCourseRequest instrumentCourseRequest) {
        return instrumentCourseService.addInstrumentCourse(instrumentCourseRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<InstrumentCourseResponse> getAllInstrumentCourses() {
        return instrumentCourseService.getAllInstrumentCourses();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateInstrumentCourse(@PathVariable UUID id, @Valid @RequestBody InstrumentCourseRequest instrumentCourseRequest) {
        instrumentCourseService.updateInstrumentCourse(id, instrumentCourseRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteInstrumentCourse(@PathVariable UUID id) {
        instrumentCourseService.deleteInstrumentCourse(id);
    }

    @GetMapping("/exists/{id}")
    @ResponseStatus(HttpStatus.OK)
    public boolean doesInstrumentCourseExist(@PathVariable UUID id) {
        return instrumentCourseService.doesInstrumentCourseExist(id);
    }

    @GetMapping("/price/{id}")
    @ResponseStatus(HttpStatus.OK)
    public double getInstrumentCoursePrice(@PathVariable UUID id) {
        return instrumentCourseService.instrumentCoursePrice(id);
    }

    @GetMapping("/{id}")
    public InstrumentCourseResponse getInstrumentCourseById(@PathVariable UUID id) {
        return instrumentCourseService.getInstrumentCourseById(id);
    }
}
