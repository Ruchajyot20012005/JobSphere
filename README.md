# 🚀 JobSphere – Microservices Based Job Portal

JobSphere is a **microservices-based job portal system** designed to demonstrate real-world backend architecture using **Spring Boot, Spring Cloud, and modern system design principles**. The project focuses on scalability, service discovery, API gateway routing, and clean separation of concerns.

---

## 📌 Overview

JobSphere allows users to:

* Search and apply for jobs
* Manage employer job postings
* Handle secure payments (future scope)
* Send notifications (email/SMS)

All services are independently deployable and communicate through **service discovery** and an **API Gateway**.

---

## 🏗️ System Architecture

```
               +-------------------+
               |      Client       |
               +--------+----------+
                        |
                        v
               +--------+----------+
               |     API Gateway   |  <-- JWT auth, routing, load balancing
               +--------+----------+
                        |
   +----------+----------+----------+----------+----------+----------+
   |          |          |          |          |          |          |
   v          v          v          v          v          v          v
+--------+ +------------+ +-----------+ +---------------+ +---------+ +--------------+
| Auth   | | Profile    | | Job       | | AI Service    | | Payment | | Notification |
| Service| | Service    | | Service   | |               | | Service | | Service      |
+--------+ +------------+ +-----------+ +---------------+ +---------+ +--------------+
             |        ^          ^          |
             |        |          |          |
             v        |          |          v
        +-----------+ |          |    +----------------+
        |   Redis   | |          |    |   RabbitMQ     |
        +-----------+ |          |    | (Notifications)|
                      |          |    +----------------+
                      v          v
                    +----------------+
                    |     Kafka      |
                    | (Event Stream) |
                    +----------------+

     +----------------------+
     | Discovery Service    |  <-- Eureka Registry
     | (All services register)
     +----------------------+
     
```

---

## 📁 JobSphere – Microservice Folder Structure

```

JobSphere/
├── backend/
│   ├── api-gateway/
│   ├── auth-service/
│   ├── profile-service/
│   ├── job-service/
│   ├── ai-service/
│   ├── notification-service/
│   ├── payment-service/
│   └── discovery-service/
├── frontend/
│   ├── public/
│   └── src/
│       ├── pages/
│       ├── components/
│       └── services/
│── README.md
└── .gitignore
```
---

## 🧩 Services Description

### 1️⃣ Discovery Service (Eureka Server)

* Acts as a **Service Registry**
* All microservices register themselves here
* Enables **dynamic service discovery**
* Removes hardcoded service URLs

**Port:** `8761`

---

### 2️⃣ API Gateway Service

* Single **entry point** for all client requests
* Routes requests to appropriate microservices
* Handles:

    * Routing
    * Security (future: JWT/Auth)
    * Rate limiting (future)

---

### 3️⃣ User Service

* Manages users, authentication, and profiles
* Handles login/signup logic
* Future: OAuth2 / JWT integration

---

### 4️⃣ Job Service

* Handles job postings and job search
* CRUD operations for jobs
* Used by both recruiters and job seekers

---

### 5️⃣ Payment Service

* Handles subscription and premium payments through Razorpay/Stripe
* Ensures idempotent payment processing

---

### 6️⃣ Notification Service

* Sends email/SMS notifications
* Triggered by job applications or payments

---

## ⚙️ Tech Stack

* **Backend:** Spring Boot 3
* **Service Discovery:** Spring Cloud Eureka
* **API Gateway:** Spring Cloud Gateway (WebFlux)
* **Database:** PostgreSQL (per service)
* **Build Tool:** Maven
* **Communication:** REST
* **Architecture:** Microservices

---

## ▶️ How It Works (At Runtime)

1. Discovery Service starts first
2. All microservices register themselves with Eureka
3. API Gateway fetches service registry
4. Client calls only the API Gateway
5. Gateway routes requests to services using service names

---

## ▶️ How to Run Locally

### Step 1: Start Discovery Service

```bash
mvn spring-boot:run
```

Access Eureka Dashboard:

```
http://localhost:8761
```

### Step 2: Start Other Services

Run each service individually:

```bash
mvn spring-boot:run
```

### Step 3: Access via Gateway

All API calls go through:

```
http://localhost:<gateway-port>
```

---

## ✅ Key Benefits

* Loose coupling between services
* Easy scalability
* Centralized routing
* Production-ready architecture

---

## 🔮 Future Enhancements

* JWT-based authentication
* Role-based access control
* Rate limiting & circuit breaker
* Docker & Kubernetes deployment
* Observability (Logs, Metrics, Tracing)

---

## 👩‍💻 Author

**Ruchika Suryawanshi**
Backend Developer | Spring Boot | Microservices

---

✨ This project is built for learning, and real-world backend practice.
