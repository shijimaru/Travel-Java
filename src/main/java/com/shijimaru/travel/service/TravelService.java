package com.shijimaru.travel.service;

import com.shijimaru.travel.dto.TripResponse;
import com.shijimaru.travel.exception.TripNotFoundException;
import com.shijimaru.travel.persistence.entity.TripEntity;
import com.shijimaru.travel.persistence.repository.TripRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TravelService {
    private final TripRepository tripRepository;

    public TravelService(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    private TripResponse toResponse(TripEntity trip){
        return new TripResponse(
                trip.getId(),
                trip.getTitle(),
                trip.getFromCity(),
                trip.getToCity(),
                trip.getStartDate(),
                trip.getEndDate()
        );
    }

    public TripResponse createTrip(String title, String fromCity, String toCity, String startDate, String endDate){
        TripEntity entity = new TripEntity(title, fromCity, toCity, startDate, endDate);
        TripEntity saved = tripRepository.save(entity);
        return toResponse(saved);
    }

    public TripResponse getTrip(Long id) {
        TripEntity entity = tripRepository.findById(id)
                .orElseThrow(() -> new TripNotFoundException(id));
        return toResponse(entity);
    }

    public List<TripResponse> listTrips(){
        return tripRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public TripResponse updateTrip(Long id, String title, String fromCity, String toCity, String startDate, String endDate){
        TripEntity entity = tripRepository.findById(id)
                .orElseThrow(() -> new TripNotFoundException(id));

        entity.setTitle(title);
        entity.setFromCity(fromCity);
        entity.setToCity(toCity);
        entity.setStartDate(startDate);
        entity.setEndDate(endDate);

        TripEntity saved = tripRepository.save(entity);
        return toResponse(saved);
    }

    public void deleteTrip(Long id){
        if (!tripRepository.existsById(id)) {
            throw new TripNotFoundException(id);
        }
        tripRepository.deleteById(id);
    }
}
