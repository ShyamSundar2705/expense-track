package com.shyam.expensetracker.repository;

import com.shyam.expensetracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

/**
 * Data access layer for Expense using Spring Data JPA over Hibernate.
 */
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // derived query — method-name query derivation
    List<Expense> findByCategory_IdOrderByExpenseDateDesc(Long categoryId);

    List<Expense> findAllByOrderByExpenseDateDesc();

    // JPQL query, contrasted with the derived queries above
    @Query("""
        SELECT c.name AS name, c.icon AS icon, SUM(e.amount) AS total
        FROM Expense e JOIN e.category c
        WHERE MONTH(e.expenseDate) = :month AND YEAR(e.expenseDate) = :year
        GROUP BY c.id, c.name, c.icon
        ORDER BY total DESC
        """)
    List<CategorySummary> monthlySummary(@Param("month") int month, @Param("year") int year);

    @Query("""
        SELECT COALESCE(SUM(e.amount), 0) FROM Expense e
        WHERE MONTH(e.expenseDate) = MONTH(CURRENT_DATE)
          AND YEAR(e.expenseDate) = YEAR(CURRENT_DATE)
        """)
    BigDecimal monthlyTotal();

    interface CategorySummary {
        String getName();
        String getIcon();
        BigDecimal getTotal();
    }
}
