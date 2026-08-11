package com.shyam.expensetracker.service;

import com.shyam.expensetracker.dto.ExpenseRequest;
import com.shyam.expensetracker.dto.ExpenseResponse;
import com.shyam.expensetracker.mapper.ExpenseMapper;
import com.shyam.expensetracker.model.Category;
import com.shyam.expensetracker.model.Expense;
import com.shyam.expensetracker.repository.CategoryRepository;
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
    private final CategoryRepository categoryRepository;
    private final ExpenseMapper expenseMapper;

    public ExpenseService(ExpenseRepository expenseRepository, CategoryRepository categoryRepository,
                           ExpenseMapper expenseMapper) {
        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
        this.expenseMapper = expenseMapper;
    }

    public List<ExpenseResponse> getAllExpenses() {
        logger.info("Retrieving all expenses");
        return expenseRepository.findAllByOrderByExpenseDateDesc().stream()
            .map(expenseMapper::toResponse)
            .toList();
    }

    public ExpenseResponse getExpenseById(Long id) {
        logger.info("Looking up expense id={}", id);
        return expenseMapper.toResponse(findExpenseOrThrow(id));
    }

    public List<ExpenseResponse> getExpensesByCategory(Long categoryId) {
        return expenseRepository.findByCategory_IdOrderByExpenseDateDesc(categoryId).stream()
            .map(expenseMapper::toResponse)
            .toList();
    }

    @Transactional
    public ExpenseResponse createExpense(ExpenseRequest request) {
        logger.info("Creating expense: {}", request);
        validateExpense(request);
        Category category = findCategoryOrThrow(request.categoryId());
        Expense saved = expenseRepository.save(expenseMapper.toEntity(request, category));
        return expenseMapper.toResponse(saved);
    }

    @Transactional
    public ExpenseResponse updateExpense(Long id, ExpenseRequest request) {
        logger.info("Updating expense id={}", id);
        Expense existing = findExpenseOrThrow(id);
        validateExpense(request);
        Category category = findCategoryOrThrow(request.categoryId());
        Expense updated = expenseMapper.toEntity(request, category);
        updated.setId(existing.getId());
        Expense saved = expenseRepository.save(updated);
        return expenseMapper.toResponse(saved);
    }

    @Transactional
    public void deleteExpense(Long id) {
        logger.warn("Deleting expense id={}", id);
        Expense existing = findExpenseOrThrow(id); // throws if not found
        expenseRepository.delete(existing);
    }

    public BigDecimal getMonthlyTotal() {
        return expenseRepository.monthlyTotal();
    }

    public List<ExpenseRepository.CategorySummary> getMonthlySummary(int month, int year) {
        return expenseRepository.monthlySummary(month, year);
    }

    // ---- Private helpers ----

    private Expense findExpenseOrThrow(Long id) {
        return expenseRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Expense not found with id: " + id));
    }

    private Category findCategoryOrThrow(Long categoryId) {
        return categoryRepository.findById(categoryId)
            .orElseThrow(() -> new NoSuchElementException("Category not found with id: " + categoryId));
    }

    private void validateExpense(ExpenseRequest request) {
        if (request.amount() == null || request.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (request.title() == null || request.title().isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (request.expenseDate() == null) {
            throw new IllegalArgumentException("Date is required");
        }
    }
}
