# Profile Service

## 📌 Overview

The Profile Service is responsible for managing user profile information in the JobSphere microservices architecture.

It handles:

- Creation and management of user profiles
- Storage of professional details
- Profile updates
- Publishing profile-related events to Kafka

Authentication is handled by the Auth Service, and user identity is forwarded securely via the API Gateway.

---

## 🏗 Role in System Architecture

Client → API Gateway → Profile Service → PostgreSQL  
Profile Service → Kafka → Other Services

- API Gateway validates JWT
- Gateway forwards user identity via headers
- Profile Service stores and manages profile data
- Events are published for AI and Notification services

---

## ⚙️ Tech Stack

- Java 21
- Spring Boot 3.5.0
- Spring Web
- Spring Data JPA
- PostgreSQL
- Spring Cloud Eureka Client
- Spring for Apache Kafka
- Maven
- Lombok

---

## 📂 Project Structure

```

src/main/java/com/jobsphere/auth-service/
├─ config/
│   ├─ filter    
│   │   └─ UserContextFilter.java 
│   └─ logging
│       └─ LoggingAspect.java
│
├─ controller/
│   ├─ JobSeekerProfileController.java
│   └─ RecruiterProfileController.java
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

CREATE TABLE profile (
    id VARCHAR(64) PRIMARY KEY,
    user_id VARCHAR(64) NOT NULL UNIQUE,
    role VARCHAR(30) NOT NULL,
    full_name VARCHAR(150),
    email VARCHAR(150),
    phone VARCHAR(20),
    location VARCHAR(150),
    headline VARCHAR(255),
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

```

```

CREATE TABLE job_seeker_profile (
    id VARCHAR(64) PRIMARY KEY,
    profile_id VARCHAR(64) UNIQUE,
    summary TEXT,
    total_experience_years INT,
    current_ctc DECIMAL,
    expected_ctc DECIMAL,
    notice_period_days INT,
    FOREIGN KEY (profile_id) REFERENCES profile(id) ON DELETE CASCADE
);

```


```

CREATE TABLE skill (
    id VARCHAR(64) PRIMARY KEY,
    profile_id VARCHAR(64) UNIQUE,
    skills JSONB NOT NULL,
    FOREIGN KEY (profile_id) REFERENCES profile(id) ON DELETE CASCADE
);

```


```

CREATE TABLE education (
    id VARCHAR(64) PRIMARY KEY,
    profile_id VARCHAR(64) UNIQUE,
    degree VARCHAR(150),
    institution VARCHAR(200),
    start_year INT,
    end_year INT,
    grade VARCHAR(50),
    FOREIGN KEY (profile_id) REFERENCES profile(id) ON DELETE CASCADE
);

```


```

CREATE TABLE employment (
    id VARCHAR(64) PRIMARY KEY,
    profile_id VARCHAR(64) UNIQUE,
    company_name VARCHAR(200),
    designation VARCHAR(150),
    start_date DATE,
    end_date DATE,
    description TEXT,
    FOREIGN KEY (profile_id) REFERENCES profile(id) ON DELETE CASCADE
);

```

```

CREATE TABLE resume (
    id VARCHAR(64) PRIMARY KEY,
    profile_id VARCHAR(64) UNIQUE,
    file_name VARCHAR(255),
    file_url VARCHAR(500),
    uploaded_at TIMESTAMP,
    FOREIGN KEY (profile_id) REFERENCES profile(id) ON DELETE CASCADE
);

```

```

CREATE TABLE preference (
    id VARCHAR(64) PRIMARY KEY,
    profile_id VARCHAR(64) UNIQUE,
    expected_salary_min BIGINT,
    expected_salary_max BIGINT,
    currency VARCHAR(10),
    preferred_job_type VARCHAR(30), -- FULL_TIME, PART_TIME, REMOTE, HYBRID
    preferred_locations JSONB,
    willing_to_relocate BOOLEAN DEFAULT FALSE,
    notice_period_days INT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
    FOREIGN KEY (profile_id) REFERENCES profile(id) ON DELETE CASCADE
);

```

```

CREATE TABLE recruiter_profile (
    id VARCHAR(64) PRIMARY KEY,
    profile_id VARCHAR(64) UNIQUE,
    company_name VARCHAR(200),
    company_website VARCHAR(255),
    designation VARCHAR(150),
    company_description TEXT,
    FOREIGN KEY (profile_id) REFERENCES profile(id) ON DELETE CASCADE
);

```
---

## 🔐 Security

- No authentication logic inside this service
- Relies on API Gateway for JWT validation
- Receives identity via headers:
    - X-User-Id
    - X-Username
    - X-Role
- Stateless architecture

---

## 🚀 Core Features

- Create profile
- Update profile
- Fetch profile by user ID
- Separate logic for Job Seeker & Recruiter
- Event publishing for profile changes

---

## 🔄 Kafka Integration

Publishes events:

- ProfileCreatedEvent
- ProfileUpdatedEvent

Used by:
- AI Service (job matching)
- Notification Service
- Analytics Service

---

## 🌍 Eureka Registration

spring.application.name=profile-service

eureka:
client:
service-url:
defaultZone: http://localhost:8761/eureka/

---

## ⚙️ Configuration (application.yml example)

server:
port: 8083

spring:
datasource:
url: jdbc:postgresql://localhost:5432/jobsphere
username: postgres
password: password
jpa:
hibernate:
ddl-auto: update
show-sql: true
kafka:
bootstrap-servers: localhost:9092

---

## ▶️ Running the Service

1. Start Discovery Service
2. Start PostgreSQL
3. Start Kafka
4. Start API Gateway

Then run:

mvn clean install  
mvn spring-boot:run

---

## 📡 Sample Endpoints

POST /api/profile  
GET /api/profile/me  
PUT /api/profile

---

## 📈 Future Enhancements

- Resume upload (S3 integration)
- Profile completeness scoring
- Elasticsearch integration
- Redis caching
- Profile image storage

---

## 🧠 Design Principles

- Single Responsibility Principle
- Event-driven communication
- Stateless architecture
- Microservices-based scalable design
- Loose coupling via Kafka

---

Part of JobSphere – Scalable Microservices Job Portal Platform.
