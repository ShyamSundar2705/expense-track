package com.shyam.expensetracker.controller;

import com.shyam.expensetracker.model.Category;
import com.shyam.expensetracker.model.Expense;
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
import java.util.NoSuchElementException;

/**
 * REST Controller exposing CRUD endpoints for expenses.
 * Demonstrates Spring REST as required by the JD.
 *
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
    public ResponseEntity<List<Expense>> getAllExpenses(
            @RequestParam(required = false) Long categoryId) {
        logger.info("GET /api/expenses categoryId={}", categoryId);
        List<Expense> expenses = (categoryId != null)
            ? expenseService.getExpensesByCategory(categoryId)
            : expenseService.getAllExpenses();
        return ResponseEntity.ok(expenses);
    }

    // ---- GET single expense ----
    @GetMapping("/expenses/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable Long id) {
        logger.info("GET /api/expenses/{}", id);
        Expense expense = expenseService.getExpenseById(id);
        return ResponseEntity.ok(expense);
    }

    // ---- POST create expense ----
    @PostMapping("/expenses")
    public ResponseEntity<Expense> createExpense(@Valid @RequestBody Expense expense) {
        logger.info("POST /api/expenses - {}", expense.getTitle());
        Expense created = expenseService.createExpense(expense);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ---- PUT update expense ----
    @PutMapping("/expenses/{id}")
    public ResponseEntity<Expense> updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody Expense expense) {
        logger.info("PUT /api/expenses/{}", id);
        Expense updated = expenseService.updateExpense(id, expense);
        return ResponseEntity.ok(updated);
    }

    // ---- DELETE expense ----
    @DeleteMapping("/expenses/{id}")
    public ResponseEntity<Map<String, String>> deleteExpense(@PathVariable Long id) {
        logger.warn("DELETE /api/expenses/{}", id);
        expenseService.deleteExpense(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Expense deleted successfully");
        return ResponseEntity.ok(response);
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

    // ---- Global Exception Handlers ----

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(NoSuchElementException ex) {
        logger.error("Not found: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleBadRequest(IllegalArgumentException ex) {
        logger.error("Bad request: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(Map.of("error", ex.getMessage()));
    }
}
