package com.shyam.expensetracker.repository;

import com.shyam.expensetracker.model.Expense;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

/**
 * Data access layer for Expense using Spring JDBC (JdbcTemplate).
 * Demonstrates JDBC usage as required by the JD.
 */
@Repository
public class ExpenseRepository {

    private static final Logger logger = LoggerFactory.getLogger(ExpenseRepository.class);

    private final JdbcTemplate jdbcTemplate;

    public ExpenseRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // ---- RowMapper ----

    private final RowMapper<Expense> expenseRowMapper = (rs, rowNum) -> {
        Expense e = new Expense();
        e.setId(rs.getLong("id"));
        e.setTitle(rs.getString("title"));
        e.setAmount(rs.getBigDecimal("amount"));
        e.setCategoryId(rs.getLong("category_id"));
        e.setCategoryName(rs.getString("category_name"));
        e.setCategoryIcon(rs.getString("category_icon"));
        e.setExpenseDate(rs.getDate("expense_date").toLocalDate());
        e.setNotes(rs.getString("notes"));
        if (rs.getTimestamp("created_at") != null)
            e.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return e;
    };

    private static final String SELECT_WITH_CATEGORY =
        "SELECT e.*, c.name AS category_name, c.icon AS category_icon " +
        "FROM expenses e JOIN categories c ON e.category_id = c.id ";

    // ---- CRUD Operations ----

    /** Get all expenses, newest first */
    public List<Expense> findAll() {
        logger.debug("Fetching all expenses from DB");
        return jdbcTemplate.query(SELECT_WITH_CATEGORY + "ORDER BY e.expense_date DESC", expenseRowMapper);
    }

    /** Get single expense by ID */
    public Optional<Expense> findById(Long id) {
        logger.debug("Fetching expense with id={}", id);
        List<Expense> results = jdbcTemplate.query(
            SELECT_WITH_CATEGORY + "WHERE e.id = ?", expenseRowMapper, id);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    /** Filter expenses by category */
    public List<Expense> findByCategory(Long categoryId) {
        logger.debug("Fetching expenses for categoryId={}", categoryId);
        return jdbcTemplate.query(
            SELECT_WITH_CATEGORY + "WHERE e.category_id = ? ORDER BY e.expense_date DESC",
            expenseRowMapper, categoryId);
    }

    /** Get monthly summary (total per category for a given month/year) */
    public List<java.util.Map<String, Object>> getMonthlySummary(int month, int year) {
        String sql = "SELECT c.name, c.icon, SUM(e.amount) AS total " +
                     "FROM expenses e JOIN categories c ON e.category_id = c.id " +
                     "WHERE MONTH(e.expense_date) = ? AND YEAR(e.expense_date) = ? " +
                     "GROUP BY c.id ORDER BY total DESC";
        return jdbcTemplate.queryForList(sql, month, year);
    }

    /** Insert a new expense */
    public Expense save(Expense expense) {
        logger.info("Saving new expense: {}", expense.getTitle());
        String sql = "INSERT INTO expenses (title, amount, category_id, expense_date, notes) VALUES (?, ?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, expense.getTitle());
            ps.setBigDecimal(2, expense.getAmount());
            ps.setLong(3, expense.getCategoryId());
            ps.setDate(4, java.sql.Date.valueOf(expense.getExpenseDate()));
            ps.setString(5, expense.getNotes());
            return ps;
        }, keyHolder);
        expense.setId(keyHolder.getKey().longValue());
        return expense;
    }

    /** Update existing expense */
    public int update(Expense expense) {
        logger.info("Updating expense id={}", expense.getId());
        String sql = "UPDATE expenses SET title=?, amount=?, category_id=?, expense_date=?, notes=? WHERE id=?";
        return jdbcTemplate.update(sql,
            expense.getTitle(), expense.getAmount(), expense.getCategoryId(),
            java.sql.Date.valueOf(expense.getExpenseDate()), expense.getNotes(),
            expense.getId());
    }

    /** Delete an expense by ID */
    public int delete(Long id) {
        logger.warn("Deleting expense id={}", id);
        return jdbcTemplate.update("DELETE FROM expenses WHERE id = ?", id);
    }

    /** Get grand total of all expenses this month */
    public java.math.BigDecimal getMonthlyTotal() {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM expenses " +
                     "WHERE MONTH(expense_date) = MONTH(CURDATE()) AND YEAR(expense_date) = YEAR(CURDATE())";
        return jdbcTemplate.queryForObject(sql, java.math.BigDecimal.class);
    }
}
