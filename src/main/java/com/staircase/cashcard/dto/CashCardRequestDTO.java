package com.staircase.cashcard.dto;

import jakarta.validation.constraints.DecimalMin;

public record CashCardRequestDTO(
        @DecimalMin(
                value = "0.01",
                message = "0.01 is the minimum value")
        double amount) {
}
