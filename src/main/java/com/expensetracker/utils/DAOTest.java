package com.expensetracker.utils;

import com.expensetracker.dao.CategoryDAO;
import com.expensetracker.dao.ExpenseDAO;
import com.expensetracker.model.Category;
import com.expensetracker.model.Expense;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

/**
 * Simple test class to demonstrate DAO usage
 */
public class DAOTest {
    
    public static void main(String[] args) {
        System.out.println("=== DAO Layer Test ===\n");
        
        // Test database connection
        if (DatabaseConnection.testConnection()) {
            System.out.println("✓ Database connection successful");
        } else {
            System.out.println("✗ Database connection failed");
            return;
        }
        
        CategoryDAO categoryDAO = new CategoryDAO();
        ExpenseDAO expenseDAO = new ExpenseDAO();
        
        // Test CategoryDAO
        System.out.println("\n--- Testing CategoryDAO ---");
        
        // Get all categories
        List<Category> categories = categoryDAO.findAll();
        System.out.println("Found " + categories.size() + " categories:");
        for (Category cat : categories) {
            System.out.println("  " + cat.getId() + ": " + cat.getName());
        }
        
        // Test ExpenseDAO
        System.out.println("\n--- Testing ExpenseDAO ---");
        
        // Create a new expense
        Expense newExpense = new Expense(
            "Coffee and snacks",
            new BigDecimal("15.75"),
            1, // Food category
            new Date(System.currentTimeMillis())
        );
        newExpense.setDescription("Morning coffee break");
        
        if (expenseDAO.save(newExpense)) {
            System.out.println("✓ New expense saved with ID: " + newExpense.getId());
        }
        
        // Get all expenses
        List<Expense> expenses = expenseDAO.findAll();
        System.out.println("Found " + expenses.size() + " expenses:");
        for (Expense exp : expenses) {
            System.out.println("  " + exp.getTitle() + " - $" + exp.getAmount());
        }
        
        // Get total for Food category
        BigDecimal foodTotal = expenseDAO.getTotalByCategory(1);
        System.out.println("Total Food expenses: $" + foodTotal);
        
        System.out.println("\n=== DAO Test Complete ===");
    }
}