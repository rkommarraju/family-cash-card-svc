package com.staircase.cashcard.dto;

import jakarta.validation.constraints.DecimalMin;

public record CashCardDTO(
        Long id,
        @DecimalMin(
                value = "0.01",
                message = "0.01 is the minimum value")
        double amount) {
}
