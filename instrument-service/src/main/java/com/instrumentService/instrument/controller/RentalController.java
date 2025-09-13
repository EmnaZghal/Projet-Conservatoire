package com.instrumentService.instrument.controller;


import com.instrumentService.instrument.dto.RentalRequest;
import com.instrumentService.instrument.dto.RentalResponse;
import com.instrumentService.instrument.entities.Rental;
import com.instrumentService.instrument.service.RentalService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/rental")
public class RentalController {

    private final RentalService rentalService;


    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;

    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Rental addRental(@RequestBody RentalRequest rentalRequest) {
            return rentalService.addRental(rentalRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<RentalResponse> getAllRentals(){
        return rentalService.getAllRentals();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateRental(@PathVariable UUID id, @RequestBody RentalRequest rentalRequest) {
        rentalService.updateRental(id, rentalRequest);
    }

    @PutMapping("/accept/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void acceptRental(@PathVariable UUID id) {
        rentalService.acceptRental(id);
    }

    @PutMapping("/reject/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void rejectRental(@PathVariable UUID id) {
        rentalService.rejectRental(id);
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRental(@PathVariable UUID id){

        rentalService.deleteRental(id);
    }


}
