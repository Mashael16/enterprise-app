# Enterprise Multi-Module Spring Boot Architecture

## Overview

This repository demonstrates a scalable Multi-Module Maven Project built with Java and Spring Boot. It serves as a practical implementation of enterprise-inspired architecture patterns, separating core business logic from the API layer to improve code organization, maintainability, and centralized dependency management.

## Architecture Structure

The application is structured into three distinct components to enforce Separation of Concerns:

### enterprise-app (Parent POM)

The root container of the project. It does not contain application source code, but manages shared dependencies, plugin configurations, and version alignment across all child modules using the Spring Boot BOM.

### core-module

The business and data layer of the application. It contains entities, repositories, and business logic, and is responsible for data persistence and internal system operations.

### api-module

The presentation layer of the application. It contains REST controllers and request handling logic. This module imports the core-module as a dependency, creating a clear and unidirectional dependency flow.

## Motivation and Context

As a Computer Science graduate and Backend Engineer, I built this project to deepen my understanding of modular system design and enterprise application structuring.

After developing and deploying complete cloud-based systems such as my graduation project "Mi’yar", I realized the importance of moving beyond monolithic structures into more maintainable and scalable architectural patterns.

This project focuses on mastering build automation, dependency management, and modular design principles commonly used in large-scale production systems.

## Getting Started

### Prerequisites

- JDK 17 or higher
- Maven 3.8 or higher

### Build and Run Instructions

1. Clone the repository:
git clone https://github.com/Mashael16/enterprise-app.git

2. Navigate to the project:
cd enterprise-app

3. Build all modules:
mvn clean install

4. Run the API module:
cd api-module
mvn spring-boot:run

5. Test the endpoint:
http://localhost:8080/api/hello

## Technology Stack

- Java 17
- Spring Boot 3.2.x
- Spring Web
- Spring Data JPA
- Apache Maven (Multi-Module Build System)
