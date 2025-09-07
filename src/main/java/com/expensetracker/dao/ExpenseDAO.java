package com.expensetracker.dao;

import com.expensetracker.model.Expense;
import com.expensetracker.utils.DatabaseConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Expense operations
 * Follows 2000-2010 era DAO pattern with simple CRUD operations
 */
public class ExpenseDAO {
    
    /**
     * Save a new expense
     */
    public boolean save(Expense expense) {
        String sql = "INSERT INTO expenses (title, amount, category_id, expense_date, description) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, expense.getTitle());
            stmt.setBigDecimal(2, expense.getAmount());
            stmt.setInt(3, expense.getCategoryId());
            stmt.setDate(4, expense.getExpenseDate());
            stmt.setString(5, expense.getDescription());
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    expense.setId(generatedKeys.getInt(1));
                }
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error saving expense: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Find expense by ID
     */
    public Expense findById(int id) {
        String sql = "SELECT * FROM expenses WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToExpense(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("Error finding expense: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Get all expenses
     */
    public List<Expense> findAll() {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT * FROM expenses ORDER BY expense_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                expenses.add(mapResultSetToExpense(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all expenses: " + e.getMessage());
        }
        
        return expenses;
    }
    
    /**
     * Find expenses by category
     */
    public List<Expense> findByCategory(int categoryId) {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT * FROM expenses WHERE category_id = ? ORDER BY expense_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, categoryId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                expenses.add(mapResultSetToExpense(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error finding expenses by category: " + e.getMessage());
        }
        
        return expenses;
    }
    
    /**
     * Find expenses by date range
     */
    public List<Expense> findByDateRange(Date startDate, Date endDate) {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT * FROM expenses WHERE expense_date BETWEEN ? AND ? ORDER BY expense_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, startDate);
            stmt.setDate(2, endDate);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                expenses.add(mapResultSetToExpense(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error finding expenses by date range: " + e.getMessage());
        }
        
        return expenses;
    }
    
    /**
     * Get total expenses by category
     */
    public BigDecimal getTotalByCategory(int categoryId) {
        String sql = "SELECT SUM(amount) as total FROM expenses WHERE category_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, categoryId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                BigDecimal total = rs.getBigDecimal("total");
                return total != null ? total : BigDecimal.ZERO;
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting total by category: " + e.getMessage());
        }
        
        return BigDecimal.ZERO;
    }
    
    /**
     * Update expense
     */
    public boolean update(Expense expense) {
        String sql = "UPDATE expenses SET title = ?, amount = ?, category_id = ?, expense_date = ?, description = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, expense.getTitle());
            stmt.setBigDecimal(2, expense.getAmount());
            stmt.setInt(3, expense.getCategoryId());
            stmt.setDate(4, expense.getExpenseDate());
            stmt.setString(5, expense.getDescription());
            stmt.setInt(6, expense.getId());
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating expense: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Delete expense
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM expenses WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting expense: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Map ResultSet to Expense object
     */
    private Expense mapResultSetToExpense(ResultSet rs) throws SQLException {
        Expense expense = new Expense();
        expense.setId(rs.getInt("id"));
        expense.setTitle(rs.getString("title"));
        expense.setAmount(rs.getBigDecimal("amount"));
        expense.setCategoryId(rs.getInt("category_id"));
        expense.setExpenseDate(rs.getDate("expense_date"));
        expense.setDescription(rs.getString("description"));
        expense.setCreatedDate(rs.getTimestamp("created_date"));
        return expense;
    }
}