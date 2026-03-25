# API Gateway Service - JobSphere

**API Gateway Service** is the **entry point** for all client requests in the JobSphere platform.  
It routes requests to the appropriate microservices, handles **security, authentication, and load balancing**, and integrates with the **Discovery Service** for dynamic service resolution.

This service is built using **Spring Cloud Gateway**, **Spring Security 6**, and **JWT-based authentication**.

---

## **Key Features**

- Acts as a **single entry point** for all client requests.
- Routes requests to microservices like **Auth, Profile, Job, AI, Notification, and Payment services**.
- Integrates with **Eureka Discovery Service** to discover service instances dynamically.
- Handles **JWT authentication** and role-based access control (RBAC).
- Supports **load balancing** across multiple instances of microservices.
- Can inject **user context headers** into requests for downstream services.

---

## **System Role**

```text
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
                        ^
                        |
                Discovery Service (Eureka)
