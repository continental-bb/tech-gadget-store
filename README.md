# 🛒 Tech Gadget Store – Event-Driven Microservices

A distributed order-processing platform built with **Spring Boot** and **RabbitMQ**, enforcing strict **Onion Architecture** and asynchronous inter-service communication. Designed for scalability, loose coupling, and independent lifecycle management.

## 🏗 System Architecture
- **Event-Driven Communication:** All services interact exclusively via RabbitMQ (`app.exchange`). Zero direct REST calls between microservices.
- **Database per Service:** Each service owns an isolated PostgreSQL database (ports `5431–5436`).
- **Onion Architecture:** Strict layer separation across all services: `Domain` → `Application` → `Infrastructure` → `Presentation`.
- **Stateless Auth:** JWT-based authentication with token validation middleware.

## 📦 Service Overview
| Service | Port | Database | Role | Events |
|---------|------|----------|------|--------|
| 🔑 `auth-service` | 8081 | `auth_db` | Registration, login, JWT issuance | Publishes `user.registered` |
| 🛒 `order-service` | 8082 | `order_db` | Order creation & validation | Publishes `order.created` |
| 💳 `payment-service` | 8083 | `payment_db` | Mock payment processing | Consumes `order.created` → Publishes `payment.*` |
| 📦 `inventory-service` | 8084 | `inventory_db` | Stock reservation & validation | Consumes `order.created` → Publishes `stock.*` |
| 🚚 `shipping-service` | 8085 | `shipping_db` | Correlates payment & stock success | Consumes `payment.completed` + `stock.reserved` → Publishes `shipment.created` |
|  `notification-service` | 8086 | `notification_db` | System-wide event logging | Consumes `#` (all events) |

##  Quick Start
### Prerequisites
- Java 21+ | Maven (or `./mvnw`) | Docker Desktop

### 1. Start Infrastructure

`docker compose up -d `

Verifies RabbitMQ (localhost:15672) and 6 PostgreSQL instances.
2. Run Services
Open separate terminals for each service:
`cd auth-service && ./mvnw spring-boot:run      # Port 8081`
`cd order-service && ./mvnw spring-boot:run     # Port 8082`
`# Repeat for payment, inventory, shipping, notification `

3. Test Flow
Register & Login: POST /api/auth/register → POST /api/auth/login
 
Create Order: POST /api/orders (Bearer token required)

Monitor Events: RabbitMQ UI → Exchanges → app.exchange

API Docs: http://localhost:<port>/swagger-ui.html


🔑 Architectural Decisions
Strict Layer Boundaries: domain/ contains zero Spring/JPA annotations. Business rules are framework-agnostic.

Interface-Driven Design: Application layer depends on contracts (EventPublisher, UserRepository), not implementations.

Retry & Dead Letter Queue: Failed RabbitMQ messages auto-retry 3x before routing to dlq.q for manual inspection.

Idempotency Ready: Event consumers include duplicate-check logic to prevent double-processing.

Stateless Deployment: No server-side sessions; JWT validation middleware enforces security across services.

Tech Stack

Runtime: Java 21, Spring Boot 4.x

Messaging: RabbitMQ (Topic Exchange), Spring AMQP

Data: PostgreSQL (per-service), Spring Data JPA, HikariCP

Security: Spring Security, JWT (JJWT)

DevOps: Docker Compose, Maven Wrapper, Swagger/OpenAPI 3

Utilities: Lombok, Spring Boot DevTools, Validation API


📌 Notes for Reviewers
auth-service and order-service are fully implemented. Remaining services follow the same 

architectural contract and are scaffolded for rapid business-logic integration.


Configuration is environment-agnostic. Secrets and ports are standardized for local development.

CI/CD, Kubernetes manifests, and distributed tracing are scoped for the next iteration..

### 📥 How to Push It
```powershell
cd C:\cpp-projects\tech-gadget-shop\tech-gadget-store

# Replace the existing README with this version
# (Create/overwrite README.md in VS Code, paste the markdown, save)

git add README.md
git commit -m "docs: add professional README with architecture & setup guide"
git push
