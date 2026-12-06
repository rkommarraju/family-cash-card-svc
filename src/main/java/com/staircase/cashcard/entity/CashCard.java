package com.staircase.cashcard.entity;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.annotation.Id;

public record CashCard(
        @Id
        Long id,
        @NotNull
        @DecimalMin(
                value = "108.00",
                message = "108.00 is the minimum value")
        Double amount,
        @NotBlank
        @Pattern(
                regexp = "^[a-zA-Z0-9]+$",
                message = "owner must use alphanumeric characters"
        )
        String owner) {


}
