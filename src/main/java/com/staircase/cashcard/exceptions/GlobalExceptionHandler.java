package com.staircase.cashcard.exceptions;

import com.staircase.cashcard.entity.ErrorResponse;
import org.apache.coyote.BadRequestException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.ArrayList;
import java.util.UUID;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> reqPropertyValidationHanlder(MethodArgumentNotValidException exception){

        ErrorResponse errorResponse = new com.staircase.cashcard.entity.ErrorResponse(UUID.randomUUID(), exception.getFieldErrors(),"validation failed", "400", Instant.now());
        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> reqPropertyValidationHanlder(IllegalArgumentException exception){

        ErrorResponse errorResponse = new com.staircase.cashcard.entity.ErrorResponse(UUID.randomUUID(),new ArrayList<>(),exception.getMessage(), "400", Instant.now());
        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> commonHandler(Exception exception){

        ErrorResponse errorResponse = new com.staircase.cashcard.entity.ErrorResponse(UUID.randomUUID(), new ArrayList<>(),"Server Error "+exception.getMessage(), "500", Instant.now());
        return ResponseEntity.internalServerError().body(errorResponse);
    }
}
