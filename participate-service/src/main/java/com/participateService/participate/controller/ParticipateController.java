package com.participateService.participate.controller;


import com.participateService.participate.dto.ParticipateRequest;
import com.participateService.participate.dto.ParticipateResponse;
import com.participateService.participate.entities.Participate;
import com.participateService.participate.service.ParticipateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/participate")
public class ParticipateController {

    private final ParticipateService participateService;

    public ParticipateController(ParticipateService participateService) {
        this.participateService = participateService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Participate createParticipate(@Valid @RequestBody ParticipateRequest participateRequest) {
        return participateService.addParticipate(participateRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ParticipateResponse> getAllParticipates() {
        return participateService.getAllParticipates();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateParticipate(@PathVariable UUID id, @Valid @RequestBody ParticipateRequest participateRequest) {
        participateService.updateParticipate(id, participateRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteParticipate(@PathVariable UUID id) {
        participateService.deleteParticipate(id);
    }
}
