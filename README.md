# Smart Expense Tracker

A full-stack **Personal Expense Tracking Application** built with **Spring Boot**, **MongoDB**, and **React**. Features dynamic expense filtering, monthly analytics with category-wise breakdowns, budget alerts, and a clean dashboard with charts.

---

## What This Project Solves

Managing personal finances is a common challenge. This application helps users:
- **Track daily expenses** with category, amount, date, and payment method
- **Filter expenses** dynamically by category, date range, and amount range
- **View monthly summaries** with total spend, average, highest, and lowest expenses
- **Monitor budget limits** per category with automatic overspend alerts
- **Visualize spending patterns** through pie charts and category breakdowns
- **Manage expense categories** with custom colors, icons, and budget limits

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| **Backend** | Java 21, Spring Boot 3.4.5 |
| **Database** | MongoDB (NoSQL) |
| **Validation** | Jakarta Bean Validation |
| **Frontend** | React 18, Axios, Recharts |
| **Build Tool** | Maven |
| **Styling** | Custom CSS (responsive) |

---

## Architecture

```
┌─────────────────────┐         ┌──────────────────┐
│   React Frontend    │  HTTP   │  Spring Boot API  │
│   (Port 3000)       │ ◄─────► │  (Port 8080)      │
│                     │         │                    │
│  - Dashboard        │         │  Controllers:      │
│  - Expenses List    │         │  - ExpenseController│
│  - Add/Edit Form    │         │  - CategoryController│
│  - Categories Mgmt  │         │  - DashboardController│
│  - Pie Charts       │         │                    │
└─────────────────────┘         │  Services:         │
                                │  - ExpenseServiceImpl │
                                │  - DashboardServiceImpl│
                                │    (Java 8 Showcase)│
                                │                    │
                                │  MongoDB:          │
                                │  - expenses        │
                                │  - categories      │
                                └──────────────────┘
```

---

## Key Features

### 1. Expense CRUD with Dynamic Filtering
- Add expenses with amount, category, description, date, and payment method
- Filter by any combination of: category, date range, min/max amount
- Built using **Java 8 Predicate chaining** for dynamic filter composition

### 2. Monthly Dashboard with Analytics
- Total expenses, transaction count, average, highest, and lowest
- Category-wise percentage breakdown
- Powered by **Java 8 DoubleSummaryStatistics** and **Collectors.groupingBy**

### 3. Budget Management
- Set budget limits per category
- Automatic alerts when spending exceeds budget
- Visual indicators (green = within budget, red = over budget)

### 4. Interactive Charts
- Pie chart showing category-wise spending distribution
- Built with **Recharts** library

### 5. Data Seeding
- Auto-populates 6 categories and 10 sample expenses on first run
- Instant demo without manual data entry

---

## Java 8 Features Demonstrated

This project is a showcase of Java 8 features applied to real business logic:

| Feature | File | Purpose |
|---------|------|---------|
| **Predicate chain** `.and()` | `ExpenseServiceImpl.getAllExpenses()` | Dynamic filter building at runtime |
| **Optional.ofNullable().isPresent()** | `ExpenseServiceImpl.getAllExpenses()` | Null-safe parameter handling |
| **Optional.ifPresent() + Method Ref** | `ExpenseServiceImpl.updateExpense()` | Conditional field updates |
| **Optional.orElseThrow()** | All service impls | Entity-not-found handling |
| **Stream.filter().map().collect()** | `ExpenseServiceImpl` | Pipeline for filtering and DTO conversion |
| **Method reference** `this::mapToDTO` | `ExpenseServiceImpl` | Clean stream mapping |
| **Collectors.groupingBy()** | `DashboardServiceImpl` | Group expenses by category |
| **Collectors.summingDouble()** | `DashboardServiceImpl` | Sum amounts per category |
| **Collectors.counting()** | `DashboardServiceImpl` | Count transactions per category |
| **Collectors.toMap()** | `DashboardServiceImpl` | Build budget limit lookup map |
| **DoubleSummaryStatistics** | `DashboardServiceImpl` | Single-pass min/max/avg/sum/count |
| **entrySet().stream().map()** | `DashboardServiceImpl` | Streaming over Map entries |
| **Comparator.comparing().reversed()** | `DashboardServiceImpl` | Sorting by amount descending |
| **Builder pattern** | All DTOs and Models | Fluent object construction |
| **Lambda in forEach** | `GlobalExceptionHandler` | Processing validation errors |

---

## REST API Endpoints

### Expenses

| Method | Endpoint | Description |
|--------|---------|-------------|
| POST | `/api/v1/expenses` | Create expense |
| GET | `/api/v1/expenses` | Get all (with optional filters) |
| GET | `/api/v1/expenses/{id}` | Get by ID |
| PUT | `/api/v1/expenses/{id}` | Update expense |
| DELETE | `/api/v1/expenses/{id}` | Delete expense |

**Filter parameters** (all optional):
- `category` - Filter by category name
- `startDate` - Start of date range (yyyy-MM-dd)
- `endDate` - End of date range (yyyy-MM-dd)
- `minAmount` - Minimum amount
- `maxAmount` - Maximum amount

Example: `GET /api/v1/expenses?category=Food&startDate=2026-01-01&endDate=2026-01-31&minAmount=100`

### Categories

| Method | Endpoint | Description |
|--------|---------|-------------|
| POST | `/api/v1/categories` | Create category |
| GET | `/api/v1/categories` | Get all categories |
| PUT | `/api/v1/categories/{id}` | Update category |
| DELETE | `/api/v1/categories/{id}` | Delete category |

### Dashboard

| Method | Endpoint | Description |
|--------|---------|-------------|
| GET | `/api/v1/dashboard/summary?month=5&year=2026` | Monthly summary stats |
| GET | `/api/v1/dashboard/category-wise?month=5&year=2026` | Category breakdown |

### Sample API Response - Monthly Summary

```json
{
  "month": 5,
  "year": 2026,
  "totalExpense": 8350.00,
  "totalTransactions": 10,
  "averageExpense": 835.00,
  "highestExpense": 2500.00,
  "lowestExpense": 150.00,
  "categoryBreakdown": [
    {
      "category": "Shopping",
      "totalAmount": 4300.00,
      "transactionCount": 2,
      "percentage": 51.5,
      "budgetLimit": 4000.0,
      "overBudget": true
    },
    {
      "category": "Food",
      "totalAmount": 1650.00,
      "transactionCount": 3,
      "percentage": 19.8,
      "budgetLimit": 5000.0,
      "overBudget": false
    }
  ]
}
```

---

## Prerequisites

- **Java 21** (JDK)
- **Maven 3.8+**
- **MongoDB** (running on port 27017)
- **Node.js 18+** and npm

---

## How to Run

### 1. Start MongoDB
```bash
mongod --dbpath /path/to/data
```

### 2. Start Spring Boot Backend
```bash
cd SmartExpenseTracker
mvn spring-boot:run
```
The app starts on `http://localhost:8080` and auto-seeds sample data.

### 3. Start React Frontend
```bash
cd expense-tracker-ui
npm install
npm start
```
Opens at `http://localhost:3000`

---

## Project Structure

```
SmartExpenseTracker/
├── pom.xml
├── src/main/java/com/expense/tracker/
│   ├── ExpenseTrackerApplication.java
│   ├── controller/
│   │   ├── ExpenseController.java         # CRUD + filter endpoints
│   │   ├── CategoryController.java        # Category management
│   │   └── DashboardController.java       # Analytics endpoints
│   ├── service/
│   │   ├── ExpenseService.java
│   │   ├── CategoryService.java
│   │   └── DashboardService.java
│   ├── service/impl/
│   │   ├── ExpenseServiceImpl.java        ← Predicate chains, Streams
│   │   ├── CategoryServiceImpl.java
│   │   └── DashboardServiceImpl.java      ← Collectors showcase
│   ├── repository/
│   │   ├── ExpenseRepository.java
│   │   └── CategoryRepository.java
│   ├── model/
│   │   ├── Expense.java                   # @Document + @Builder
│   │   └── Category.java
│   ├── dto/
│   │   ├── ExpenseDTO.java                # With @Valid annotations
│   │   ├── ExpenseSummary.java
│   │   └── CategoryWiseSummary.java
│   ├── exception/
│   │   ├── ResourceNotFoundException.java
│   │   └── GlobalExceptionHandler.java    # @RestControllerAdvice
│   └── config/
│       ├── CorsConfig.java
│       └── DataInitializer.java           # Auto-seed demo data
├── src/main/resources/
│   └── application.properties
├── expense-tracker-ui/                    # React Application
│   └── src/
│       ├── pages/
│       │   ├── Dashboard.jsx              # Charts + Summary
│       │   ├── Expenses.jsx               # Filterable table
│       │   ├── AddExpense.jsx             # Add/Edit form
│       │   └── Categories.jsx             # Category management
│       ├── components/
│       │   ├── Navbar.jsx
│       │   ├── SummaryCard.jsx
│       │   ├── CategoryPieChart.jsx
│       │   └── BudgetAlert.jsx
│       └── services/api.js
└── README.md
```

---

## Key Design Decisions

1. **MongoDB over MySQL** — Flexible schema for expenses with varying attributes; no migrations needed for adding fields
2. **Predicate chaining** — Dynamic filtering without writing multiple repository queries or complex SQL
3. **DoubleSummaryStatistics** — Single-pass computation for all summary metrics (count, sum, min, max, avg)
4. **Collectors.groupingBy with downstream** — Category-wise aggregation in a single stream operation
5. **DataInitializer** — Auto-seeded demo data so the app works immediately after startup
6. **@RestControllerAdvice** — Centralized error handling with consistent error response format
7. **Bean Validation** — Input validation at controller level with `@Valid` and custom messages

---

## Author

**Hari Prasad** — Backend Developer | Java | Spring Boot | MongoDB | React

---
