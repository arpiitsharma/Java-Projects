# Expense Tracker Application

A Java web application for tracking personal expenses, built using classic 2000-2010 era technologies and patterns.

## Features

- ✅ **Expense Management**: Add, edit, delete, and view expenses
- ✅ **Category System**: Organize expenses by categories (Food, Transportation, etc.)
- ✅ **Database Storage**: SQLite database with proper schema
- ✅ **Clean Architecture**: Model-DAO-Servlet pattern
- ✅ **Currency Support**: BigDecimal for precise financial calculations

## Technology Stack

- **Backend**: Java (JDK 8+)
- **Database**: SQLite
- **Web Framework**: Java Servlets & JSP
- **Architecture**: MVC Pattern with DAO Layer
- **Build Tool**: Maven (planned)

## Project Structure

```
Expense_Tracker_Application/
├── database/
│   ├── sqlite-schema.sql      # Database schema
│   └── expense_tracker.db     # SQLite database
├── src/main/java/com/expensetracker/
│   ├── model/                 # Data models
│   │   ├── Category.java
│   │   └── Expense.java
│   ├── dao/                   # Data Access Objects
│   │   ├── CategoryDAO.java
│   │   └── ExpenseDAO.java
│   ├── utils/                 # Utility classes
│   │   ├── DatabaseConnection.java
│   │   └── CurrencyConverter.java
│   └── servlets/              # Web controllers (planned)
└── src/main/webapp/           # Web resources
    ├── css/
    ├── js/
    └── jsp/
```

## Current Progress

### ✅ Completed
- **Model Classes**: Category and Expense with JavaBean conventions
- **DAO Layer**: Complete CRUD operations for both entities
- **Database Schema**: SQLite with proper indexes and sample data
- **Utility Classes**: Database connection management

### 🚧 In Progress
- Servlet controllers for web interface
- JSP pages for frontend
- CSS styling and JavaScript interactions

## Getting Started

### Prerequisites
- Java JDK 8 or higher
- SQLite JDBC driver
- Web server (Tomcat recommended)

### Setup
1. Clone the repository
2. Set up the database using `database/sqlite-schema.sql`
3. Configure your web server
4. Deploy the application

## Database Schema

### Categories Table
- `id` (Primary Key)
- `name` (Unique)
- `description`
- `created_date`

### Expenses Table
- `id` (Primary Key)
- `title`
- `amount` (DECIMAL for precision)
- `category_id` (Foreign Key)
- `expense_date`
- `description`
- `created_date`

## Usage Examples

```java
// Create new expense
ExpenseDAO expenseDAO = new ExpenseDAO();
Expense expense = new Expense("Lunch", new BigDecimal("25.50"), 1, new Date());
expenseDAO.save(expense);

// Get all expenses
List<Expense> expenses = expenseDAO.findAll();

// Get expenses by category
List<Expense> foodExpenses = expenseDAO.findByCategory(1);
```

## Contributing

This project follows 2000-2010 era Java web development patterns for educational purposes. Contributions are welcome!

## License

This project is open source and available under the [MIT License](LICENSE).

## Author

**Arpit Sharma**
- GitHub: [@arpiitsharma](https://github.com/arpiitsharma)