package com.shijimaru.travel.exception;

public class TripNotFoundException extends RuntimeException {
    public TripNotFoundException(Long id){
        super("Trip not found: id=" + id);
    }
}
