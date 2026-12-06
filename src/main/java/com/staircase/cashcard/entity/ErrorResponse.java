package com.staircase.cashcard.entity;

import java.time.Instant;
import java.util.UUID;

/**
 * This will be used for formatting the exceptions
 * @param uuid
 * @param message
 * @param status_code
 * @param timestamp
 */
public record ErrorResponse(
        UUID uuid,
        String message,
        String status_code,
        Instant timestamp
) {}
