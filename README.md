# Hypeday

**A social birthday and gifting app.** Never miss a friend's birthday, share what you actually want, and chip in on gifts together.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-blue)
![Redis](https://img.shields.io/badge/Redis-red)
![Status](https://img.shields.io/badge/status-in%20development-yellow)

## About

Hypeday helps friends remember birthdays, maintain wishlists, keep gift reservations private, split the cost of group gifts, and plan parties. The planned Android app and web admin panel are not included in this repository; this project currently contains the Spring Boot backend.

The backend is being designed for students and young people in India: phone-number login, prices in INR, and a warm, friendly experience.

## Implemented features

- Phone OTP login with an in-memory development flow
- JWT authentication with Spring Security
- User profile view and update
- Contact synchronization and mutual-friend count
- Wishlist create, view, and item-detail endpoints
- PostgreSQL persistence through JPA
- Redis OTP storage with a five-minute expiry
- Flyway support and Docker Compose integration

## Tech stack

| Area | Technology |
|---|---|
| Language | Java 21 |
| Backend | Spring Boot 4.2 |
| Database | PostgreSQL |
| Cache / OTP store | Redis Stack |
| Persistence | Spring Data JPA |
| Database migrations | Flyway |
| Security | Spring Security OAuth2 resource server, JWT |
| Build | Maven |
| Local services | Docker Compose |

## Repository structure

```text
Hypeday/
â”œâ”€â”€ compose.yaml
â”œâ”€â”€ pom.xml
â”œâ”€â”€ README.md
â””â”€â”€ src/
    â”œâ”€â”€ main/
    â”‚   â”œâ”€â”€ java/com/Hypeday/
    â”‚   â””â”€â”€ resources/application.properties
    â””â”€â”€ test/
```

Main backend packages:

```text
src/main/java/com/Hypeday/
â”œâ”€â”€ auth/       # OTP and JWT authentication
â”œâ”€â”€ common/     # Shared exceptions and utilities
â”œâ”€â”€ config/     # Spring Security configuration
â”œâ”€â”€ user/       # User profiles and contact synchronization
â””â”€â”€ wishlist/   # Wishlist items and repository
```

## Prerequisites

- Java 21
- Docker Desktop
- Maven (or the included Maven Wrapper)
- IntelliJ IDEA or another Java IDE

## Run locally

### 1. Start Docker Desktop

Make sure Docker is running before starting the application.

### 2. Start the services and application

From the project root:

```bash
docker compose up -d
./mvnw spring-boot:run
```

On Windows, use:

```bat
mvnw.cmd spring-boot:run
```

The API runs at `http://localhost:8080`.

Stop the containers with:

```bash
docker compose down
```

## Docker Compose services

The `compose.yaml` file creates PostgreSQL and Redis Stack containers.

| Service | Image | Compose port | Purpose |
|---|---|---|---|
| `postgres` | `postgres:latest` | `5432` | Application database |
| `redis` | `redis/redis-stack:latest` | `6379` | OTP cache and Redis Stack features |

PostgreSQL development credentials:

| Setting | Value |
|---|---|
| Database | `mydatabase` |
| Username | `myuser` |
| Password | `secret` |

Spring Boot's Docker Compose support discovers these services when it starts the application. The Compose file intentionally exposes only container ports (`5432` and `6379`) without fixed host port mappings.

## API overview

All `/auth/**` routes are public. Other routes require a JWT in the `Authorization` header:

```text
Authorization: Bearer <jwt>
```

### Authentication

#### Request an OTP

```bash
curl -X POST http://localhost:8080/auth/otp/request \
  -H "Content-Type: application/json" \
  -d "{\"phone\":\"+919876543210\"}"
```

The OTP is generated, stored in Redis for five minutes, and printed in the backend console.

#### Verify the OTP

```bash
curl -X POST http://localhost:8080/auth/otp/verify \
  -H "Content-Type: application/json" \
  -d "{\"phone\":\"+919876543210\",\"otp\":\"123456\"}"
```

The response contains:

```json
{
  "token": "<jwt>",
  "userId": 1,
  "newUser": true
}
```

### User endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| `GET` | `/users/me` | Get the authenticated user's profile |
| `PATCH` | `/users/me` | Update the authenticated user's profile |
| `POST` | `/users/contacts/sync` | Synchronize phone contacts |
| `GET` | `/users/contacts/count` | Count mutual friends |

### Wishlist endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| `GET` | `/api/v1/wishlist` | Get the authenticated user's wishlist |
| `GET` | `/api/v1/wishlist/{itemId}` | Get a specific wishlist item owned by the user |
| `POST` | `/api/v1/wishlist` | Create a wishlist item |

Wishlist creation is currently limited to 50 items per user.

## Configuration

Development settings are in `src/main/resources/application.properties`:

```properties
spring.application.name=Hypeday
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
app.jwt.secret=<development-only-secret>
```

Before deploying, replace `app.jwt.secret` with a strong environment-backed secret and move database credentials out of source configuration.

## Testing

Run the test suite with:

```bash
./mvnw test
```

The project includes Testcontainers-based test configuration for PostgreSQL.

## Roadmap

- [x] User model
- [x] Phone OTP login with JWT
- [x] Profile view and update
- [x] Contact synchronization
- [x] Wishlist API
- [ ] Group gift contributions
- [ ] Parties and RSVP
- [ ] Friends and birthday reminders
- [ ] Push notifications
- [ ] Real SMS provider
- [ ] Payments
- [ ] Android app
- [ ] Web admin panel

## Contributing

Ideas and feedback are welcome. Open an issue to suggest a feature or improvement.

## License

MIT. Use it, learn from it, build on it.
