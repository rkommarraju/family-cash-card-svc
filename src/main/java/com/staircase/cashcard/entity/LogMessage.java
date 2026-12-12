package com.staircase.cashcard.entity;

import org.springframework.boot.logging.LogLevel;

import java.util.UUID;

/**
 * This record will be used to format the service logs
 *
 * @param path
 * @param class_name
 * @param method_name
 * @param error_response
 * @param log_message
 * @param logLevel
 */
public record LogMessage(
        UUID uuid,
        String path,
        String class_name,
        String method_name,
        ErrorResponse error_response,
        String log_message,
        LogLevel logLevel
) {
}

