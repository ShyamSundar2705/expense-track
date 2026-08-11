package com.shyam.expensetracker.mapper;

import com.shyam.expensetracker.dto.ExpenseRequest;
import com.shyam.expensetracker.dto.ExpenseResponse;
import com.shyam.expensetracker.model.Category;
import com.shyam.expensetracker.model.Expense;
import org.springframework.stereotype.Component;

// Manual mapping on purpose — every line is explainable; MapStruct would be the next
// step for boilerplate but isn't needed at this size.
@Component
public class ExpenseMapper {

    public Expense toEntity(ExpenseRequest request, Category category) {
        Expense expense = new Expense();
        expense.setTitle(request.title());
        expense.setAmount(request.amount());
        expense.setCategory(category);
        expense.setExpenseDate(request.expenseDate());
        expense.setNotes(request.notes());
        return expense;
    }

    public ExpenseResponse toResponse(Expense expense) {
        Category category = expense.getCategory();
        return new ExpenseResponse(
            expense.getId(),
            expense.getTitle(),
            expense.getAmount(),
            category.getId(),
            category.getName(),
            category.getIcon(),
            expense.getExpenseDate(),
            expense.getNotes(),
            expense.getCreatedAt()
        );
    }
}
