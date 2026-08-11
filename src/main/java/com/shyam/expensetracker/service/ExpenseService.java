package com.shyam.expensetracker.service;

import com.shyam.expensetracker.model.Expense;
import com.shyam.expensetracker.repository.ExpenseRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Service layer containing business logic for expense management.
 * Separates concerns between controller and repository.
 */
@Service
@Transactional(readOnly = true)
public class ExpenseService {

    private static final Logger logger = LoggerFactory.getLogger(ExpenseService.class);

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public List<Expense> getAllExpenses() {
        logger.info("Retrieving all expenses");
        return expenseRepository.findAllByOrderByExpenseDateDesc();
    }

    public Expense getExpenseById(Long id) {
        logger.info("Looking up expense id={}", id);
        return expenseRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Expense not found with id: " + id));
    }

    public List<Expense> getExpensesByCategory(Long categoryId) {
        return expenseRepository.findByCategory_IdOrderByExpenseDateDesc(categoryId);
    }

    @Transactional
    public Expense createExpense(Expense expense) {
        logger.info("Creating expense: {}", expense);
        validateExpense(expense);
        return expenseRepository.save(expense);
    }

    @Transactional
    public Expense updateExpense(Long id, Expense expense) {
        logger.info("Updating expense id={}", id);
        Expense existing = getExpenseById(id);
        expense.setId(existing.getId());
        validateExpense(expense);
        return expenseRepository.save(expense);
    }

    @Transactional
    public void deleteExpense(Long id) {
        logger.warn("Deleting expense id={}", id);
        Expense existing = getExpenseById(id); // throws if not found
        expenseRepository.delete(existing);
    }

    public BigDecimal getMonthlyTotal() {
        return expenseRepository.monthlyTotal();
    }

    public List<ExpenseRepository.CategorySummary> getMonthlySummary(int month, int year) {
        return expenseRepository.monthlySummary(month, year);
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
