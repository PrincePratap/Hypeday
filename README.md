# 🎉 Hypeday

**A social birthday and gifting app.** Never miss a friend's birthday, share what you actually want, and chip in on gifts together.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-blue)
![Redis](https://img.shields.io/badge/Redis-red)
![Status](https://img.shields.io/badge/status-in%20development-yellow)

---

## 📖 About the app

Birthdays are fun, but planning them is messy. Someone forgets the date, three friends buy the same gift, the group chat argues about who paid what, and the birthday person gets something they never wanted.

**Hypeday fixes that.**

- **Remember every birthday.** Add friends and Hypeday reminds you before the day, so you're never the one who forgot.
- **Gift what they actually want.** Everyone keeps a wishlist with real products, prices, and links. No more guessing.
- **Keep the surprise.** When a friend reserves a gift, the birthday person can't see it, but everyone else can, so nobody buys the same thing twice.
- **Split big gifts easily.** For something expensive, like headphones or a trip, friends chip in together. Hypeday shows how much is collected and how much is left, in ₹.
- **Plan the party.** Create a party, invite friends, and track who's coming and who has paid their share.

It's built for **students and young people in India**: sign in with just your phone number, everything is in rupees, and the look is warm and playful, like a celebration, not a shopping site.

---

## 📋 Project info

| | |
|---|---|
| **App name** | Hypeday |
| **Type** | Social birthday and gifting app |
| **Platform** | Android (planned), with a web admin panel |
| **Target users** | Students and young people in India (16–30) |
| **Currency** | ₹ INR |
| **App language** | English (Hindi planned) |
| **Login** | Phone number + OTP |
| **Status** | In development |

## 💻 Languages used

| Language | Used for |
|---|---|
| **Java 21** | Backend logic (Spring Boot) |
| **SQL** | PostgreSQL database tables and queries |
| **HTML** | UI prototypes and admin panel |
| **CSS** | Styling, colours, and layout |
| **JavaScript** | Interactivity in UI prototypes |
| **YAML / Properties** | Configuration (`compose.yaml`, `application.properties`) |

## 🧑‍💻 Tools

| Tool | Used for |
|---|---|
| IntelliJ IDEA | Writing and running the backend |
| Maven | Building the project and managing libraries |
| Docker Desktop | Running PostgreSQL and Redis locally |
| Postman | Testing the API |
| Git & GitHub | Version control |

---

## ✨ Features

| Feature | What it does |
|---|---|
| 🔔 **Birthday reminders** | Get notified before your friends' birthdays |
| 🎁 **Wishlists** | Add gifts you want, with price, link, and priority |
| 🤫 **Secret reservations** | Friends reserve a gift without the birthday person knowing |
| 💸 **Group gifts** | Friends chip in together, with live tracking of money collected |
| 🥳 **Parties & RSVP** | Plan a party, invite friends, track who's coming and who's paid |
| 🔐 **Phone OTP login** | Sign in with just a phone number, no password |
| 🛠️ **Admin panel** | Manage users, content, and payments |

Prices are in **₹ (INR)**. The design is warm and friendly (coral, lavender, and peach, Material 3 style), not a shopping-site look.

---

## 📁 Repository structure

This checkout contains the Spring Boot backend:

```text
hypeday/
├── compose.yaml
├── pom.xml
├── README.md
└── src/
    ├── main/
    └── test/
```

The Android app and web admin panel are planned client applications and are not included in this backend repository.

### ⚙️ Backend

REST API built with Spring Boot. The application code is under `src/`; local PostgreSQL and Redis services are configured in `compose.yaml`.

---

## 🧰 Tech stack

| Layer | Tech |
|---|---|
| UI prototypes | HTML, CSS, JavaScript |
| Backend | Java 21, Spring Boot 4.2 |
| Database | PostgreSQL |
| Cache / OTP | Redis |
| Auth | Spring Security + JWT |
| Local setup | Docker Compose |

---

## 🚀 Getting started

### Backend

**Needs:** Java 21 and Docker Desktop. IntelliJ IDEA (or another Java IDE) is recommended.

1. Start **Docker Desktop**.
2. Open this project in IntelliJ and run `HypedayApplication`. Spring Boot's Docker Compose support starts PostgreSQL and Redis from `compose.yaml`.
3. The API runs at `http://localhost:8080`.

Quick test:

```bash
curl -X POST http://localhost:8080/auth/otp/request \
  -H "Content-Type: application/json" \
  -d '{"phone": "+919876543210"}'
```

The OTP is printed in the console (real SMS comes later).

---

## 🔐 How login works

```text
Phone screen ──► POST /auth/otp/request ──► OTP saved in Redis (5 min)
                                                     │
OTP screen ───► POST /auth/otp/verify ──► checks OTP, finds or creates user
                                                     │
                                       returns { token, userId, newUser }
                                                     │
                         newUser: true ──► Register screen ──► PATCH /users/me
                         newUser: false ─► Home screen
```

Every later request sends `Authorization: Bearer <token>`.

---

## 🗺️ Roadmap

- [x] User model
- [x] Phone OTP login with JWT
- [x] Profile view and edit
- [ ] Wishlist API
- [ ] Group gift contributions
- [ ] Parties and RSVP
- [ ] Friends and birthday reminders
- [ ] Push notifications (FCM)
- [ ] Real SMS provider
- [ ] Payments (UPI)
- [ ] Android app
- [ ] Web admin panel

---

## 🤝 Contributing

This is a personal learning project, but ideas and feedback are welcome. Open an issue to suggest something.

---

## 📄 License

MIT. Use it, learn from it, build on it.
