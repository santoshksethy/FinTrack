# 💰 FinTrack - Personal Finance Management API

FinTrack is a secure and scalable backend application built using Spring Boot that helps users manage their financial transactions efficiently. It includes authentication, transaction tracking, search, pagination, and more.

---

## 🚀 Features

* 🔐 JWT-based Authentication & Authorization
* 👤 User Registration & Login
* 💸 Income & Expense Management
* 🔎 Advanced Search API (filters + date range)
* 📄 Pagination & Sorting
* 🗑️ Soft Delete Support
* ⚠️ Global Exception Handling
* 📊 Dashboard APIs (summary insights)
* 📘 Swagger API Documentation

---

## 🛠️ Tech Stack

* **Backend:** Spring Boot (Java 17)
* **Database:** MySQL
* **Security:** Spring Security + JWT
* **ORM:** Spring Data JPA (Hibernate)
* **Build Tool:** Maven
* **API Docs:** Swagger (OpenAPI)
* **Tools:** Lombok, Postman

---

## 📂 Project Structure

```
com.fintrack
│
├── controller        # REST Controllers
├── service           # Business Logic
├── repository        # JPA Repositories
├── entity            # Database Entities
├── dto               # Data Transfer Objects
├── security          # JWT & Security Config
├── exception         # Global Exception Handling
└── config            # Configuration Classes
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone Repository

```
git clone https://github.com/your-username/fintrack.git
cd fintrack
```

---

### 2️⃣ Configure Database

Update `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/fintrack_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 3️⃣ Run Application

```
mvn spring-boot:run
```

Application will start at:

```
http://localhost:8081
```

---

## 📘 API Documentation (Swagger)

Swagger UI:

```
http://localhost:8081/swagger-ui/index.html
```

OpenAPI JSON:

```
http://localhost:8081/v3/api-docs
```

---

## 🔐 Authentication Flow

1. Register user
2. Login → Receive JWT Token
3. Use token in header:

```
Authorization: Bearer <your-token>
```

---

## 🔍 Example APIs

### ➤ Register User

```
POST /auth/register
```

### ➤ Login

```
POST /auth/login
```

### ➤ Add Transaction

```
POST /transactions
```

### ➤ Get All Transactions (Pagination)

```
GET /transactions?page=0&size=10&sort=date,desc
```

### ➤ Search Transactions

```
GET /transactions/search?type=EXPENSE&keyword=food&startDate=2024-01-01&endDate=2024-12-31
```

---

## 🧠 Key Concepts Implemented

* Clean Architecture (Controller → Service → Repository)
* Separation of Concerns
* Exception Handling Strategy
* Secure API Design
* Scalable Query Handling

---

## ⚠️ Error Handling

Example error response:

```
{
  "status": 400,
  "error": "Invalid input"
}
```

---

## 📈 Future Enhancements

* 📊 Analytics Dashboard (charts)
* 📁 Export transactions (PDF/CSV)
* 🔔 Notifications
* 🌐 Deploy on cloud (Render / Railway / AWS)
* 🧪 Unit & Integration Testing

---

## 👨‍💻 Author

**Santosh Kumar Sethy**
Java Full Stack Developer

---

## ⭐ Support

If you like this project, give it a ⭐ on GitHub!

---
