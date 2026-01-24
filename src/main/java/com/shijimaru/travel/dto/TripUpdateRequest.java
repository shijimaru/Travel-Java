package com.shijimaru.travel.dto;

import jakarta.validation.constraints.NotBlank;

public record TripUpdateRequest(
        @NotBlank String title,
        @NotBlank String fromCity,
        @NotBlank String toCity,
        @NotBlank String startDate,
        @NotBlank String endDate) { }
