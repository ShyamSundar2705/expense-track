# 💸 Student Expense Tracker

A full-stack web application for tracking student expenses, built with **Java Spring Boot**, **Spring MVC**, **Spring REST**, **JDBC**, **MySQL**, **Bootstrap 5**, and tested with **JUnit 5 + Mockito**.

> Built as a portfolio project aligned with Cognizant Digital Nurture 5.0 – Java FSE Track requirements.

---

## 🚀 Live Demo

> **[https://your-app-name.railway.app](https://your-app-name.railway.app)** ← Update after deployment

---

## 🛠️ Tech Stack

| Layer        | Technology                              |
|--------------|-----------------------------------------|
| Backend      | Java 17, Spring Boot 3.2, Spring MVC   |
| REST API     | Spring REST (RestController)            |
| Database     | MySQL 8, JDBC (JdbcTemplate)            |
| Frontend     | HTML5, CSS3, Bootstrap 5, JavaScript    |
| Testing      | JUnit 5, Mockito, JaCoCo (coverage)    |
| Logging      | SLF4J + Logback                         |
| Deployment   | Railway (backend + DB), GitHub          |
| Version Ctrl | Git                                     |

---

## ✨ Features

- ✅ **Full CRUD** — Add, view, edit, and delete expenses
- ✅ **Category filtering** — Filter expenses by category
- ✅ **Monthly summary** — Total spend and breakdown by category
- ✅ **Responsive UI** — Works on mobile and desktop
- ✅ **REST API** — Clean JSON endpoints with proper HTTP status codes
- ✅ **Input validation** — Both frontend and backend validation
- ✅ **Logging** — SLF4J logging at service and controller layers
- ✅ **Unit tests** — 12 test cases with JUnit 5 + Mockito
- ✅ **Code coverage** — JaCoCo plugin configured

---

## 📁 Project Structure

```
expense-tracker/
├── src/
│   ├── main/
│   │   ├── java/com/shyam/expensetracker/
│   │   │   ├── ExpenseTrackerApplication.java   # Main class
│   │   │   ├── controller/
│   │   │   │   ├── ExpenseController.java        # REST endpoints
│   │   │   │   └── WebController.java            # Spring MVC (serves UI)
│   │   │   ├── service/
│   │   │   │   └── ExpenseService.java           # Business logic
│   │   │   ├── repository/
│   │   │   │   ├── ExpenseRepository.java        # JDBC data access
│   │   │   │   └── CategoryRepository.java
│   │   │   └── model/
│   │   │       ├── Expense.java
│   │   │       └── Category.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── schema.sql                        # DB setup script
│   │       └── static/
│   │           └── index.html                   # Frontend (Bootstrap)
│   └── test/
│       └── java/com/shyam/expensetracker/
│           └── service/
│               └── ExpenseServiceTest.java       # JUnit + Mockito tests
├── pom.xml
├── railway.toml
└── README.md
```

---

## 🗄️ REST API Endpoints

| Method   | Endpoint                  | Description              |
|----------|---------------------------|--------------------------|
| `GET`    | `/api/expenses`           | Get all expenses         |
| `GET`    | `/api/expenses?categoryId=1` | Filter by category    |
| `GET`    | `/api/expenses/{id}`      | Get single expense       |
| `POST`   | `/api/expenses`           | Create new expense       |
| `PUT`    | `/api/expenses/{id}`      | Update expense           |
| `DELETE` | `/api/expenses/{id}`      | Delete expense           |
| `GET`    | `/api/categories`         | List all categories      |
| `GET`    | `/api/summary`            | Monthly total + breakdown|

---

## ⚙️ Setup & Run Locally

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8.0+

### 1. Clone the repo
```bash
git clone https://github.com/ShyamSundar2705/expense-tracker.git
cd expense-tracker
```

### 2. Set up the database
```bash
mysql -u root -p < src/main/resources/schema.sql
```

### 3. Configure database credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/expense_tracker
spring.datasource.username=root
spring.datasource.password=your_password
```

### 4. Run the app
```bash
mvn spring-boot:run
```

### 5. Open in browser
```
http://localhost:8080
```

### 6. Run tests
```bash
mvn test
```

### 7. Generate coverage report
```bash
mvn verify
# Report at: target/site/jacoco/index.html
```

---

## ☁️ Deploy to Railway (Free)

1. Push project to GitHub
2. Go to [railway.app](https://railway.app) → New Project → Deploy from GitHub
3. Add a **MySQL** plugin in Railway dashboard
4. Set environment variables:
   ```
   DATABASE_URL=jdbc:mysql://<host>:<port>/railway
   DATABASE_USERNAME=root
   DATABASE_PASSWORD=<from railway>
   ```
5. Railway auto-builds and deploys. Your live URL appears in the dashboard.

---

## 📸 Screenshots

> *(Add screenshots here after running the app)*

---

## 👨‍💻 Author

**Shyam Sundar** · [LinkedIn](https://www.linkedin.com/in/arshyamsundar) · [GitHub](https://github.com/ShyamSundar2705)
"# expense-track" 
