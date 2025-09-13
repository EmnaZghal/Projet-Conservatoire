package com.instrumentService.instrument.dao;

import com.instrumentService.instrument.entities.Rental;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface RentalsRepository extends JpaRepository<Rental, UUID> {

    List<Rental> findRentalByInstrumentIdAndDate(UUID instrumentId, LocalDate date);
}
