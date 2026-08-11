# 💸 Student Expense Tracker

A full-stack web application for tracking student expenses, built with **Java Spring Boot 3**,
**Spring MVC**, **Spring REST**, **Spring Data JPA**, **MySQL**, and **Bootstrap 5**, and tested
with **JUnit 5 + Mockito**.

> Built as a portfolio project aligned with Cognizant Digital Nurture 5.0 – Java FSE Track requirements.

---

## 🛠️ Tech Stack

| Layer            | Technology                                       |
|------------------|---------------------------------------------------|
| Backend          | Java 25, Spring Boot 3.5.0, Spring MVC             |
| REST API         | Spring REST (`@RestController`), DTOs             |
| Persistence      | Spring Data JPA / Hibernate, MySQL 8               |
| Validation       | Bean Validation (`@Valid`) + a global exception handler |
| Frontend         | HTML5, CSS3, Bootstrap 5, JavaScript (SPA)         |
| Testing          | JUnit 5, Mockito, JaCoCo (coverage)                |
| Logging          | SLF4J + Logback                                    |
| Version Control  | Git                                                |

---

## ✨ Features

- ✅ **Full CRUD** — add, view, edit, and delete expenses
- ✅ **Category filtering** — filter expenses by category
- ✅ **Monthly summary** — total spend and breakdown by category
- ✅ **Responsive UI** — works on mobile and desktop
- ✅ **REST API** — clean JSON endpoints with correct HTTP status codes, request/response DTOs
- ✅ **Centralized error handling** — a `@RestControllerAdvice` maps validation, not-found, and
  bad-request cases to consistent JSON error bodies (`{ error, fields }` for validation failures)
- ✅ **Input validation** — both frontend and backend (`@Valid` + bean validation)
- ✅ **Logging** — SLF4J at service and controller layers
- ✅ **Tests** — service, mapper, and controller (web-layer) tests with JUnit 5 + Mockito
- ✅ **Code coverage** — JaCoCo plugin configured

---

## 🏗️ Architecture

Requests flow `controller → service → repository → MySQL`. `ExpenseController` handles HTTP and
delegates validation/business rules to `ExpenseService`, which works entirely in terms of DTOs
(`ExpenseRequest` in, `ExpenseResponse` out) and uses `ExpenseMapper` to convert to/from the JPA
entities (`Expense`, `Category`). `ExpenseRepository` / `CategoryRepository` are Spring Data JPA
repositories. A `GlobalExceptionHandler` (`@RestControllerAdvice`) centralizes exception-to-HTTP
mapping so controllers stay thin. The layers are split for separation of concerns and so the
service can be unit-tested with Mockito without a database. The frontend is a static
Bootstrap / vanilla-JS SPA (`static/index.html`) that calls the `/api` REST endpoints directly —
it is **not** server-rendered.

---

## 📁 Project Structure

```
expense-track/
├── src/
│   ├── main/
│   │   ├── java/com/shyam/expensetracker/
│   │   │   ├── ExpenseTrackerApplication.java   # Main class
│   │   │   ├── controller/
│   │   │   │   ├── ExpenseController.java        # REST endpoints (DTO in/out)
│   │   │   │   └── WebController.java            # Serves the SPA shell
│   │   │   ├── dto/
│   │   │   │   ├── ExpenseRequest.java           # Inbound payload + validation
│   │   │   │   └── ExpenseResponse.java          # Outbound shape
│   │   │   ├── mapper/
│   │   │   │   └── ExpenseMapper.java            # Entity <-> DTO conversion
│   │   │   ├── exception/
│   │   │   │   └── GlobalExceptionHandler.java   # Centralized error responses
│   │   │   ├── service/
│   │   │   │   └── ExpenseService.java           # Business logic
│   │   │   ├── repository/
│   │   │   │   ├── ExpenseRepository.java        # Spring Data JPA
│   │   │   │   └── CategoryRepository.java
│   │   │   └── model/
│   │   │       ├── Expense.java                  # JPA entity
│   │   │       └── Category.java                 # JPA entity
│   │   └── resources/
│   │       ├── application.properties            # env-driven config (no secrets)
│   │       ├── schema.sql                        # DB DDL + category seed
│   │       ├── data.sql                          # dev-only sample expenses
│   │       └── static/
│   │           └── index.html                    # Frontend (Bootstrap SPA)
│   └── test/
│       └── java/com/shyam/expensetracker/
│           ├── controller/
│           │   └── ExpenseControllerTest.java    # Web-layer tests
│           ├── mapper/
│           │   └── ExpenseMapperTest.java
│           └── service/
│               └── ExpenseServiceTest.java       # JUnit 5 + Mockito tests
├── pom.xml
└── README.md
```

> `application-local.properties` holds real local credentials and is **gitignored** — it is
> never committed.

---

## 🗄️ REST API Endpoints

| Method   | Endpoint                     | Description               |
|----------|-------------------------------|---------------------------|
| `GET`    | `/api/expenses`               | Get all expenses          |
| `GET`    | `/api/expenses?categoryId=1`  | Filter by category        |
| `GET`    | `/api/expenses/{id}`          | Get single expense        |
| `POST`   | `/api/expenses`               | Create new expense        |
| `PUT`    | `/api/expenses/{id}`          | Update expense            |
| `DELETE` | `/api/expenses/{id}`          | Delete expense → `204 No Content` |
| `GET`    | `/api/categories`             | List all categories       |
| `GET`    | `/api/summary`                | Monthly total + breakdown |

Validation failures return `400` with a structured body:

```json
{
  "error": "Validation failed",
  "fields": { "title": "must not be blank", "amount": "must be greater than or equal to 0.01" }
}
```

---

## ⚙️ Setup & Run Locally

### Prerequisites
- Java 25+
- Maven 3.8+
- MySQL 8.0+

### 1. Clone the repo
```bash
git clone https://github.com/ShyamSundar2705/expense-track.git
cd expense-track
```

### 2. Set up the database
```bash
mysql -u root -p < src/main/resources/schema.sql
# Optional: sample rows for local testing (dev seed only, not for production)
mysql -u root -p expense_tracker < src/main/resources/data.sql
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
or create `src/main/resources/application-local.properties` (gitignored) with the same three
properties and run with the `local` profile:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=local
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

## 📸 Screenshots

> *Add a screenshot of the running app here (`docs/screenshot.png`) — a repo with no visual reads as unfinished.*

---

## 👨‍💻 Author

**Shyam Sundar** · [LinkedIn](https://www.linkedin.com/in/arshyamsundar) · [GitHub](https://github.com/ShyamSundar2705)
