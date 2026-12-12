package com.staircase.cashcard.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record CashCardDTO(
        Long id,
        @NotNull
        @DecimalMin(
                value = "0.01",
                message = "0.01 is the minimum value")
        double amount) {
}
