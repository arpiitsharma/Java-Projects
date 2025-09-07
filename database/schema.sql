-- Expense Tracker Database Schema
-- Compatible with MySQL 5.x (2000-2010 era)

-- Create database
CREATE DATABASE IF NOT EXISTS expense_tracker;
USE expense_tracker;

-- Categories table
CREATE TABLE categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255),
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Expenses table
CREATE TABLE expenses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    category_id INT NOT NULL,
    expense_date DATE NOT NULL,
    description TEXT,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(id)
);

-- Create indexes for better performance
CREATE INDEX idx_expense_date ON expenses(expense_date);
CREATE INDEX idx_category_id ON expenses(category_id);
CREATE INDEX idx_amount ON expenses(amount);

-- Insert default categories
INSERT INTO categories (name, description) VALUES
('Food', 'Food and dining expenses'),
('Transportation', 'Travel and commute costs'),
('Entertainment', 'Movies, games, and fun activities'),
('Utilities', 'Electricity, water, internet bills'),
('Healthcare', 'Medical and health related expenses'),
('Shopping', 'Clothing and general purchases'),
('Other', 'Miscellaneous expenses');

-- Insert sample data for testing
INSERT INTO expenses (title, amount, category_id, expense_date, description) VALUES
('Lunch at restaurant', 25.50, 1, '2024-01-15', 'Business lunch meeting'),
('Bus fare', 3.25, 2, '2024-01-15', 'Daily commute'),
('Movie tickets', 18.00, 3, '2024-01-14', 'Weekend entertainment'),
('Electricity bill', 85.75, 4, '2024-01-10', 'Monthly utility payment'),
('Grocery shopping', 67.30, 1, '2024-01-12', 'Weekly groceries');