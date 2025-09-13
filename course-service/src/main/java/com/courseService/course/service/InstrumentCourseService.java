package com.courseService.course.service;

import com.courseService.course.dao.InstrumentCourseRepository;
import com.courseService.course.dto.InstrumentCourseRequest;
import com.courseService.course.dto.InstrumentCourseResponse;
import com.courseService.course.dto.TheoryCourseResponse;
import com.courseService.course.entities.InstrumentCourse;
import com.courseService.course.entities.TheoryCourse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class InstrumentCourseService {

    private final InstrumentCourseRepository instrumentCourseRepository;

    public InstrumentCourseService(InstrumentCourseRepository instrumentCourseRepository) {
        this.instrumentCourseRepository = instrumentCourseRepository;
    }

    public InstrumentCourse addInstrumentCourse(InstrumentCourseRequest instrumentCourseRequest) {
        InstrumentCourse instrumentCourse = new InstrumentCourse(
                instrumentCourseRequest.getName(),
                instrumentCourseRequest.getInstrument(),
                instrumentCourseRequest.getMaxStudents(),
                instrumentCourseRequest.getPrice()
        );
        instrumentCourseRepository.save(instrumentCourse);
        return instrumentCourse;
    }

    public List<InstrumentCourseResponse> getAllInstrumentCourses() {
        List<InstrumentCourse> instrumentCourses = instrumentCourseRepository.findAll();
        return instrumentCourses.stream().map(this::mapToInstrumentCourseResponse).toList();
    }

    private InstrumentCourseResponse mapToInstrumentCourseResponse(InstrumentCourse instrumentCourse) {
        return new InstrumentCourseResponse(
                instrumentCourse.getId(),
                instrumentCourse.getName(),
                instrumentCourse.getInstrument(),
                instrumentCourse.getMaxStudents(),
                instrumentCourse.getPrice()
        );
    }

    public void updateInstrumentCourse(UUID id, InstrumentCourseRequest instrumentCourseRequest) {
        InstrumentCourse instrumentCourse = instrumentCourseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instrument course not found with id: " + id));

        instrumentCourse.setName(instrumentCourseRequest.getName());
        instrumentCourse.setInstrument(instrumentCourseRequest.getInstrument());
        instrumentCourse.setMaxStudents(instrumentCourseRequest.getMaxStudents());
        instrumentCourse.setPrice(instrumentCourseRequest.getPrice());

        instrumentCourseRepository.save(instrumentCourse);
    }

    public void deleteInstrumentCourse(UUID id) {
        InstrumentCourse instrumentCourse = instrumentCourseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instrument course not found with id: " + id));
        instrumentCourseRepository.delete(instrumentCourse);
    }

    public boolean doesInstrumentCourseExist(UUID id) {
        return instrumentCourseRepository.existsById(id);
    }

    public double instrumentCoursePrice(UUID id) {
        InstrumentCourse instrumentCourse = instrumentCourseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instrument course not found with id: " + id));
        return instrumentCourse.getPrice();
    }

    public InstrumentCourseResponse getInstrumentCourseById(UUID id) {
        InstrumentCourse instrumentCourse = instrumentCourseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instrument course not found with id: " + id));

        return mapToInstrumentCourseResponse(instrumentCourse);
    }
}
