# Actavio
# Authentication API

This project implements a simple login API using Spring Boot.

## Technologies

- Spring Boot
- Spring Security
- MySQL
- Java 17
- Maven

## Project Structure

src/main/java/com/example/auth

controller - REST APIs  
service - business logic  
repository - database access  
model - database entities

## Database Configuration

The application connects to a MySQL database.

application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/myapp  
spring.datasource.username=root  
spring.datasource.password=password

## Login API

Endpoint

POST /api/auth/login

Request Body

{
"username": "salma",
"password": "1234"
}

Response

Login successful

## How to Run

1. Start MySQL
2. Run the Spring Boot application
3. Call the API using Postman

