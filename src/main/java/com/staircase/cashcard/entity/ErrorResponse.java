package com.staircase.cashcard.entity;

import org.springframework.validation.FieldError;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * This will be used for formatting the exceptions
 *
 * @param uuid
 * @param message
 * @param status_code
 * @param timestamp
 */
public record ErrorResponse(
        UUID uuid,
        List<FieldError> errors,
        String message,
        String status_code,
        Instant timestamp
) {
}
