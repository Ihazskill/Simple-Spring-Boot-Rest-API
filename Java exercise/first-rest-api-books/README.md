# First REST API Books

A simple Spring Boot REST API for managing a collection of books. This project demonstrates basic CRUD operations (Create, Read, Update, Delete) with proper exception handling and API documentation.

## Overview

This is a beginner-friendly REST API built with Spring Boot that allows users to:
- View all books
- Add a new book
- Update an existing book
- Delete a book

All data is stored in memory (in-memory database using a List).

##  Technologies Used

| Technology | Version | Purpose |
|-----------|---------|---------|
| **Spring Boot** | 4.0.6 | Main framework for building REST APIs |
| **Spring MVC** | Latest | Web framework for handling HTTP requests |
| **Java** | 17 | Programming language |
| **Lombok** | Latest | Reduces boilerplate code (getters, setters, builders) |
| **ModelMapper** | 3.1.1 | Maps objects between DTOs and models |
| **SpringDoc OpenAPI** | 3.0.3 | Generates interactive API documentation (Swagger/OpenAPI) |
| **Maven** | Latest | Build and dependency management tool |


## How It Works

### Request Flow

1. **Client sends HTTP request** → `BookController`
2. **Controller processes request** → calls `BookService`
3. **Service handles business logic** → calls `BookRepository`
4. **Repository manages data** → stores/retrieves from in-memory List
5. **Response flows back** through the layers
6. **Errors are caught** by `GlobalExceptionHandler` and return proper error messages

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/books` | Get all books |
| `POST` | `/books` | Add a new book |
| `PUT` | `/books/{id}` | Update a book by ID |
| `DELETE` | `/books/{id}` | Delete a book by ID |

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Running the Application
1. **Clone the project**
   git clone <repository-url>
   cd first-rest-api-books
2. **Build the project and run **
   mvn clean install
   mvn spring-boot:run
3. Access the API
   Base URL: `http://localhost:8080`
   API Docs: `http://localhost:8080/swagger-ui.html`




