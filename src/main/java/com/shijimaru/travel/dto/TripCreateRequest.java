package com.shijimaru.travel.dto;

import jakarta.validation.constraints.NotBlank;

public record TripCreateRequest(
        @NotBlank String  title,
        @NotBlank String fromCity,
        @NotBlank String toCity,
        @NotBlank String startDate,
        @NotBlank String endDate) { }
