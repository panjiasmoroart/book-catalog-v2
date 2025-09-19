package com.panjiasmoro.catalog.dto;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

// JSON Payload di Postman (pakai snake_case)
// birthPlace -> birth_place
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record AuthorCreateRequestDTO(
        String name,
        String birthPlace,
        Long birthDate, // yyyy/MM/dd
        String description) {
}
