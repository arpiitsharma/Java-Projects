package com.expensetracker.model;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * Enhanced Expense model with multi-currency support
 */
public class ExpenseWithCurrency {
    
    private int id;
    private String title;
    
    // Original currency data (what user entered)
    private BigDecimal originalAmount;
    private String originalCurrency; // "USD", "INR", "EUR"
    
    // Base currency data (for calculations/totals)
    private BigDecimal baseAmount; // Always in INR
    private String baseCurrency = "INR";
    
    // Exchange rate used for conversion
    private BigDecimal exchangeRate;
    private Date exchangeRateDate;
    
    private int categoryId;
    private Date expenseDate;
    private String description;
    private Timestamp createdDate;
    
    // Constructors
    public ExpenseWithCurrency() {}
    
    public ExpenseWithCurrency(String title, BigDecimal originalAmount, String originalCurrency, 
                              BigDecimal exchangeRate, int categoryId, Date expenseDate) {
        this.title = title;
        this.originalAmount = originalAmount;
        this.originalCurrency = originalCurrency;
        this.exchangeRate = exchangeRate;
        this.categoryId = categoryId;
        this.expenseDate = expenseDate;
        
        // Calculate base amount
        this.baseAmount = originalAmount.multiply(exchangeRate);
        this.exchangeRateDate = new Date(System.currentTimeMillis());
    }
    
    // Getters and Setters
    public BigDecimal getOriginalAmount() { return originalAmount; }
    public void setOriginalAmount(BigDecimal originalAmount) { this.originalAmount = originalAmount; }
    
    public String getOriginalCurrency() { return originalCurrency; }
    public void setOriginalCurrency(String originalCurrency) { this.originalCurrency = originalCurrency; }
    
    public BigDecimal getBaseAmount() { return baseAmount; }
    public void setBaseAmount(BigDecimal baseAmount) { this.baseAmount = baseAmount; }
    
    public BigDecimal getExchangeRate() { return exchangeRate; }
    public void setExchangeRate(BigDecimal exchangeRate) { this.exchangeRate = exchangeRate; }
    
    // ... other getters/setters
    
    @Override
    public String toString() {
        return "Expense{" +
                "title='" + title + '\'' +
                ", original=" + originalAmount + " " + originalCurrency +
                ", base=" + baseAmount + " " + baseCurrency +
                ", rate=" + exchangeRate +
                '}';
    }
}