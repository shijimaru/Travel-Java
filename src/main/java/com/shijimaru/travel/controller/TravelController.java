package com.shijimaru.travel.controller;

import com.shijimaru.travel.dto.*;
import com.shijimaru.travel.service.TravelService;
import jakarta.validation.Valid;
import org.apache.logging.log4j.internal.annotation.SuppressFBWarnings;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@Validated
public class TravelController {

    @SuppressFBWarnings(value = "EI_EXPOSE_REP2", justification = "Spring DI: dependency managed by container")

    private final TravelService travelService;

    public TravelController(TravelService travelService) {
        this.travelService = travelService;
    }

    @PostMapping("/trips")
    public TripResponse tripCreateRequest(@Valid @RequestBody TripCreateRequest req){
        return travelService.createTrip(req.title(), req.fromCity(), req.toCity(), req.startDate(), req.endDate());
    }

    @GetMapping("/trips/{id}")
    public TripResponse tripResponse(@PathVariable Long id){
        return travelService.getTrip(id);
    }

    @GetMapping("/trips")
    public List<TripResponse> tripsResponse(){
        return travelService.listTrips();
    }

    @PutMapping("/trips/{id}")
    public TripResponse tripUpdateRequest(
            @PathVariable Long id,
            @RequestBody @Valid TripUpdateRequest req
    ){
        return travelService.updateTrip(id, req.title(), req.fromCity(), req.toCity(), req.startDate(), req.endDate());
    }

    @DeleteMapping("/trips/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void tripDeleteRequest(@PathVariable Long id){
        travelService.deleteTrip(id);
    }
}
