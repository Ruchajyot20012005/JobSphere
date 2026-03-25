# Auth Service

## 📌 Overview

**Auth Service** handles **user authentication, registration, and role management** for the JobSphere platform.  
It issues **JWT tokens** for secure access and integrates with the **API Gateway** and **Discovery Service** for microservice communication.

This service ensures that only authenticated users can access protected endpoints and provides role-based access control (RBAC) for `JOB_SEEKER` and `RECRUITER`.

---

## **Key Features**

- User registration and login.
- JWT token generation and validation.
- Role-based access control (RBAC) for microservices.
- Public endpoints for `/auth/**`.
- Integrates with **Discovery Service (Eureka)** for dynamic service registration.
- Secure password storage using hashing (e.g., BCrypt).

---

## **System Role**

```text
+-------------------+
|      Client       |
+--------+----------+
         |
         v
+--------+----------+
|   API Gateway     |
+--------+----------+
         |
         v
+-------------------+
|   Auth Service    |  <-- JWT, Registration, Login
+-------------------+
         ^
         |
 Discovery Service (Eureka)


```

## **Auth Service - Folder Structure**

```

src/main/java/com/jobsphere/auth-service/
├─ config/
│   ├─ filter    
│   │   ├─ UserContextFilter.java 
│   │   └─ AuthSecurityConfigFilter.java
│   └─ logging
│       └─ LoggingAspect.java
│
├─ controller/
│   └─ AuthController.java
│
├─ service/
│   ├─ impl
│   │   └─ AuthServiceImpl.java
│   └─ AuthService.java
│
├─ repository/
│   └─ UserRepository.java
│
├─ entity/
│   └─ Users.java
│
├─ dto/
│   ├─ common/
│   │   ├─ ApiResponse.java
│   │   ├─ AppErrorResponse.java
│   │   └─ Meta.java
│   ├─ request/
│   │   ├─ LoginRequest.java
│   │   └─ RegisterRequest.java
│   └─ response/
│       └─ AuthResponse.java
│
├─ util/
│   ├─ Jwt.java            
│   └─Mapper
│       └─ Mapper.java            
│
├─ context/
│   ├─ UserContextHolder.java
│   └─ UserContext.java        
│
│─ exception/
│   │─ GlobalExceptionHandler.java
│   │─ DuplicateEmailException.java
│   │─ InvalisCredentialsException.java
│   └─ ResourceNotFoundException.java
│
   
```
---

## **DB Script**

```

CREATE TABLE users (
id VARCHAR(64) PRIMARY KEY,
username VARCHAR(255),
email VARCHAR(255) NOT NULL UNIQUE,
password TEXT NOT NULL,
role VARCHAR(50) NOT NULL,
isactive BOOLEAN NOT NULL DEFAULT TRUE,
created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
    
```
---



