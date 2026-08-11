package com.shyam.expensetracker.controller;

import com.shyam.expensetracker.dto.ExpenseRequest;
import com.shyam.expensetracker.dto.ExpenseResponse;
import com.shyam.expensetracker.model.Category;
import com.shyam.expensetracker.repository.CategoryRepository;
import com.shyam.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller exposing CRUD endpoints for expenses.
 * Base URL: /api/expenses
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ExpenseController {

    private static final Logger logger = LoggerFactory.getLogger(ExpenseController.class);

    private final ExpenseService expenseService;
    private final CategoryRepository categoryRepository;

    public ExpenseController(ExpenseService expenseService, CategoryRepository categoryRepository) {
        this.expenseService = expenseService;
        this.categoryRepository = categoryRepository;
    }

    // ---- GET all expenses ----
    @GetMapping("/expenses")
    public ResponseEntity<List<ExpenseResponse>> getAllExpenses(
            @RequestParam(required = false) Long categoryId) {
        logger.info("GET /api/expenses categoryId={}", categoryId);
        List<ExpenseResponse> expenses = (categoryId != null)
            ? expenseService.getExpensesByCategory(categoryId)
            : expenseService.getAllExpenses();
        return ResponseEntity.ok(expenses);
    }

    // ---- GET single expense ----
    @GetMapping("/expenses/{id}")
    public ResponseEntity<ExpenseResponse> getExpenseById(@PathVariable Long id) {
        logger.info("GET /api/expenses/{}", id);
        ExpenseResponse expense = expenseService.getExpenseById(id);
        return ResponseEntity.ok(expense);
    }

    // ---- POST create expense ----
    @PostMapping("/expenses")
    public ResponseEntity<ExpenseResponse> createExpense(@Valid @RequestBody ExpenseRequest request) {
        logger.info("POST /api/expenses - {}", request.title());
        ExpenseResponse created = expenseService.createExpense(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ---- PUT update expense ----
    @PutMapping("/expenses/{id}")
    public ResponseEntity<ExpenseResponse> updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody ExpenseRequest request) {
        logger.info("PUT /api/expenses/{}", id);
        ExpenseResponse updated = expenseService.updateExpense(id, request);
        return ResponseEntity.ok(updated);
    }

    // ---- DELETE expense ----
    @DeleteMapping("/expenses/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id) {
        logger.warn("DELETE /api/expenses/{}", id);
        expenseService.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }

    // ---- GET all categories ----
    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getCategories() {
        return ResponseEntity.ok(categoryRepository.findAll());
    }

    // ---- GET dashboard summary ----
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getSummary(
            @RequestParam(defaultValue = "0") int month,
            @RequestParam(defaultValue = "0") int year) {
        LocalDate now = LocalDate.now();
        int m = (month == 0) ? now.getMonthValue() : month;
        int y = (year == 0) ? now.getYear() : year;

        Map<String, Object> summary = new HashMap<>();
        summary.put("monthlyTotal", expenseService.getMonthlyTotal());
        summary.put("breakdown", expenseService.getMonthlySummary(m, y));
        summary.put("month", m);
        summary.put("year", y);
        return ResponseEntity.ok(summary);
    }
}
