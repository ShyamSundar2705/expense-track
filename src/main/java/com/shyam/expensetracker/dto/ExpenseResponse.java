package com.shyam.expensetracker.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

// what clients receive — flat, controlled shape (restores categoryName/icon cleanly)
public record ExpenseResponse(
    Long id, String title, BigDecimal amount,
    Long categoryId, String categoryName, String categoryIcon,
    LocalDate expenseDate, String notes, LocalDateTime createdAt
) {}
