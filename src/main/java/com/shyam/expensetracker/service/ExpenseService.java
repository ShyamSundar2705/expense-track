package com.shyam.expensetracker.service;

import com.shyam.expensetracker.model.Expense;
import com.shyam.expensetracker.repository.ExpenseRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * Service layer containing business logic for expense management.
 * Separates concerns between controller and repository.
 */
@Service
public class ExpenseService {

    private static final Logger logger = LoggerFactory.getLogger(ExpenseService.class);

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public List<Expense> getAllExpenses() {
        logger.info("Retrieving all expenses");
        return expenseRepository.findAll();
    }

    public Expense getExpenseById(Long id) {
        logger.info("Looking up expense id={}", id);
        return expenseRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Expense not found with id: " + id));
    }

    public List<Expense> getExpensesByCategory(Long categoryId) {
        return expenseRepository.findByCategory(categoryId);
    }

    public Expense createExpense(Expense expense) {
        logger.info("Creating expense: {}", expense);
        validateExpense(expense);
        return expenseRepository.save(expense);
    }

    public Expense updateExpense(Long id, Expense expense) {
        logger.info("Updating expense id={}", id);
        // Ensure the expense exists first
        getExpenseById(id);
        expense.setId(id);
        validateExpense(expense);
        int rows = expenseRepository.update(expense);
        if (rows == 0) throw new NoSuchElementException("Update failed for id: " + id);
        return expenseRepository.findById(id).orElseThrow();
    }

    public void deleteExpense(Long id) {
        logger.warn("Deleting expense id={}", id);
        getExpenseById(id); // throws if not found
        expenseRepository.delete(id);
    }

    public BigDecimal getMonthlyTotal() {
        return expenseRepository.getMonthlyTotal();
    }

    public List<Map<String, Object>> getMonthlySummary(int month, int year) {
        return expenseRepository.getMonthlySummary(month, year);
    }

    // ---- Private validation ----

    private void validateExpense(Expense expense) {
        if (expense.getAmount() == null || expense.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (expense.getTitle() == null || expense.getTitle().isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (expense.getExpenseDate() == null) {
            throw new IllegalArgumentException("Date is required");
        }
    }
}
