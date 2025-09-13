package com.instrumentService.instrument.dao;

import com.instrumentService.instrument.entities.Instrument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface InstrumentRepository extends JpaRepository<Instrument, UUID> {
}
