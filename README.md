\# TaskForge API - Task Management SaaS Backend



Spring Boot microservices monorepo for TaskForge - a Plane.so-inspired team collaboration platform.



\## Architecture



\- \*\*task\_auth\*\* - Authentication \& User Service (JWT, Spring Security, PostgreSQL)

\- \*\*task\_service\*\* - Task Management Service (CRUD, Kanban, Assignments)

\- \*\*task\_notification\*\* - Notification Service (Kafka, WebSocket, Email)

\- \*\*task\_gateway\*\* - API Gateway (Spring Cloud Gateway, Service Discovery)



\## Tech Stack



\- Java 17

\- Spring Boot 3.5.8

\- PostgreSQL 16 (schemas per service)

\- Redis (caching)

\- Kafka (async events)

\- JWT authentication

\- Docker \& Kubernetes

\- JUnit 5, Mockito, JaCoCo



\## Getting Started



\### Prerequisites

\- Java 17+

\- PostgreSQL 16

\- Gradle 8.10

\- Docker (optional)



\### Database Setup

```sql

CREATE DATABASE tasks;

-- See individual service docs for schema setup



