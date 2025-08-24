package com.sanawulai.tasktrackerapp.domain.entities.dto;

public record ErrorResponse(
        int status,
        String message,
        String details
) {
}
