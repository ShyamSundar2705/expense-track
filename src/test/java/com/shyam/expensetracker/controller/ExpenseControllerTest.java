package com.shyam.expensetracker.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.shyam.expensetracker.dto.ExpenseRequest;
import com.shyam.expensetracker.dto.ExpenseResponse;
import com.shyam.expensetracker.repository.CategoryRepository;
import com.shyam.expensetracker.service.ExpenseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ExpenseController.class)
class ExpenseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ExpenseService expenseService;

    @MockitoBean
    private CategoryRepository categoryRepository;

    @Test
    void createExpense_ValidBody_Returns201() throws Exception {
        ExpenseRequest request = new ExpenseRequest("Lunch", new BigDecimal("150.00"), 1L, LocalDate.now(), "notes");
        ExpenseResponse response = new ExpenseResponse(1L, "Lunch", new BigDecimal("150.00"),
            1L, "Food", "🍕", LocalDate.now(), "notes", LocalDateTime.now());
        when(expenseService.createExpense(any(ExpenseRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/expenses")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.title").value("Lunch"))
            .andExpect(jsonPath("$.categoryName").value("Food"));
    }

    @Test
    void createExpense_InvalidBody_Returns400WithFieldErrors() throws Exception {
        ExpenseRequest invalidRequest = new ExpenseRequest("", BigDecimal.ZERO, null, null, null);

        mockMvc.perform(post("/api/expenses")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidRequest)))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Validation failed"))
            .andExpect(jsonPath("$.fields.title").exists());
    }
}
