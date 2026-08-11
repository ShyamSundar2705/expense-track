package com.shyam.expensetracker.service;

import com.shyam.expensetracker.dto.ExpenseRequest;
import com.shyam.expensetracker.dto.ExpenseResponse;
import com.shyam.expensetracker.mapper.ExpenseMapper;
import com.shyam.expensetracker.model.Category;
import com.shyam.expensetracker.model.Expense;
import com.shyam.expensetracker.repository.CategoryRepository;
import com.shyam.expensetracker.repository.ExpenseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @Mock
    private CategoryRepository categoryRepository;

    private final ExpenseMapper expenseMapper = new ExpenseMapper();

    private ExpenseService expenseService;

    private Expense sampleExpense;
    private Category sampleCategory;
    private ExpenseRequest sampleRequest;

    @BeforeEach
    void setUp() {
        expenseService = new ExpenseService(expenseRepository, categoryRepository, expenseMapper);

        sampleCategory = new Category(1L, "Food", "🍕");

        sampleExpense = new Expense();
        sampleExpense.setId(1L);
        sampleExpense.setTitle("Lunch");
        sampleExpense.setAmount(new BigDecimal("150.00"));
        sampleExpense.setCategory(sampleCategory);
        sampleExpense.setExpenseDate(LocalDate.now());
        sampleExpense.setNotes("College canteen");
        sampleExpense.setCreatedAt(LocalDateTime.now());

        sampleRequest = new ExpenseRequest("Lunch", new BigDecimal("150.00"), 1L, LocalDate.now(), "College canteen");
    }

    // ---- getAllExpenses ----

    @Test
    @DisplayName("Should return all expenses as responses")
    void testGetAllExpenses() {
        when(expenseRepository.findAllByOrderByExpenseDateDesc()).thenReturn(List.of(sampleExpense));

        List<ExpenseResponse> result = expenseService.getAllExpenses();

        assertEquals(1, result.size());
        assertEquals("Lunch", result.get(0).title());
        assertEquals("Food", result.get(0).categoryName());
        verify(expenseRepository, times(1)).findAllByOrderByExpenseDateDesc();
    }

    @Test
    @DisplayName("Should return empty list when no expenses exist")
    void testGetAllExpenses_Empty() {
        when(expenseRepository.findAllByOrderByExpenseDateDesc()).thenReturn(List.of());

        List<ExpenseResponse> result = expenseService.getAllExpenses();

        assertTrue(result.isEmpty());
    }

    // ---- getExpenseById ----

    @Test
    @DisplayName("Should return expense response when valid ID given")
    void testGetExpenseById_Found() {
        when(expenseRepository.findById(1L)).thenReturn(Optional.of(sampleExpense));

        ExpenseResponse result = expenseService.getExpenseById(1L);

        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("Lunch", result.title());
        assertEquals(1L, result.categoryId());
        assertEquals("🍕", result.categoryIcon());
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
    @DisplayName("Should create and return expense response")
    void testCreateExpense_Success() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(sampleCategory));
        when(expenseRepository.save(any(Expense.class))).thenReturn(sampleExpense);

        ExpenseResponse result = expenseService.createExpense(sampleRequest);

        assertNotNull(result);
        assertEquals("Lunch", result.title());
        assertEquals("Food", result.categoryName());
        verify(categoryRepository, times(1)).findById(1L);
        verify(expenseRepository, times(1)).save(any(Expense.class));
    }

    @Test
    @DisplayName("Should throw NoSuchElementException when category does not exist")
    void testCreateExpense_CategoryNotFound() {
        ExpenseRequest request = new ExpenseRequest("Lunch", new BigDecimal("150.00"), 99L, LocalDate.now(), null);
        when(categoryRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class,
            () -> expenseService.createExpense(request));
        verify(expenseRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when amount is zero")
    void testCreateExpense_ZeroAmount() {
        ExpenseRequest request = new ExpenseRequest("Lunch", BigDecimal.ZERO, 1L, LocalDate.now(), null);

        assertThrows(IllegalArgumentException.class,
            () -> expenseService.createExpense(request));
        verify(categoryRepository, never()).findById(any());
        verify(expenseRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when title is blank")
    void testCreateExpense_BlankTitle() {
        ExpenseRequest request = new ExpenseRequest("  ", new BigDecimal("150.00"), 1L, LocalDate.now(), null);

        assertThrows(IllegalArgumentException.class,
            () -> expenseService.createExpense(request));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when date is null")
    void testCreateExpense_NullDate() {
        ExpenseRequest request = new ExpenseRequest("Lunch", new BigDecimal("150.00"), 1L, null, null);

        assertThrows(IllegalArgumentException.class,
            () -> expenseService.createExpense(request));
    }

    // ---- updateExpense ----

    @Test
    @DisplayName("Should update and return updated expense response")
    void testUpdateExpense_Success() {
        ExpenseRequest updateRequest = new ExpenseRequest("Updated Lunch", new BigDecimal("200.00"), 1L, LocalDate.now(), null);
        Expense savedUpdate = new Expense();
        savedUpdate.setId(1L);
        savedUpdate.setTitle("Updated Lunch");
        savedUpdate.setAmount(new BigDecimal("200.00"));
        savedUpdate.setCategory(sampleCategory);
        savedUpdate.setExpenseDate(LocalDate.now());

        when(expenseRepository.findById(1L)).thenReturn(Optional.of(sampleExpense));
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(sampleCategory));
        when(expenseRepository.save(any(Expense.class))).thenReturn(savedUpdate);

        ExpenseResponse result = expenseService.updateExpense(1L, updateRequest);

        assertEquals("Updated Lunch", result.title());
        assertEquals(new BigDecimal("200.00"), result.amount());
        verify(expenseRepository, times(1)).save(any(Expense.class));
    }

    @Test
    @DisplayName("Should throw when updating non-existent expense")
    void testUpdateExpense_NotFound() {
        when(expenseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class,
            () -> expenseService.updateExpense(99L, sampleRequest));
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
