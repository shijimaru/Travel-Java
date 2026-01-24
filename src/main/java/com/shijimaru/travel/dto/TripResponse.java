package com.shijimaru.travel.dto;

public record TripResponse(Long id, String title, String fromCity, String toCity, String startDate, String endDate) { }
