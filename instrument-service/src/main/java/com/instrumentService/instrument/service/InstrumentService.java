package com.instrumentService.instrument.service;


import com.instrumentService.instrument.dao.InstrumentRepository;
import com.instrumentService.instrument.dto.InstrumentRequest;
import com.instrumentService.instrument.dto.InstrumentResponse;
import com.instrumentService.instrument.entities.Instrument;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class InstrumentService {

    private final InstrumentRepository instrumentRepository;

    public InstrumentService(InstrumentRepository instrumentRepository) {
        this.instrumentRepository = instrumentRepository;
    }

    public Instrument addInstrument(InstrumentRequest instrumentRequest){
        Instrument instrument = new Instrument(
                instrumentRequest.getName(),
                instrumentRequest.getType(),
                instrumentRequest.getBrand(),
                instrumentRequest.getIs_available());
        instrumentRepository.save(instrument);
        return instrument;

    }

    public List <InstrumentResponse> getAllInstruments(){
        List<Instrument> instruments = instrumentRepository.findAll();
        return instruments.stream().map(this::mapToInstrumentResponse).toList();
    }


    private InstrumentResponse mapToInstrumentResponse(Instrument instrument){
        return new InstrumentResponse(
                instrument.getId(),
                instrument.getName(),
                instrument.getType(),
                instrument.getBrand(),
                instrument.getIs_available()
        );
    }

    public void updateInstrument(UUID id, InstrumentRequest instrumentRequest) {
        Instrument instrument = instrumentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instrument not found with id: " + id));

        instrument.setName(instrumentRequest.getName());
        instrument.setType(instrumentRequest.getType());
        instrument.setBrand(instrumentRequest.getBrand());
        instrument.setIs_available(instrumentRequest.getIs_available());

        instrumentRepository.save(instrument);
    }

    public void deleteInstrument(UUID id) {
        Instrument instrument = instrumentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instrument not found with id: " + id));
        instrumentRepository.delete(instrument);
    }

    public boolean doesInstrumentExist(UUID id) {
        return instrumentRepository.existsById(id);
    }

    public InstrumentResponse getInstrumentById(UUID id) {
        Instrument instrument = instrumentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instrument not found with id: " + id));
        return mapToInstrumentResponse(instrument);
    }
}
