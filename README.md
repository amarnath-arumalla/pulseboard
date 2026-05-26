# PulseBoard

A real-time analytics platform built with Spring Boot microservices, Apache Kafka, PostgreSQL, MongoDB, and Redis. Designed to ingest high-volume event streams, persist raw data, and (in upcoming phases) aggregate metrics in real time for live dashboards.

## Status

| Phase | Description | Status |
|-------|-------------|--------|
| 1 | Infrastructure (Docker Compose) + probe service | ✅ Complete |
| 2 | Auth service (signup, login, JWT, BCrypt) | ✅ Complete |
| 3 | Ingestion service (events → MongoDB + Kafka) | ✅ Complete |
| 4 | Processor service (Kafka consumer + aggregation) | 🚧 In progress |
| 5 | Query service + WebSockets | ⏳ Planned |
| 6 | React dashboard | ⏳ Planned |
| 7 | Testing + observability | ⏳ Planned |
| 8 | AWS deployment | ⏳ Planned |

## Tech Stack

**Backend**
- Java 17, Spring Boot 3.3
- Spring Data JPA (Hibernate) for relational access
- Spring Data MongoDB for document storage
- Spring Kafka for event streaming
- Spring Security for authentication
- Lombok for boilerplate reduction
- Flyway for database migrations

**Storage & Streaming**
- PostgreSQL 16 — user accounts, aggregated metrics
- MongoDB 7 — raw event archive
- Apache Kafka 7.5 — event pipeline backbone
- Redis 7 — cache (used in later phases)

**Auth & Security**
- BCrypt password hashing
- JWT (JJWT 0.12) for stateless authentication
- API key auth for server-to-server event ingestion

**Tooling**
- Docker Desktop + Docker Compose for local infrastructure
- Maven 3.9 for builds
- Git + GitHub for version control

## Architecture

Three independent Spring Boot microservices, each on its own port:

| Service | Port | Purpose |
|---------|------|---------|
| probe-service | 8081 | Sanity check / connectivity probe |
| auth-service | 8082 | Signup, login, JWT issuance |
| ingestion-service | 8083 | Receive events, persist to MongoDB, publish to Kafka |

Each service follows the same layered pattern: **Controller → Service → Repository → Database**, with DTOs separating API shapes from persistence shapes.