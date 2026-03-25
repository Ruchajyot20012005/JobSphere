# Discovery Service - JobSphere

**Discovery Service** is the **Eureka server** for the JobSphere microservices architecture.  
It acts as the **service registry**, allowing all microservices to register themselves and discover other services dynamically.

This ensures that services like **Auth Service, Profile Service, Job Service, AI Service, Notification Service, Payment Service, and API Gateway** can communicate without hardcoding hostnames or ports.

---

## **Key Features**

- Acts as a **central service registry** for all JobSphere microservices.
- Provides **dynamic discovery** of services for load balancing and fault tolerance.
- Offers a **dashboard** to view registered services and their status.
- Supports **Spring Cloud Netflix Eureka** integration.
- Enables **scalable microservices architecture** without static configuration.

---

## **System Role**

```text
+----------------------+
|  Discovery Service   |  <-- Eureka Registry
|  (All services register)
+----------------------+
        ^
        |
   +----+-----+
   |          |
   v          v
API Gateway   Microservices (Auth, Profile, Job, AI, Payment, Notification)
