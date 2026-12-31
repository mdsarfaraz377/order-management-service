# Order Management System

A microservices-based Order Management System developed using Java and Spring Boot. The application is divided into independent services to manage users, products, orders, and payments.

## Project Overview

This project follows a microservices architecture in which each service manages a specific business responsibility and maintains its own application logic and database configuration.

## Architecture

```text
              Order Management System
                         |
       +-----------------+-----------------+
       |                 |                 |
  User Service     Product Service    Order Service
       |                 |                 |
    MySQL              MySQL             MySQL
                         |
                  Payment Service
                         |
                       MySQL
```

### Microservices

| Service | Responsibility | Port |
|---|---|---|
| User Service | User registration and management | 8081 |
| Product Service | Product management | 8082 |
| Order Service | Order and order-item management | Verify configuration |
| Payment Service | Payment processing and status management | 8084 |

## Technology Stack

- **Language:** Java 25
- **Framework:** Spring Boot 4.2.1
- **Database:** MySQL 8
- **ORM:** Hibernate
- **Persistence:** Spring Data JPA
- **Validation:** Jakarta Bean Validation
- **Build Tool:** Maven
- **API Testing:** Postman
- **IDE:** IntelliJ IDEA
- **Version Control:** Git and GitHub

## Project Structure

```text
order-management-system/
│
├── user-service/
│   ├── src/main/java/
│   ├── src/main/resources/
│   └── pom.xml
│
├── product-service/
│   ├── src/main/java/
│   ├── src/main/resources/
│   └── pom.xml
│
├── order-service/
│   ├── src/main/java/
│   ├── src/main/resources/
│   └── pom.xml
│
├── payment-service/
│   ├── src/main/java/
│   ├── src/main/resources/
│   └── pom.xml
│
└── README.md
```

## Database Configuration

The application uses MySQL databases.

Create the databases in MySQL before starting the services. Use the database names configured in each service's `application.properties`.

Example:

```sql
CREATE DATABASE order_management_user_db;
CREATE DATABASE order_management_product_db;
CREATE DATABASE order_management_payment_db;
```

Create the order-service database using its configured database name as well.

Configure database credentials using environment variables rather than committing passwords to GitHub.

Example configuration:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Running the Application

### Prerequisites

- Java 25
- Maven
- MySQL 8
- IntelliJ IDEA (optional)

### Step 1: Clone the repository

```bash
git clone https://github.com/mdsarfaraz377/order-management-service.git
```

### Step 2: Navigate to the project

```bash
cd order-management-service
```

### Step 3: Start MySQL

Ensure that your MySQL server is running and the required databases exist.

### Step 4: Run each microservice

Open a separate terminal for each service.

**User Service**

```bash
cd user-service
mvn spring-boot:run
```

**Product Service**

```bash
cd product-service
mvn spring-boot:run
```

**Order Service**

```bash
cd order-service
mvn spring-boot:run
```

**Payment Service**

```bash
cd payment-service
mvn spring-boot:run
```

## API Documentation

The following endpoint paths should be filled in after verifying the controller mappings in each service.

| Service | API operations |
|---|---|
| User Service | Create, retrieve, update and delete users |
| Product Service | Create, retrieve, update and delete products |
| Order Service | Create and retrieve orders |
| Payment Service | Create and retrieve payments |

API testing is performed using Postman.

## Future Enhancements

- Spring Security and JWT authentication
- Inter-service communication
- API Gateway
- Service discovery
- Centralized configuration
- Docker containerization
- Kafka-based asynchronous communication
- Distributed tracing
- CI/CD pipeline

## Author

**Md Sarfaraz**

Java Backend Developer

GitHub: https://github.com/mdsarfaraz377

---

If you find this project useful, feel free to star the repository!
