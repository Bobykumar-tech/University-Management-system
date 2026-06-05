# 🎓 College Management System
### B.Tech CSE Final Year Project

A full-stack web application built using **Spring Boot 3**, **Thymeleaf**, **Spring Security**, and **MySQL**.

---

## 🛠️ Tech Stack

| Layer       | Technology                        |
|-------------|-----------------------------------|
| Backend     | Spring Boot 3.2, Spring MVC       |
| Frontend    | Thymeleaf, Bootstrap 5, FontAwesome |
| Security    | Spring Security 6, BCrypt         |
| Database    | MySQL 8                           |
| ORM         | Spring Data JPA, Hibernate        |
| Build Tool  | Maven                             |
| Java        | Java 17                           |

---

## 📦 Modules

- ✅ Authentication (Login/Logout with roles)
- ✅ Student Management (CRUD)
- ✅ Teacher Management (CRUD)
- ✅ Course/Subject Management
- ✅ Attendance Tracking
- ✅ Result/Marks Management

---

## 🚀 Setup Instructions

### Prerequisites
- Java 17+
- MySQL 8+
- Maven 3.8+
- IntelliJ IDEA / Eclipse / VS Code

### Step 1: Clone / Extract Project
```
cd college-management
```

### Step 2: Configure Database
Open `src/main/resources/application.properties` and update:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/college_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### Step 3: Run the Application
```bash
mvn spring-boot:run
```

### Step 4: Open Browser
```
http://localhost:8080/login
```

---

## 🔑 Default Login Credentials

| Role    | Username  | Password     |
|---------|-----------|--------------|
| Admin   | admin     | admin123     |
| Teacher | teacher1  | teacher123   |
| Student | student1  | student123   |

---

## 🗂️ Project Structure

```
src/
├── main/
│   ├── java/com/college/
│   │   ├── config/         # Security configuration
│   │   ├── controller/     # MVC Controllers
│   │   ├── entity/         # JPA Entities
│   │   ├── repository/     # Spring Data Repositories
│   │   └── service/        # Business Logic
│   └── resources/
│       ├── templates/      # Thymeleaf HTML Templates
│       └── application.properties
└── pom.xml
```

---

## 📸 Features

- Role-based access control (ADMIN, TEACHER, STUDENT)
- BCrypt password encoding
- Flash messages for success/error feedback
- Responsive UI with Bootstrap 5
- Form validation
- Clean dashboard with stats

---

## 👨‍💻 Developer Notes

- Default users are auto-created on first run via `CommandLineRunner`
- Tables are auto-created by Hibernate (`ddl-auto=update`)
- No manual SQL needed — just configure DB password and run!
