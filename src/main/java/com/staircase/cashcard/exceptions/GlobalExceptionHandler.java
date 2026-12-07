package com.staircase.cashcard.exceptions;

import com.staircase.cashcard.entity.ErrorResponse;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.UUID;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> reqPropertyValidationHanlder(MethodArgumentNotValidException exception){
        String validationMessage=exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .findFirst()
                .orElse("validation failed");
        ErrorResponse errorResponse = new com.staircase.cashcard.entity.ErrorResponse(UUID.randomUUID(), validationMessage, "400", Instant.now());
        return ResponseEntity.badRequest().body(errorResponse);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> commonHandler(Exception exception){

        ErrorResponse errorResponse = new com.staircase.cashcard.entity.ErrorResponse(UUID.randomUUID(), exception.getLocalizedMessage(), "400", Instant.now());
        return ResponseEntity.badRequest().body(errorResponse);
    }
}
