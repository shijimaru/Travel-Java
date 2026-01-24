package com.shijimaru.travel.service;

import com.shijimaru.travel.domain.Trip;
import com.shijimaru.travel.dto.TripResponse;
import com.shijimaru.travel.exception.TripNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TravelService {
    private final ConcurrentHashMap<Long, Trip> trips = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    private TripResponse toResponse(Trip trip){
        return new TripResponse(
                trip.id(),
                trip.title(),
                trip.fromCity(),
                trip.toCity(),
                trip.startDate(),
                trip.endDate()
        );
    }

    public TripResponse createTrip(String title, String fromCity, String toCity, String startDate, String endDate){
        long id = seq.incrementAndGet();
        Trip trip = new Trip(id, title, fromCity, toCity, startDate, endDate);
        trips.put(id, trip);
        return toResponse(trip);
    }

    public TripResponse getTrip(Long id){
        Trip trip = trips.get(id);
        if (trip == null) throw new TripNotFoundException(id);

        return toResponse(trip);
    }

    public List<TripResponse> listTrips(){
        return trips.values().stream()
                .map(this::toResponse)
                .toList();
    }

    public TripResponse updateTrip(Long id, String title, String fromCity, String toCity, String startDate, String endDate){
        Trip trip = trips.get(id);
        if (trip == null) throw new TripNotFoundException(id);
        Trip updatedTrip = new Trip(id, title, fromCity, toCity, startDate,endDate);
        trips.put(id, updatedTrip);
        return toResponse(updatedTrip);
    }

    public void deleteTrip(Long id){
        Trip deleteTrip = trips.get(id);
        if (deleteTrip == null) throw new TripNotFoundException(id);
        trips.remove(id);
    }
}
