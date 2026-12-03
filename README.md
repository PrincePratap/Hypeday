# Hypeday Backend

Backend for **Hypeday**, a social birthday and gift app: birthday reminders, wishlists, group gifts, parties, and RSVPs.

## Tech stack

| Tool | Why |
|---|---|
| Java 21 + Spring Boot 4.2 | The main framework |
| PostgreSQL | Stores users, wishlists, and parties |
| Redis | Stores OTPs for 5 minutes, then deletes them |
| Spring Security + JWT | Login tokens |
| Docker Compose | Runs Postgres and Redis locally |

## Run it locally

1. Start **Docker Desktop**.
2. Open the project in IntelliJ and run `HypedayApplication`. Spring Boot starts Postgres and Redis from `compose.yaml` on its own.
3. The API runs at `http://localhost:8080`.

`application.properties` needs:

```properties
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
app.jwt.secret=dev-only-secret-change-me-later-0123456789abcdef
```

## Package structure

```text
com.Hypeday/
├── config/      SecurityConfig: which URLs are open, JWT encoder/decoder
├── common/      ApiException, GlobalExceptionHandler (clean JSON errors)
├── auth/        login with OTP: AuthController, AuthService, OtpService, JwtService, dto/
├── user/        User entity, repository, service, controller, dto/
└── wishlist/    WishlistItem entity, dto/
```

Each feature follows the same layers:
**Controller** (receives HTTP) → **Service** (business rules) → **Repository** (database) → **Entity** (table).

## How login works

1. The app sends a phone number. The server makes a 6-digit OTP, saves it in Redis for 5 minutes, and prints it to the console (SMS comes later).
2. The app sends the phone and OTP. If they match, the OTP is deleted, so it works only once.
3. The server finds the user, or creates one if the number is new, and returns a **JWT token** plus `newUser`.
4. `newUser: true` sends the app to the Register screen. `false` goes to Home.
5. The app sends the token with every later request as `Authorization: Bearer <token>`.

Only `/auth/**` is open. Every other endpoint needs a token, or it returns 401.

## API

### Auth (no token needed)

**`POST /auth/otp/request`**

```json
{ "phone": "+919876543210" }
```

**`POST /auth/otp/verify`**

```json
{ "phone": "+919876543210", "otp": "123456" }
```

Reply:

```json
{ "token": "eyJhbGci...", "userId": 1, "newUser": true }
```

### User (token needed)

**`GET /users/me`**: the logged-in user's profile.

**`PATCH /users/me`**: fill in or edit the profile.

```json
{
  "name": "Aditya",
  "username": "aditya_23",
  "birthday": "1996-03-23",
  "bio": "Gift hunter",
  "showBirthYear": false,
  "birthdayVisibility": "FRIENDS"
}
```

## Errors

Every error comes back as:

```json
{ "error": "Invalid or expired OTP" }
```

| Code | Meaning |
|---|---|
| 400 | Bad input (failed validation) |
| 401 | No token, bad token, or wrong OTP |
| 404 | Not found |
| 409 | Already exists (for example, username taken) |

## Conventions

- Money is stored in **paise** as `Long`: ₹2,499 is `249900`.
- Phone numbers are `String` with `+91`.
- Enums are stored as text (`@Enumerated(EnumType.STRING)`).
- Entities never go out as JSON. Use DTOs: `XxxRequest` coming in, `XxxResponse` going out.

## Status

- [x] User entity and repository
- [x] OTP login with JWT
- [x] Profile view and edit
- [ ] Wishlist: repository, service, controller
- [ ] Contributions (who paid how much)
- [ ] Parties and RSVPs
- [ ] Friends
- [ ] Real SMS provider
- [ ] Flyway migrations instead of `ddl-auto`
