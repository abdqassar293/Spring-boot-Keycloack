# Spring-boot-Keycloack
# 🔐 Admin Portal Service

A secure **Spring Boot microservice** designed to manage **administrative privileges** and **access control** using **Keycloak** for authentication and token-based authorization.  
The service connects to a **PostgreSQL** database (via Docker) and supports schema migrations through **Flyway**.

---

## 🧠 Overview

The **Admin Portal Service** acts as the central authentication and authorization gateway within the *MyCare* system.  
It leverages **Keycloak** for identity management, **Spring Security** for resource protection, and **JWT tokens** for secure access to endpoints.  

With **role-based access control (RBAC)**, administrators can perform privileged operations while other users are restricted according to their assigned roles.

---

## 🧩 Features

✅ Role-based authorization for admin users  
✅ Secure login and JWT validation via Keycloak  
✅ Integration with Dockerized Keycloak and PostgreSQL  
✅ Database schema versioning using Flyway  
✅ RESTful API architecture built on Spring Boot 3.3.5  
✅ Centralized configuration and modular design for scalability  

---

## 🛠️ Tech Stack

| Category | Technology |
|-----------|-------------|
| **Language** | Java 21 ☕ |
| **Framework** | Spring Boot 3.3.5 🌱 |
| **Security** | Keycloak, OAuth2, JWT 🔐 |
| **Database** | PostgreSQL 🐘 |
| **Migration Tool** | Flyway 🪶 |
| **Build Tool** | Maven 🧱 |
| **Containerization** | Docker 🐳 |

---

## ⚙️ Configuration

### `application.properties`
```properties
spring.application.name=adminportalService
server.port=8081

# Database Configuration
spring.data.jdbc.dialect=postgresql
spring.datasource.url=jdbc:postgresql://localhost:5432/mycare_database
spring.datasource.username=abd
spring.datasource.password=1234
spring.datasource.driver-class-name=org.postgresql.Driver

# Flyway Migration
spring.flyway.validate-on-migrate=true
spring.flyway.clean-disabled=false
spring.flyway.clean-on-validation-error=true

# Security (Keycloak + JWT)
spring.security.oauth2.resourceserver.jwt.issuer-uri=http://localhost:2000/realms/Mycare_realm
spring.security.oauth2.resourceserver.jwt.jwk-set-uri=http://localhost:2000/realms/Mycare_realm/protocol/openid-connect/certs

# Keycloak Configuration
keycloak.server-url=http://localhost:2000
keycloak.realm=Mycare_realm
keycloak.client-id=test_client
keycloak.client-secret=71m6jTpFzQZzL805JPCeENflKgLlbpNn
keycloak.admin-username=0910000000
keycloak.admin-password=1234


