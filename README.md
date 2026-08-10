# 💸 Student Expense Tracker

A full-stack web application for tracking student expenses, built with **Java Spring Boot**, **Spring MVC**, **Spring REST**, **JDBC**, **MySQL**, **Bootstrap 5**, and tested with **JUnit 5 + Mockito**.

> Built as a portfolio project aligned with Cognizant Digital Nurture 5.0 – Java FSE Track requirements.

---

---

## 🛠️ Tech Stack

| Layer        | Technology                              |
|--------------|-----------------------------------------|
| Backend      | Java 25, Spring Boot 3.5.0, Spring MVC   |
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

## 🏗️ Architecture

Requests flow `controller → service → repository → MySQL`: `ExpenseController` handles
HTTP and validation, `ExpenseService` holds business logic, and `ExpenseRepository`/
`CategoryRepository` own the SQL. The layers are split for separation of concerns and so
the service layer can be unit-tested with Mockito without a database. The frontend is a
static Bootstrap/vanilla-JS SPA (`static/index.html`) that calls the `/api` REST endpoints
directly — it is not server-rendered.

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
- Java 25+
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
# Optional: sample rows for local testing (dev seed only, not for production)
mysql -u root -p < src/main/resources/data.sql
```

### 3. Configure database credentials
`application.properties` reads `DATABASE_URL`, `DATABASE_USERNAME`, and `DATABASE_PASSWORD`
from the environment — there are no defaults, so credentials never live in source. Either
export them:
```bash
export DATABASE_URL=jdbc:mysql://localhost:3306/expense_tracker
export DATABASE_USERNAME=root
export DATABASE_PASSWORD=your_password
```
or create `src/main/resources/application-local.properties` (gitignored) with the same
three properties and run with `--spring.profiles.active=local`.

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
