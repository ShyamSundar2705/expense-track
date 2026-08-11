package com.shyam.expensetracker.mapper;

import com.shyam.expensetracker.dto.ExpenseRequest;
import com.shyam.expensetracker.dto.ExpenseResponse;
import com.shyam.expensetracker.model.Category;
import com.shyam.expensetracker.model.Expense;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExpenseMapperTest {

    private final ExpenseMapper mapper = new ExpenseMapper();

    @Test
    void toEntity_mapsRequestFieldsAndGivenCategory() {
        ExpenseRequest request = new ExpenseRequest(
            "Lunch", new BigDecimal("150.00"), 1L, LocalDate.of(2026, 8, 10), "College canteen");
        Category category = new Category(1L, "Food", "🍕");

        Expense expense = mapper.toEntity(request, category);

        assertEquals("Lunch", expense.getTitle());
        assertEquals(new BigDecimal("150.00"), expense.getAmount());
        assertEquals(category, expense.getCategory());
        assertEquals(LocalDate.of(2026, 8, 10), expense.getExpenseDate());
        assertEquals("College canteen", expense.getNotes());
    }

    @Test
    void toResponse_pullsCategoryNameAndIconFromAssociatedCategory() {
        Category category = new Category(1L, "Food", "🍕");
        Expense expense = new Expense();
        expense.setId(5L);
        expense.setTitle("Lunch");
        expense.setAmount(new BigDecimal("150.00"));
        expense.setCategory(category);
        expense.setExpenseDate(LocalDate.of(2026, 8, 10));
        expense.setNotes("College canteen");
        expense.setCreatedAt(LocalDateTime.of(2026, 8, 10, 12, 30));

        ExpenseResponse response = mapper.toResponse(expense);

        assertEquals(5L, response.id());
        assertEquals("Lunch", response.title());
        assertEquals(1L, response.categoryId());
        assertEquals("Food", response.categoryName());
        assertEquals("🍕", response.categoryIcon());
        assertEquals(LocalDate.of(2026, 8, 10), response.expenseDate());
        assertEquals(LocalDateTime.of(2026, 8, 10, 12, 30), response.createdAt());
    }
}
