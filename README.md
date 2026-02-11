# Expense_Tracker
# 💰 Expense Tracker

A simple, modern expense tracking application built with Spring Boot and PostgreSQL.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15+-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)

## ✨ Features

- ➕ **Add Expenses** - Track your spending with date, category, amount, and description
- 📋 **View Expenses** - See all your expenses in a beautiful, responsive table
- 📊 **Statistics** - Get insights with total spending and category breakdowns
- 🗑️ **Delete Expenses** - Remove expenses you no longer need
- 🎨 **Modern UI** - Clean, responsive design with Thymeleaf templates
- 🔌 **REST API** - Full REST API for programmatic access

## 🚀 Quick Start

### Prerequisites

- **Java 21+** - [Download](https://openjdk.org/)
- **Maven 3.8+** - [Download](https://maven.apache.org/)
- **PostgreSQL 15+** - [Download](https://www.postgresql.org/download/)

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/expense-tracker.git
cd expense-tracker
```

### 2. Set Up PostgreSQL Database

```sql
CREATE DATABASE expensedb;
```

### 3. Configure Environment Variables

Set these environment variables or update `src/main/resources/application.yml`:

```bash
export DATABASE_URL=jdbc:postgresql://localhost:5432/expensedb
export DATABASE_USERNAME=postgres
export DATABASE_PASSWORD=yourpassword
```

### 4. Build and Run

**For local development (H2 in-memory database):**
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

**For production (PostgreSQL required):**
```bash
mvn clean install
mvn spring-boot:run
```

### 5. Access the Application

- **Web UI**: http://localhost:8080
- **REST API**: http://localhost:8080/api/expenses

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/expenses` | List all expenses |
| `POST` | `/api/expenses` | Add a new expense |
| `GET` | `/api/expenses/{id}` | Get expense by ID |
| `DELETE` | `/api/expenses/{id}` | Delete an expense |
| `GET` | `/api/expenses/stats` | Get spending statistics |

### Example: Add Expense

```bash
curl -X POST http://localhost:8080/api/expenses \
  -H "Content-Type: application/json" \
  -d '{
    "date": "2024-02-01",
    "category": "Food",
    "amount": 25.50,
    "description": "Lunch"
  }'
```

### Example: Get Statistics

```bash
curl http://localhost:8080/api/expenses/stats
```

Response:
```json
{
  "total_expenses": 5,
  "total_amount": 150.75,
  "by_category": {
    "Food": 75.50,
    "Transport": 45.00
  }
}
```

## 🏗️ Project Structure

```
expense-tracker/
├── src/
│   ├── main/
│   │   ├── java/com/expenseagent/
│   │   │   ├── ExpenseAgentApplication.java
│   │   │   ├── api/
│   │   │   │   ├── ExpenseController.java
│   │   │   │   ├── WebController.java
│   │   │   │   └── ExpenseRequest.java
│   │   │   └── core/
│   │   │       ├── Expense.java
│   │   │       ├── ExpenseAgent.java
│   │   │       └── ExpenseRepository.java
│   │   └── resources/
│   │       ├── application.yml
│   │       └── templates/index.html
│   └── test/
├── pom.xml
└── README.md
```

## ⚙️ Configuration

| Variable | Description | Default |
|----------|-------------|---------|
| `DATABASE_URL` | PostgreSQL connection URL | `jdbc:postgresql://localhost:5432/expensedb` |
| `DATABASE_USERNAME` | Database username | `postgres` |
| `DATABASE_PASSWORD` | Database password | `postgres` |
| `PORT` | Server port | `8080` |

## 🧪 Testing

```bash
mvn test
```

Tests use H2 in-memory database automatically.

## 📦 Build for Production

```bash
mvn clean package -DskipTests
java -jar target/expense-optimization-agent-1.0.0.jar
```

## 🛠️ Tech Stack

- **Backend**: Spring Boot 3.2.0, Java 21
- **Database**: PostgreSQL with Hibernate/JPA
- **Frontend**: Thymeleaf, HTML5, CSS3
- **Build**: Maven
- **Testing**: JUnit 5, Spring Boot Test

## 📄 License

MIT License

---

Made with ❤️ using Spring Boot
