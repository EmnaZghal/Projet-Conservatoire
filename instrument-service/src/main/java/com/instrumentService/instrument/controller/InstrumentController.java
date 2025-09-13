package com.instrumentService.instrument.controller;

import com.instrumentService.instrument.dto.InstrumentRequest;
import com.instrumentService.instrument.dto.InstrumentResponse;
import com.instrumentService.instrument.entities.Instrument;
import com.instrumentService.instrument.service.InstrumentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/instrument")
public class InstrumentController {

    private final InstrumentService instrumentService;

    public InstrumentController(InstrumentService instrumentService) {
        this.instrumentService = instrumentService;
    }
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public InstrumentResponse getInstrumentById(@PathVariable UUID id) {
        return instrumentService.getInstrumentById(id);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Instrument addInstrument(@RequestBody InstrumentRequest instrumentRequest) {
        return instrumentService.addInstrument(instrumentRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<InstrumentResponse> getAllInstruments() {
        return instrumentService.getAllInstruments();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateInstrument(@PathVariable UUID id, @RequestBody InstrumentRequest instrumentRequest) {
        instrumentService.updateInstrument(id, instrumentRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteInstrument(@PathVariable UUID id) {
        instrumentService.deleteInstrument(id);
    }

    @GetMapping("/exists/{id}")
    @ResponseStatus(HttpStatus.OK)
    public boolean doesInstrumentExist(@PathVariable UUID id) {
        return instrumentService.doesInstrumentExist(id);
    }




}
