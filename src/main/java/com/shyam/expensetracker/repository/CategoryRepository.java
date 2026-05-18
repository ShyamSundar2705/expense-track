package com.shyam.expensetracker.repository;

import com.shyam.expensetracker.model.Category;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategoryRepository {

    private final JdbcTemplate jdbcTemplate;

    public CategoryRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Category> categoryRowMapper = (rs, rowNum) ->
        new Category(rs.getLong("id"), rs.getString("name"), rs.getString("icon"));

    public List<Category> findAll() {
        return jdbcTemplate.query("SELECT * FROM categories ORDER BY name", categoryRowMapper);
    }
}
