package com.expensetracker.utils;

import com.expensetracker.model.Category;
import com.expensetracker.model.Expense;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * Example class demonstrating how toString() method helps in debugging
 */
public class DebugExample {
    
    public static void main(String[] args) {
        System.out.println("=== toString() Debugging Examples ===\n");
        
        // Example 1: Creating and debugging a Category object
        Category category = new Category("Food", "Restaurant and grocery expenses");
        category.setId(1);
        category.setCreatedDate(new Timestamp(System.currentTimeMillis()));
        
        System.out.println("1. Category object details:");
        System.out.println(category); // This calls toString() automatically
        System.out.println();
        
        // Example 2: Creating and debugging an Expense object
        Expense expense = new Expense(
            "Lunch at McDonald's", 
            new BigDecimal("12.50"), 
            1, 
            new Date(System.currentTimeMillis())
        );
        expense.setId(101);
        expense.setDescription("Quick lunch during work");
        expense.setCreatedDate(new Timestamp(System.currentTimeMillis()));
        
        System.out.println("2. Expense object details:");
        System.out.println(expense); // This calls toString() automatically
        System.out.println();
        
        // Example 3: Debugging a list of objects
        List<Expense> expenses = new ArrayList<>();
        expenses.add(expense);
        expenses.add(new Expense("Coffee", new BigDecimal("4.25"), 1, new Date(System.currentTimeMillis())));
        
        System.out.println("3. List of expenses:");
        for (Expense exp : expenses) {
            System.out.println("  " + exp); // toString() called for each object
        }
        System.out.println();
        
        // Example 4: Debugging in conditional logic
        System.out.println("4. Debugging conditional logic:");
        if (expense.getAmount().compareTo(new BigDecimal("10.00")) > 0) {
            System.out.println("Large expense detected: " + expense);
        }
        
        // Example 5: Debugging null values
        System.out.println("\n5. Debugging with null values:");
        Expense nullExpense = new Expense();
        System.out.println("Empty expense: " + nullExpense);
        
        // Example 6: Debugging method parameters
        System.out.println("\n6. Method parameter debugging:");
        processExpense(expense);
    }
    
    /**
     * Example method that uses toString() for debugging method parameters
     */
    private static void processExpense(Expense expense) {
        System.out.println("Processing expense: " + expense);
        
        // Simulate some processing logic with debugging
        if (expense.getAmount() == null) {
            System.out.println("ERROR: Amount is null for expense: " + expense);
            return;
        }
        
        System.out.println("Successfully processed expense with amount: " + expense.getAmount());
    }
}