package com.staircase.cashcard.entity;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;

public record CashCard(
        @Id
        Long id,
        @NotNull
        @DecimalMin(
                value = "0.01",
                message = "0.01 is the minimum value")
        Double amount,
        @NotBlank
        @Pattern(
                regexp = "^[a-zA-Z0-9.-_]+$",
                message = "owner must use alphanumeric characters"
        )
        String owner) {


}
