package com.shyam.expensetracker.service;

import com.shyam.expensetracker.model.Category;
import com.shyam.expensetracker.model.Expense;
import com.shyam.expensetracker.repository.ExpenseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for ExpenseService using JUnit 5 + Mockito.
 * Demonstrates test coverage as required by the JD.
 */
@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @InjectMocks
    private ExpenseService expenseService;

    private Expense sampleExpense;
    private Category sampleCategory;

    @BeforeEach
    void setUp() {
        sampleCategory = new Category(1L, "Food", "🍕");

        sampleExpense = new Expense();
        sampleExpense.setId(1L);
        sampleExpense.setTitle("Lunch");
        sampleExpense.setAmount(new BigDecimal("150.00"));
        sampleExpense.setCategory(sampleCategory);
        sampleExpense.setExpenseDate(LocalDate.now());
        sampleExpense.setNotes("College canteen");
    }

    // ---- getAllExpenses ----

    @Test
    @DisplayName("Should return all expenses")
    void testGetAllExpenses() {
        List<Expense> mockList = Arrays.asList(sampleExpense);
        when(expenseRepository.findAllByOrderByExpenseDateDesc()).thenReturn(mockList);

        List<Expense> result = expenseService.getAllExpenses();

        assertEquals(1, result.size());
        assertEquals("Lunch", result.get(0).getTitle());
        verify(expenseRepository, times(1)).findAllByOrderByExpenseDateDesc();
    }

    @Test
    @DisplayName("Should return empty list when no expenses exist")
    void testGetAllExpenses_Empty() {
        when(expenseRepository.findAllByOrderByExpenseDateDesc()).thenReturn(List.of());

        List<Expense> result = expenseService.getAllExpenses();

        assertTrue(result.isEmpty());
    }

    // ---- getExpenseById ----

    @Test
    @DisplayName("Should return expense when valid ID given")
    void testGetExpenseById_Found() {
        when(expenseRepository.findById(1L)).thenReturn(Optional.of(sampleExpense));

        Expense result = expenseService.getExpenseById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Lunch", result.getTitle());
    }

    @Test
    @DisplayName("Should throw NoSuchElementException when ID not found")
    void testGetExpenseById_NotFound() {
        when(expenseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class,
            () -> expenseService.getExpenseById(99L));
    }

    // ---- createExpense ----

    @Test
    @DisplayName("Should create and return expense")
    void testCreateExpense_Success() {
        when(expenseRepository.save(any(Expense.class))).thenReturn(sampleExpense);

        Expense result = expenseService.createExpense(sampleExpense);

        assertNotNull(result);
        assertEquals("Lunch", result.getTitle());
        verify(expenseRepository, times(1)).save(sampleExpense);
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when amount is zero")
    void testCreateExpense_ZeroAmount() {
        sampleExpense.setAmount(BigDecimal.ZERO);

        assertThrows(IllegalArgumentException.class,
            () -> expenseService.createExpense(sampleExpense));
        verify(expenseRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when title is blank")
    void testCreateExpense_BlankTitle() {
        sampleExpense.setTitle("  ");

        assertThrows(IllegalArgumentException.class,
            () -> expenseService.createExpense(sampleExpense));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when date is null")
    void testCreateExpense_NullDate() {
        sampleExpense.setExpenseDate(null);

        assertThrows(IllegalArgumentException.class,
            () -> expenseService.createExpense(sampleExpense));
    }

    // ---- updateExpense ----

    @Test
    @DisplayName("Should update and return updated expense")
    void testUpdateExpense_Success() {
        Expense updatedExpense = new Expense();
        updatedExpense.setTitle("Updated Lunch");
        updatedExpense.setAmount(new BigDecimal("200.00"));
        updatedExpense.setCategory(sampleCategory);
        updatedExpense.setExpenseDate(LocalDate.now());

        when(expenseRepository.findById(1L)).thenReturn(Optional.of(sampleExpense));
        when(expenseRepository.save(any(Expense.class))).thenReturn(updatedExpense);

        Expense result = expenseService.updateExpense(1L, updatedExpense);

        assertEquals("Updated Lunch", result.getTitle());
        verify(expenseRepository, times(1)).save(updatedExpense);
    }

    @Test
    @DisplayName("Should throw when updating non-existent expense")
    void testUpdateExpense_NotFound() {
        when(expenseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class,
            () -> expenseService.updateExpense(99L, sampleExpense));
    }

    // ---- deleteExpense ----

    @Test
    @DisplayName("Should delete expense successfully")
    void testDeleteExpense_Success() {
        when(expenseRepository.findById(1L)).thenReturn(Optional.of(sampleExpense));

        assertDoesNotThrow(() -> expenseService.deleteExpense(1L));
        verify(expenseRepository, times(1)).delete(sampleExpense);
    }

    @Test
    @DisplayName("Should throw when deleting non-existent expense")
    void testDeleteExpense_NotFound() {
        when(expenseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class,
            () -> expenseService.deleteExpense(99L));
        verify(expenseRepository, never()).delete(any());
    }
}
