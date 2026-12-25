<div align="center">

# 🔐 OAuth Microservices

A Spring Boot microservices architecture with service discovery and centralized authentication under development.

[![GitHub Stars](https://img.shields.io/github/stars/akshaydamarla/oauth-microservices?style=for-the-badge&color=yellow)](https://github.com/akshaydamarla/oauth-microservices/stargazers)
[![Last Commit](https://img.shields.io/github/last-commit/akshaydamarla/oauth-microservices?style=for-the-badge)](https://github.com/akshaydamarla/oauth-microservices/commits)
![Status](https://img.shields.io/badge/Status-In_Development-orange?style=for-the-badge)

![Java](https://img.shields.io/badge/Java_25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring_Cloud-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

</div>

---

## Overview

OAuth Microservices is a Java-based backend project designed to explore distributed systems, service discovery, and centralized authentication using the Spring ecosystem.

The project currently consists of two independently configurable Spring Boot applications: a Netflix Eureka Server and an authentication service backed by PostgreSQL.

The architecture is intended to support future integration with Spring Security, JWT authentication, OAuth 2.0 authorization, and an API Gateway.

> [!IMPORTANT]
> This project is under development. Service discovery and persistence components are configured. Authentication endpoints, JWT generation, and OAuth 2.0 authorization are pending implementation.

## Project Objectives

- Understand microservices architecture
- Implement centralized service discovery
- Configure dynamic service registration
- Integrate PostgreSQL with Spring Data JPA
- Develop a centralized authentication service
- Explore token-based authentication
- Implement OAuth 2.0 authorization workflows

## Implementation Status

| Feature | Status |
|---------|--------|
| Spring Boot microservices setup | ✅ Implemented |
| Netflix Eureka Server | ✅ Configured |
| Eureka Client integration | ✅ Configured |
| PostgreSQL integration | ✅ Configured |
| Spring Data JPA repository | ✅ Implemented |
| User entity mapping | ✅ Implemented |
| JWT dependencies | ✅ Configured |
| User authentication logic | 🚧 In Progress |
| REST authentication endpoints | ⏳ Planned |
| Spring Security integration | ⏳ Planned |
| JWT generation and validation | ⏳ Planned |
| OAuth 2.0 authorization | ⏳ Planned |
| API Gateway | ⏳ Planned |
| Role-based access control | ⏳ Planned |

## System Architecture

### Current Architecture

```mermaid
flowchart TD
    A[Authentication Service] -->|Service Registration| B[Netflix Eureka Server]
    A --> C[Spring Data JPA]
    C --> D[Hibernate ORM]
    D --> E[(PostgreSQL)]
```

### Planned Architecture

```mermaid
flowchart TD
    A[Client Application] --> B[API Gateway]
    B --> C[Authentication Service]
    B --> D[Resource Service]
    C --> E[OAuth 2.0 Authorization Server]
    C --> F[(PostgreSQL)]
    B --> G[Eureka Server]
    C --> G
    D --> G
```

## Microservices

### 1. Eureka Server

A centralized service registry responsible for maintaining information about registered microservice instances.

**Responsibilities**

- Service registration
- Service discovery
- Service instance monitoring
- Centralized service registry dashboard

| Configuration | Value |
|---------------|-------|
| Application Name | `eurekaserver` |
| Port | `8761` |
| Technology | Spring Cloud Netflix Eureka |
| Dashboard | http://localhost:8761 |

### 2. Authentication Service

A Spring Boot application that provides the foundation for user management and authentication.

**Current Components**

- PostgreSQL database configuration
- User entity mapping
- Spring Data JPA repository
- Authentication service skeleton
- Eureka Client configuration
- JWT library dependencies

| Configuration | Value |
|---------------|-------|
| Application Name | `authservice` |
| Port | `8082` |
| Database | PostgreSQL |
| Database Name | `library` |
| Service Registry | Netflix Eureka |

## Technology Stack

| Technology | Purpose |
|------------|---------|
| Java 25 | Backend programming language |
| Spring Boot 4.1.1 | Microservice development |
| Spring Cloud | Distributed system infrastructure |
| Netflix Eureka Server | Service registration and discovery |
| Netflix Eureka Client | Service registry integration |
| Spring Web MVC | Web application development |
| Spring Data JPA | Database access |
| Hibernate | Object-relational mapping |
| PostgreSQL | Relational database |
| JJWT | Dependencies for future JWT processing |
| Maven | Build and dependency management |
| Spring Boot DevTools | Development utilities |

## Project Structure

```text
oauth-microservices/
├── eurekaserver/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/soa/
│   │   │   │   ├── EurekaserverApplication.java
│   │   │   │   └── ServletInitializer.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   └── pom.xml
│
├── authservice/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/soa/
│   │   │   │   ├── model/
│   │   │   │   │   └── Users.java
│   │   │   │   ├── repository/
│   │   │   │   │   └── UsersRepository.java
│   │   │   │   ├── service/
│   │   │   │   │   └── UsersService.java
│   │   │   │   ├── AuthserviceApplication.java
│   │   │   │   └── ServletInitializer.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   └── pom.xml
│
└── README.md
```

## Database Schema

The authentication service contains a JPA entity mapped to the `users` table.

| Column | Java Type | Description |
|--------|-----------|-------------|
| `id` | Long | Unique user identifier |
| `fullname` | String | Full name of the user |
| `username` | String | User login identifier |
| `password` | String | Password field for future authentication |

Password hashing must be implemented before storing real user credentials.

## Getting Started

### Prerequisites

- Java 25
- Apache Maven
- PostgreSQL
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/akshaydamarla/oauth-microservices.git
cd oauth-microservices
```

### 2. Configure PostgreSQL

Create the required database.

```sql
CREATE DATABASE library;
```

The authentication service is configured to use Hibernate schema updates during application startup.

### 3. Configure Database Credentials

Set the following environment variables to override the datasource configuration.

```bash
export SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/library"
export SPRING_DATASOURCE_USERNAME="your_username"
export SPRING_DATASOURCE_PASSWORD="your_password"
```

Keep database credentials outside version control.

### 4. Start the Eureka Server

Open a terminal from the repository root.

```bash
cd eurekaserver
mvn spring-boot:run
```

Access the Eureka Dashboard at:

```text
http://localhost:8761
```

### 5. Start the Authentication Service

Open another terminal from the repository root and configure the database environment variables in that terminal.

```bash
cd authservice
mvn spring-boot:run
```

The authentication service is configured to run on port `8082`.

### 6. Verify Service Registration

Open the Eureka Dashboard and check whether `AUTHSERVICE` appears under registered application instances.

## Service Configuration

### Eureka Server

```properties
spring.application.name=eurekaserver

server.port=8761

eureka.client.service-url.defaultZone=http://localhost:8761/eureka/

eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false
```

### Authentication Service

```properties
spring.application.name=authservice

server.port=8082

eureka.client.service-url.defaultZone=http://localhost:8761/eureka

spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
```

## Build and Testing

Run the following commands independently inside each microservice directory.

### Compile the Application

```bash
mvn clean compile
```

### Run Tests

```bash
mvn test
```

### Generate Build Artifact

```bash
mvn clean package
```

### Start the Application

```bash
mvn spring-boot:run
```

## Planned API Endpoints

The following endpoints are proposed for future implementation.

| Method | Endpoint | Purpose |
|--------|----------|---------|
| POST | `/api/auth/register` | Register a user |
| POST | `/api/auth/login` | Authenticate a user |
| POST | `/api/auth/refresh` | Refresh an access token |
| POST | `/api/auth/logout` | End a user session |
| GET | `/api/users/profile` | Retrieve authenticated user details |

## Engineering Concepts

- Microservices architecture
- Service-oriented architecture
- Service registration and discovery
- Inversion of Control
- Constructor-based dependency injection
- Repository design pattern
- Object-relational mapping
- Relational database integration
- Maven dependency management
- Distributed application configuration

## Development Roadmap

### Phase 1 — Infrastructure

- [x] Initialize Spring Boot applications
- [x] Configure Netflix Eureka Server
- [x] Configure Eureka Client
- [x] Configure PostgreSQL
- [x] Implement user entity and repository

### Phase 2 — Authentication

- [ ] Implement user registration
- [ ] Implement login functionality
- [ ] Integrate Spring Security
- [ ] Implement BCrypt password hashing
- [ ] Implement JWT generation and validation
- [ ] Implement refresh token management

### Phase 3 — Authorization

- [ ] Integrate OAuth 2.0
- [ ] Implement role-based access control
- [ ] Configure protected resource endpoints
- [ ] Integrate Spring Cloud Gateway

### Phase 4 — DevOps and Observability

- [ ] Dockerize microservices
- [ ] Configure Docker Compose
- [ ] Implement centralized configuration
- [ ] Integrate Spring Boot Actuator
- [ ] Configure monitoring and metrics
- [ ] Implement GitHub Actions CI/CD
- [ ] Add unit and integration tests

## Author

**Akshay Damarla**

[![GitHub](https://img.shields.io/badge/GitHub-akshaydamarla-181717?style=for-the-badge&logo=github)](https://github.com/akshaydamarla)

---

<div align="center">

**OAuth Microservices**

Exploring distributed backend systems with Spring Boot and Spring Cloud.

</div>
