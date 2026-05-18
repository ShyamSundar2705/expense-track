package com.shyam.expensetracker.model;

/**
 * Category entity — represents a spending category.
 * Maps to the 'categories' table.
 */
public class Category {

    private Long id;
    private String name;
    private String icon;

    public Category() {}

    public Category(Long id, String name, String icon) {
        this.id = id;
        this.name = name;
        this.icon = icon;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }
}
