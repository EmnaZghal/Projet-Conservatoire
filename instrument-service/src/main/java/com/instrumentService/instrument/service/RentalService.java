package com.instrumentService.instrument.service;

import com.instrumentService.instrument.dao.InstrumentRepository;
import com.instrumentService.instrument.dao.RentalsRepository;
import com.instrumentService.instrument.dto.RentalRequest;
import com.instrumentService.instrument.dto.RentalResponse;
import com.instrumentService.instrument.entities.Instrument;
import com.instrumentService.instrument.entities.Rental;
import com.instrumentService.instrument.exception.ValidationException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static com.instrumentService.instrument.enums.Status.*;

@Service
public class RentalService {

    private final RentalsRepository rentalsRepository;
    private final InstrumentRepository instrumentRepository;
    private final WebClient.Builder webClientBuilder;

    public RentalService(RentalsRepository rentalsRepository, InstrumentRepository instrumentRepository, WebClient.Builder webClientBuilder) {
        this.rentalsRepository = rentalsRepository;
        this.instrumentRepository = instrumentRepository;
        this.webClientBuilder = webClientBuilder;
    }


    public Rental addRental(RentalRequest rentalRequest) {

        List<String> errors = new ArrayList<>();
        UUID instrumentId = rentalRequest.getInstrumentId();

        Instrument instrument = instrumentRepository.findById(instrumentId)
                .orElseThrow(() -> new IllegalArgumentException("Instrument dose not exist"));

        if (!instrument.getIs_available()) {
            throw new IllegalStateException("Instrument with ID " + instrumentId + " is not available for rental");
        }

        if (rentalRequest.getUserType().name().equals("STUDENT")) {


            Boolean studentExists = webClientBuilder.build().get()
                    .uri("http://student-service/api/student/exists/{id}", rentalRequest.getUserId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();
            if (Boolean.FALSE.equals(studentExists)) {
                errors.add("Student does not exist.");
            }

        } else if (rentalRequest.getUserType().name().equals("TEACHER")) {
            // check the teacher
            Boolean teacherExists = webClientBuilder.build().get()
                    .uri("http://teacher-service/api/teacher/exists/{id}", rentalRequest.getUserId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();

            if (Boolean.FALSE.equals(teacherExists)) {
                errors.add("Teacher does not exist.");
            }

        } else {
            errors.add("User does not exist.");
        }

        Boolean isInstrumentAvailable = isInstrumentAvailable(rentalRequest.getInstrumentId(), rentalRequest.getDate(), rentalRequest.getStartTime(), rentalRequest.getEndTime());
        if (Boolean.FALSE.equals(isInstrumentAvailable)) {
            errors.add("The instrument with ID " + instrumentId + " is currently rented");
        }
        if (!errors.isEmpty()) {
            throw new ValidationException("Errors: " + String.join(", ", errors));
        }
        Rental rental = new Rental(
                rentalRequest.getUserId(),
                rentalRequest.getUserType(),
                rentalRequest.getInstrumentId(),
                rentalRequest.getStartTime(),
                rentalRequest.getEndTime(),
                rentalRequest.getDate(),
                PENDING
        );
        rentalsRepository.save(rental);
        return rental;
    }

    public List<RentalResponse> getAllRentals() {
        List<Rental> rentals = rentalsRepository.findAll();
        return rentals.stream().map(this::mapToRentalResponse).toList();
    }

    private RentalResponse mapToRentalResponse(Rental rental) {
        return new RentalResponse(
                rental.getId(),
                rental.getUserId(),
                rental.getUserType(),
                rental.getInstrumentId(),
                rental.getStartTime(),
                rental.getEndTime(),
                rental.getDate(),
                rental.getStatus()
        );
    }

    public void updateRental(UUID id, RentalRequest rentalRequest) {

        Rental rental = rentalsRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rental dose not exist"));

        List<String> errors = new ArrayList<>();

        UUID instrumentId = rentalRequest.getInstrumentId();

        Instrument instrument = instrumentRepository.findById(instrumentId)
                .orElseThrow(() -> new IllegalArgumentException("Instrument dose not exist"));

        if (!instrument.getIs_available()) {
            throw new IllegalStateException("Instrument with ID " + instrumentId + " is not available for rental");
        }

        if (rentalRequest.getUserType().name().equals("STUDENT")) {


            Boolean studentExists = webClientBuilder.build().get()
                    .uri("http://student-service/api/student/exists/{id}", rentalRequest.getUserId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();
            if (Boolean.FALSE.equals(studentExists)) {
                errors.add("Student does not exist.");
            }

        } else if (rentalRequest.getUserType().name().equals("TEACHER")) {
            // check the teacher
            Boolean teacherExists = webClientBuilder.build().get()
                    .uri("http://teacher-service/api/teacher/exists/{id}", rentalRequest.getUserId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();

            if (Boolean.FALSE.equals(teacherExists)) {
                errors.add("Teacher does not exist.");
            }

        } else {
            errors.add("User does not exist.");
        }

        Boolean isInstrumentAvailable = isInstrumentAvailableForUpdate(id, rentalRequest.getInstrumentId(), rentalRequest.getDate(), rentalRequest.getStartTime(), rentalRequest.getEndTime());
        if (Boolean.FALSE.equals(isInstrumentAvailable)) {
            errors.add("The instrument with ID " + instrumentId + " is currently rented");
        }
        if (!errors.isEmpty()) {
            throw new ValidationException("Errors: " + String.join(", ", errors));
        }
        rental.setUserId(rentalRequest.getUserId());
        rental.setUserType(rentalRequest.getUserType());
        rental.setInstrumentId(instrumentId);
        rental.setStartTime(rentalRequest.getStartTime());
        rental.setEndTime(rentalRequest.getEndTime());
        rental.setDate(rentalRequest.getDate());
        rentalsRepository.save(rental);

    }
    public void deleteRental(UUID id) {
        Rental rental = rentalsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rental not found with id: " + id));
        rentalsRepository.delete(rental);

    }

    public void acceptRental(UUID id) {
        Rental rental = rentalsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rental not found with id: " + id));
        rental.setStatus(APPROVED);
        rentalsRepository.save(rental);
    }

    public void rejectRental(UUID id) {
        Rental rental = rentalsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rental not found with id: " + id));
        rental.setStatus(REJECTED);
        rentalsRepository.save(rental);
    }

    public Boolean isInstrumentAvailable(UUID instrumentId, LocalDate date, LocalTime startTime, LocalTime endTime) {
        List<Rental> rentals = rentalsRepository.findRentalByInstrumentIdAndDate(instrumentId, date);

        for(Rental rental : rentals) {
            if ((startTime.isBefore(rental.getEndTime()) && endTime.isAfter(rental.getStartTime()))
                    || startTime.equals(rental.getStartTime()) && endTime.equals(rental.getEndTime())) {
                return false;
            }
        }
        return true;
    }

    public Boolean isInstrumentAvailableForUpdate(UUID id, UUID instrumentId, LocalDate date, LocalTime startTime, LocalTime endTime) {
        List<Rental> rentals = rentalsRepository.findRentalByInstrumentIdAndDate(instrumentId, date);

        for(Rental rental : rentals) {

            if (rental.getId().equals(id)) {
                continue;
            }
            if ((startTime.isBefore(rental.getEndTime()) && endTime.isAfter(rental.getStartTime()))
                    || startTime.equals(rental.getStartTime()) && endTime.equals(rental.getEndTime())) {
                return false;
            }
        }
        return true;
    }


}
