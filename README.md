# Enterprise Multi-Module Spring Boot Architecture

## Overview
This repository demonstrates a robust, scalable Multi-Module Maven Project built with Java and Spring Boot. It serves as a practical implementation of enterprise-level architecture, separating core business logic from the presentation (API) layer to ensure clean code, maintainability, and conflict-free dependency management.

## Architecture Structure
The application is structured into three distinct components to enforce the separation of concerns:

* **`enterprise-app` (Parent POM):** The overarching container. It does not contain source code but acts as the central manager for build plugins and dependency versions (via Spring Boot BOM) across all child modules.
* **`core-module`:** The data and business logic layer. This module is dedicated to data persistence, entities, and database interactions (e.g., Spring Data JPA). It inherits its configuration directly from the Parent POM.
* **`api-module`:** The presentation and routing layer. It contains the REST controllers and handles HTTP request processing. It explicitly imports the `core-module` as a dependency, establishing secure and unidirectional inter-module communication.

## Motivation and Context
As a Computer Science graduate and Backend Engineer, my approach to software engineering is grounded in practical, hands-on experience. Having previously built and deployed complete cloud-based systems from scratch—such as my graduation project "Mi’yar"—I recognized the necessity of transitioning from standard application structures to stricter, enterprise-grade architectures.

This multi-module project was developed to master build automation, eliminate dependency conflicts, and apply the structural discipline required by top-tier technology companies when designing large-scale systems.

## Getting Started

### Prerequisites
* JDK 17 or higher
* Maven 3.8 or higher

### Build and Run Instructions
1.  Clone the repository to your local machine:
    ```bash
    git clone [https://github.com/Mashael16/enterprise-app.git](https://github.com/Mashael16/enterprise-app.git)
    cd enterprise-app
    ```
2.  Build the entire project from the root directory to resolve dependencies and compile all modules:
    ```bash
    mvn clean install
    ```
3.  Navigate to the API module and start the embedded server:
    ```bash
    cd api-module
    mvn spring-boot:run
    ```
4.  Verify the successful deployment by accessing the health check endpoint in your browser or via Postman:
    `http://localhost:8080/api/hello`

## Technology Stack
* Java 17
* Spring Boot 3.2.x (Spring Web, Spring Data JPA)
* Apache Maven (Multi-Module Build System)
