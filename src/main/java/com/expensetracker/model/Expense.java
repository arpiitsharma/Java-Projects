package com.expensetracker.model;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * Expense model class representing individual expenses
 * Follows JavaBean conventions from 2000-2010 era
 */
public class Expense {
    
    private int id;
    private String title;
    private BigDecimal amount;
    private int categoryId;
    private Date expenseDate;
    private String description;
    private Timestamp createdDate;
    
    // Default constructor
    public Expense() {
    }
    
    // Constructor with essential fields
    public Expense(String title, BigDecimal amount, int categoryId, Date expenseDate) {
        this.title = title;
        this.amount = amount;
        this.categoryId = categoryId;
        this.expenseDate = expenseDate;
    }
    
    // Constructor with all fields except timestamps
    public Expense(String title, BigDecimal amount, int categoryId, Date expenseDate, String description) {
        this.title = title;
        this.amount = amount;
        this.categoryId = categoryId;
        this.expenseDate = expenseDate;
        this.description = description;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public BigDecimal getAmount() {
        return amount;
    }
    
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    
    public int getCategoryId() {
        return categoryId;
    }
    
    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }
    
    public Date getExpenseDate() {
        return expenseDate;
    }
    
    public void setExpenseDate(Date expenseDate) {
        this.expenseDate = expenseDate;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Timestamp getCreatedDate() {
        return createdDate;
    }
    
    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }
    
    // toString method for debugging
    public String toString() {
        return "Expense{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", amount=" + amount +
                ", categoryId=" + categoryId +
                ", expenseDate=" + expenseDate +
                ", description='" + description + '\'' +
                ", createdDate=" + createdDate +
                '}';
    }
}