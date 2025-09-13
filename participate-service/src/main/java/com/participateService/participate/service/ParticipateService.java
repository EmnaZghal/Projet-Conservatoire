package com.participateService.participate.service;

import com.participateService.participate.dao.ParticipateRepository;
import com.participateService.participate.dto.ParticipateRequest;
import com.participateService.participate.dto.ParticipateResponse;
import com.participateService.participate.entities.Participate;
import com.participateService.participate.exception.ValidationException;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ParticipateService {

    private final ParticipateRepository participateRepository;
    private final WebClient.Builder webClientBuilder;

    public ParticipateService(ParticipateRepository participateRepository, WebClient.Builder webClientBuilder ) {
        this.participateRepository = participateRepository;
        this.webClientBuilder = webClientBuilder;
    }

    public Participate addParticipate(ParticipateRequest participateRequest) {

        List<String> errors = new ArrayList<>();
        Double price = 0.0;
        Double instrumentCoursePrice = 0.0;
        Double theoryCoursePrice = 0.0;

        Boolean studentExists = webClientBuilder.build().get()
                .uri("http://student-service/api/student/exists/{id}", participateRequest.getStudentId())
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();
        if (Boolean.FALSE.equals(studentExists)) {
            errors.add("student does not exists");
        }

        if (participateRequest.getCourseType().name().equals("INSTRUMENTCOURSE")) {
            instrumentCoursePrice = webClientBuilder.build().get()
                    .uri("http://course-service/api/instrumentcourse/price/{id}", participateRequest.getCourseId())
                    .retrieve()
                    .bodyToMono(Double.class)
                    .block();

            if (instrumentCoursePrice == null) {
                errors.add("Instrument course does not exist.");
            }

            price = instrumentCoursePrice;

        } else if (participateRequest.getCourseType().name().equals("THEORYCOURSE")) {

            //check if the course is active
            Boolean theoryCourseIsActive = webClientBuilder.build().get()
                    .uri("http://course-service/api/theorycourse/active/{id}", participateRequest.getCourseId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();

            if (Boolean.TRUE.equals(theoryCourseIsActive)) {

                theoryCoursePrice = webClientBuilder.build().get()
                        .uri("http://course-service/api/theorycourse/price/{id}", participateRequest.getCourseId())
                        .retrieve()
                        .bodyToMono(Double.class)
                        .block();

                if (theoryCoursePrice == null) {
                    errors.add("Theory course does not exist.");
                }
                price = theoryCoursePrice;
            } else {
                errors.add("The inscription is currently inactive.");
            }

        } else {
            errors.add("The course does not exist.");
        }

        if (!errors.isEmpty()) {
            throw new ValidationException("Errors: " + String.join(", ", errors));
        }

        Participate participate = new Participate(
                participateRequest.getStudentId(),
                participateRequest.getCourseId(),
                participateRequest.getCourseType(),
                participateRequest.getStartDate(),
                participateRequest.getDuration(),
                calculatePrice(price, participateRequest.getDuration())
        );
        participateRepository.save(participate);
        return participate;
    }

    public List<ParticipateResponse> getAllParticipates() {
        List<Participate> participates = participateRepository.findAll();
        return participates.stream().map(this::mapToParticipateResponse).toList();
    }

    private ParticipateResponse mapToParticipateResponse(Participate participate) {
        return new ParticipateResponse(
                participate.getId(),
                participate.getStudentId(),
                participate.getCourseId(),
                participate.getCourseType(),
                participate.getStartDate(),
                participate.getDuration(),
                participate.getPrice()
        );
    }

    public void updateParticipate(UUID Iid, ParticipateRequest participateRequest) {
        Participate participate = participateRepository.findById(Iid)
                .orElseThrow(() -> new IllegalArgumentException("Participate not found"));

        List<String> errors = new ArrayList<>();
        Double price = 0.0;
        Double instrumentCoursePrice = 0.0;
        Double theoryCoursePrice = 0.0;

        Boolean studentExists = webClientBuilder.build().get()
                .uri("http://student-service/api/student/exists/{id}", participateRequest.getStudentId())
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();
        if (Boolean.FALSE.equals(studentExists)) {
            errors.add("student does not exists");
        }

        if (participateRequest.getCourseType().name().equals("INSTRUMENTCOURSE")) {
            instrumentCoursePrice = webClientBuilder.build().get()
                    .uri("http://course-service/api/instrumentcourse/price/{id}", participateRequest.getCourseId())
                    .retrieve()
                    .bodyToMono(Double.class)
                    .block();

            if (instrumentCoursePrice == null) {
                errors.add("Instrument course does not exist.");
            }

            price = instrumentCoursePrice;

        } else if (participateRequest.getCourseType().name().equals("THEORYCOURSE")) {

            //check if the course is active
            Boolean theoryCourseIsActive = webClientBuilder.build().get()
                    .uri("http://course-service/api/theorycourse/active/{id}", participateRequest.getCourseId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();

            if (Boolean.TRUE.equals(theoryCourseIsActive)) {

                theoryCoursePrice = webClientBuilder.build().get()
                        .uri("http://course-service/api/theorycourse/price/{id}", participateRequest.getCourseId())
                        .retrieve()
                        .bodyToMono(Double.class)
                        .block();

                if (theoryCoursePrice == null) {
                    errors.add("Theory course does not exist.");
                }
                price = theoryCoursePrice;
            } else {
                errors.add("The inscription is currently inactive.");
            }

        } else {
            errors.add("The course does not exist.");
        }

        if (!errors.isEmpty()) {
            throw new ValidationException("Errors: " + String.join(", ", errors));
        }
        participate.setStudentId(participateRequest.getStudentId());
        participate.setCourseId(participateRequest.getCourseId());
        participate.setCourseType(participateRequest.getCourseType());
        participate.setStartDate(participateRequest.getStartDate());
        participate.setDuration(participateRequest.getDuration());
        participate.setPrice(calculatePrice(price, participateRequest.getDuration()));
        participateRepository.save(participate);
    }
    public Double calculatePrice(Double price, Integer duration) {
        return Math.round(price * duration * 1000.0) / 1000.0;
    }

    public void deleteParticipate(UUID Iid) {
        Participate participate = participateRepository.findById(Iid)
                .orElseThrow(() -> new IllegalArgumentException("Participate not found"));
        participateRepository.deleteById(Iid);
    }
}


