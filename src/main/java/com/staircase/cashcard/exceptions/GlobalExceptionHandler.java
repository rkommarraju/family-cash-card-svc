package com.staircase.cashcard.exceptions;

import com.staircase.cashcard.controller.CashCardController;
import com.staircase.cashcard.entity.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.ArrayList;
import java.util.UUID;

@RestControllerAdvice
public class GlobalExceptionHandler {


    private static final Logger logger= LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> reqPropertyValidationHanlder(MethodArgumentNotValidException exception) {

        logger.error(exception.getMessage());
        ErrorResponse errorResponse = new com.staircase.cashcard.entity.ErrorResponse(UUID.randomUUID(), exception.getFieldErrors(), "Validation Failed", "400", Instant.now());
        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> reqPropertyValidationHanlder(IllegalArgumentException exception) {

        logger.error(exception.getMessage());
        ErrorResponse errorResponse = new com.staircase.cashcard.entity.ErrorResponse(UUID.randomUUID(), new ArrayList<>(), "Illegal Argument", "400", Instant.now());
        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> commonHandler(Exception exception) {

        logger.error(exception.getMessage());
        ErrorResponse errorResponse = new com.staircase.cashcard.entity.ErrorResponse(UUID.randomUUID(), new ArrayList<>(), "Server Error ", "500", Instant.now());
        return ResponseEntity.internalServerError().body(errorResponse);
    }
}
