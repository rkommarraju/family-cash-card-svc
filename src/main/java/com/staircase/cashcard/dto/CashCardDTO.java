package com.staircase.cashcard.dto;

import jakarta.validation.constraints.DecimalMin;

import java.math.BigDecimal;

public record CashCardDTO(
        Long id,
        @DecimalMin(
                value = "0.01",
                message = "0.01 is the minimum value")
        BigDecimal amount) {
}
