package com.shyam.expensetracker.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

// what clients send — no id, no timestamps, no nested entity
public record ExpenseRequest(
    @NotBlank @Size(max = 100) String title,
    @NotNull @DecimalMin("0.01") BigDecimal amount,
    @NotNull Long categoryId,
    @NotNull LocalDate expenseDate,
    @Size(max = 255) String notes
) {}
