# Spring Boot Store API

A comprehensive e-commerce RESTful API built with Spring Boot 3.4.1, providing authentication, product management, shopping cart functionality, and user management.

## Table of Contents
- [Technologies](#technologies)
- [Prerequisites](#prerequisites)
- [Setup and Installation](#setup-and-installation)
- [Database Migration](#database-migration)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
  - [Authentication API](#authentication-api)
  - [Product API](#product-api)
  - [Cart API](#cart-api)
  - [User API](#user-api)
  - [Admin API](#admin-api)
  - [Message API](#message-api)
- [Security](#security)
- [Entity Model](#entity-model)

## Technologies

- **Java 17**
- **Spring Boot 3.4.1**
- **Spring Data JPA**
- **Spring Security**
- **JWT Authentication**
- **MySQL Database**
- **Flyway Migration**
- **MapStruct**
- **Lombok**
- **Swagger/OpenAPI Documentation**
- **Spring Validation**
- **Thymeleaf**

## Prerequisites

- Java 17 or higher
- MySQL Database
- Maven

## Setup and Installation

1. Clone the repository
```bash
git clone https://your-repository-url/store-api.git
cd store-api
```

2. Configure MySQL database connection in `application.yaml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/store_api?createDatabaseIfNotExist=true
    username: root
    password: your_password
```

3. Set up JWT secret in environment variables or .env file:
```
JWT_SECRET=your_secret_key_here
```

## Database Migration

The project uses Flyway for database migrations. Migrations are located in `src/main/resources/db/migration/`.

Run migrations manually:
```bash
mvn flyway:migrate
```

## Running the Application

Use Maven to run the application:
```bash
mvn spring-boot:run
```

Or build and run the JAR file:
```bash
mvn clean package
java -jar target/store-0.0.1-SNAPSHOT.jar
```

The application will start at: http://localhost:8080

## API Documentation

API documentation is available with Swagger UI at: http://localhost:8080/swagger-ui.html when the application is running.

### Authentication API

| Method | Endpoint | Description | Request Body | Response |
|--------|----------|-------------|-------------|----------|
| POST | `/auth/login` | Authenticate user and get JWT token | `{ "email": "user@example.com", "password": "password" }` | `{ "token": "jwt_token" }` |
| POST | `/auth/refresh` | Refresh JWT token using refresh token from HTTP-only cookie | - | `{ "token": "new_jwt_token" }` |

### Product API

| Method | Endpoint | Description | Request Body | Response |
|--------|----------|-------------|-------------|----------|
| GET | `/products` | Get all products | - | Array of product objects |
| GET | `/products?categoryId={id}` | Get products by category | - | Array of product objects |
| GET | `/products/{id}` | Get product by ID | - | Product object |
| POST | `/products` | Create a new product | Product object | Created product |
| PUT | `/products/{id}` | Update a product | Product object | Updated product |
| DELETE | `/products/{id}` | Delete a product | - | No content (204) |

### Cart API

| Method | Endpoint | Description | Request Body | Response |
|--------|----------|-------------|-------------|----------|
| POST | `/carts` | Create a new shopping cart | - | Cart object with UUID |
| GET | `/carts/{cartId}` | Get cart by ID | - | Cart object with items |
| POST | `/carts/{cartId}/items` | Add item to cart | `{ "productId": 1 }` | Cart item object |
| PUT | `/carts/{cartId}/items/{productId}` | Update cart item quantity | `{ "quantity": 2 }` | Updated cart item |
| DELETE | `/carts/{cartId}/items/{productId}` | Remove item from cart | - | No content (204) |
| DELETE | `/carts/{cartId}/items` | Clear cart | - | No content (204) |

### User API

| Method | Endpoint | Description | Request Body | Response |
|--------|----------|-------------|-------------|----------|
| GET | `/users` | Get all users | - | Array of user objects |
| GET | `/users?sort={field}` | Get sorted users | - | Array of sorted user objects |
| GET | `/users/{id}` | Get user by ID | - | User object |
| POST | `/users` | Register a new user | User registration object | Created user |
| PUT | `/users/{id}` | Update user | User update object | Updated user |
| PATCH | `/users/{id}/password` | Change user password | `{ "currentPassword": "old", "newPassword": "new" }` | Success message |
| DELETE | `/users/{id}` | Delete a user | - | No content (204) |

### Admin API

| Method | Endpoint | Description | Request Body | Response |
|--------|----------|-------------|-------------|----------|
| GET | `/admin/dashboard` | Admin dashboard data | - | Dashboard statistics |

### Message API

| Method | Endpoint | Description | Request Body | Response |
|--------|----------|-------------|-------------|----------|
| GET | `/messages` | Get all messages | - | Array of message objects |
| GET | `/messages/{id}` | Get message by ID | - | Message object |
| POST | `/messages` | Create a new message | Message object | Created message |

## Security

The API uses JWT (JSON Web Token) based authentication:

- Access tokens are valid for 30 minutes
- Refresh tokens are valid for 7 days and stored in HTTP-only cookies
- Endpoints are secured using role-based authorization
- Password encoding using BCrypt

## Entity Model

### User
- id: Long (PK)
- name: String
- email: String
- password: String (hashed)
- role: Enum (USER, ADMIN)

### Profile
- id: Long (PK, FK to User)
- bio: String
- phoneNumber: String
- dateOfBirth: Date
- loyaltyPoints: Integer

### Address
- id: Long (PK)
- street: String
- city: String
- state: String
- zip: String
- userId: Long (FK to User)

### Product
- id: Long (PK)
- name: String
- price: Decimal
- description: String
- categoryId: Byte (FK to Category)

### Category
- id: Byte (PK)
- name: String

### Cart
- id: UUID (PK)
- dateCreated: Date

### CartItem
- id: Long (PK)
- cartId: UUID (FK to Cart)
- productId: Long (FK to Product)
- quantity: Integer

### Message
- id: Long (PK)
- content: String
- userId: Long (FK to User)