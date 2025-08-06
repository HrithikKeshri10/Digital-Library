# Digital Library Management System

A comprehensive Spring Boot application for managing a digital library with features for book management, user administration, and transaction handling.

## 📚 Overview

The Digital Library Management System is a RESTful web service built with Spring Boot that provides a complete solution for library management. It supports user authentication, book cataloging, transaction management, and fine calculation for overdue returns.

## ✨ Features

- **User Management**
  - Student and Admin user roles
  - User registration and authentication
  - Role-based access control
  - User search and filtering capabilities

- **Book Management**
  - Add new books with author information
  - Book categorization (Educational, Historical)
  - Search books by various filters
  - Track book availability

- **Transaction Management**
  - Issue books to users
  - Return book functionality
  - Automatic fine calculation for overdue returns
  - Transaction history tracking

- **Security**
  - Spring Security integration
  - Password encryption using BCrypt
  - Role-based endpoint access control

- **Caching**
  - Redis integration for user details caching
  - Improved performance for frequent queries

- **Logging & Monitoring**
  - AOP-based request/response logging
  - Service parameter tracking

## 🛠️ Tech Stack

- **Backend Framework:** Spring Boot 3.3.5
- **Language:** Java 21
- **Database:** MySQL, H2 (for testing)
- **Cache:** Redis
- **Security:** Spring Security
- **ORM:** Spring Data JPA/Hibernate
- **Build Tool:** Maven
- **Testing:** JUnit, Mockito, Spring Boot Test

## 📋 Prerequisites

Before running this application, ensure you have the following installed:

- Java 21 or higher
- Maven 3.9.9 or higher
- MySQL 8.0 or higher
- Redis Server
- Git

## 🚀 Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/HrithikKeshri10/Digital-Library.git
cd Digital-Library
```

### 2. Configure MySQL Database

Create a MySQL database:

```sql
CREATE DATABASE digitalLibrary;
```

Update the database credentials in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/digitalLibrary?createDatabaseIfNotExist=true
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Configure Redis

Ensure Redis is running on your system. Update Redis configuration in `application.properties` if needed:

```properties
redis.host=localhost
redis.port=6379
redis.password=your_redis_password
```

### 4. Build the Application

```bash
./mvnw clean install
```

### 5. Run the Application

```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

## 📡 API Endpoints

### User Management

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| POST | `/user/addStudent` | Register a new student | Public |
| POST | `/user/addAdmin` | Register a new admin | Public |
| GET | `/user/filter` | Filter users by criteria | Admin/Student |

### Book Management

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| POST | `/book/addBook` | Add a new book | Admin |
| GET | `/book/filter` | Search books with filters | Admin/Student |

### Transaction Management

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| POST | `/txn/issue` | Issue a book to a user | Admin |
| PUT | `/txn/return` | Return a borrowed book | Admin |

## 📝 API Request Examples

### Register a Student

```json
POST /user/addStudent
{
    "userName": "John Doe",
    "userEmail": "john@example.com",
    "userAddress": "123 Main St",
    "userPhone": "1234567890",
    "password": "securePassword123"
}
```

### Add a Book

```json
POST /book/addBook
{
    "bookTitle": "Spring Boot in Action",
    "securityAmount": 50.0,
    "bookType": "EDUCATIONAL",
    "bookNo": "ISBN123456",
    "authorName": "Craig Walls",
    "authorEmail": "craig@example.com"
}
```

### Issue a Book

```json
POST /txn/issue
{
    "userEmail": "john@example.com",
    "bookNo": "ISBN123456"
}
```

### Return a Book

```json
PUT /txn/return
{
    "bookNo": "ISBN123456",
    "txnId": "transaction-uuid",
    "userEmail": "john@example.com"
}
```

## 🗄️ Database Schema

### User Table
- id (Primary Key)
- name
- email (Unique)
- phoneNo (Unique)
- address
- userStatus (ACTIVE, INACTIVE, BLOCKED)
- userType (STUDENT, ADMIN)
- password (Encrypted)
- authorities

### Book Table
- id (Primary Key)
- title
- bookNo (Unique)
- bookType (EDUCATIONAL, HISTORICAL)
- securityAmount
- user_id (Foreign Key - current holder)
- author_id (Foreign Key)

### Author Table
- id (Composite Primary Key)
- email (Composite Primary Key, Unique)
- name

### Transaction Table
- id (Primary Key)
- txnId (Unique)
- txnStatus (ISSUED, RETURNED, FINED, LOST)
- settlementAmount
- issuedOn
- submittedOn
- user_id (Foreign Key)
- book_id (Foreign Key)

## ⚙️ Configuration

Key configuration properties in `application.properties`:

```properties
# Application
spring.application.name=digitalLibrary

# Database
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Business Rules
user.valid.days=14        # Days before fine applies
user.delayed.fine=1        # Fine per day in currency

# Security Authorities
student.authority=STUDENT
admin.authority=ADMIN

# Redis Cache
redis.user.details.timeout=10  # Hours
```

## 🔒 Security

The application uses Spring Security with the following configuration:

- **Public Endpoints:**
  - `/user/addStudent`
  - `/user/addAdmin`

- **Student/Admin Access:**
  - `/user/filter`
  - `/book/filter`

- **Admin Only:**
  - `/book/addBook`
  - `/txn/issue`
  - `/txn/return`

## 🧪 Testing

Run the test suite:

```bash
./mvnw test
```

The project includes:
- Unit tests for models and repositories
- Service layer tests with Mockito
- Controller tests with MockMvc
- H2 in-memory database for testing

## 📂 Project Structure

```
digitalLibrary/
├── src/
│   ├── main/
│   │   ├── java/com/example/digitallibrary/
│   │   │   ├── aspects/          # AOP aspects for logging
│   │   │   ├── configuration/    # Spring configuration
│   │   │   ├── controller/       # REST controllers
│   │   │   ├── dto/              # Data Transfer Objects
│   │   │   ├── enums/            # Enumerations
│   │   │   ├── exception/        # Custom exceptions
│   │   │   ├── exceptionHandlers/# Global exception handlers
│   │   │   ├── model/            # JPA entities
│   │   │   ├── repository/       # Data repositories
│   │   │   └── service/          # Business logic
│   │   └── resources/
│   │       └── application.properties
│   └── test/                     # Test files
├── .gitignore
├── pom.xml
└── README.md
```

## 🎯 Features in Detail

### Fine Calculation System
- Books can be borrowed for 14 days without penalty
- After 14 days, a fine of ₹1 per day is applied
- Fine is deducted from the security amount upon return

### Caching Strategy
- User details are cached in Redis for 10 hours
- Reduces database load for authentication queries

### Aspect-Oriented Programming
- Request/Response logging for all controller methods
- Service parameter tracking for transaction creation

## 👨‍💻 Author

**Hrithik Keshri**
- GitHub: [@HrithikKeshri10](https://github.com/HrithikKeshri10)

---

Made with ❤️ by Hrithik Keshri
