# 🚀 Social Media Backend API (Spring Boot + Supabase)

A scalable backend REST API for a social media platform built using **Spring Boot**, **JWT Authentication**, **Supabase PostgreSQL**, and **Email Verification**.

This project supports authentication, posts, likes, comments, and media storage.

---

## 🧠 Tech Stack

* Java 17+
* Spring Boot 4
* Spring Security + JWT
* Spring Data JPA
* Supabase PostgreSQL
* Supabase Storage (Media Upload)
* Java Mail Sender (Email Verification)
* Maven

---

## 📁 Project Structure

```
com.example.CRUD
│
├── auth            # JWT, Filters, Token utils
├── config          # Security Configuration
├── controller      # REST Controllers
├── dto             # Request/Response DTOs
├── entity          # Database Entities
├── repository      # JPA Repositories
├── service         # Business Logic
└── CrudApplication # Main class
```

---

## 🔐 Authentication Flow

1. User registers
2. Email verification link sent
3. User verifies email
4. Login → JWT Token generated
5. Token used for secured APIs

---

# 🌐 Base URL

```
http://localhost:8081
```

---

# 🔑 AUTH APIs

---

## 📝 1. Register User

### Endpoint

```
POST /auth/register
```

### Body (JSON)

```json
{
  "name": "Adii",
  "email": "adii@gmail.com",
  "password": "123456",
  "username": "adii_dev",
  "phone": "9999999999",
  "profilePic": "url"
}
```

### Response

* Sends email verification link

---

## 📧 2. Verify Email

### Endpoint

```
GET /auth/verify?token=YOUR_TOKEN
```

### Response

```
Email verified successfully
```

---

## 🔐 3. Login

### Endpoint

```
POST /auth/login
```

### Body

```json
{
  "username": "adii_dev",
  "password": "123456"
}
```

### Response

```json
{
  "token": "JWT_TOKEN"
}
```

---

# 🧾 USER APIs

---

## 👤 Get Current User

### Endpoint

```
GET /user/me
```

### Headers

```
Authorization: Bearer YOUR_TOKEN
```

---

# 📝 POST APIs

---

## ✍️ Create Post

### Endpoint

```
POST /posts
```

### Headers

```
Authorization: Bearer YOUR_TOKEN
```

### Body

```json
{
  "content": "Hello world!",
  "mediaUrl": "optional_url"
}
```

---

## 📜 Get All Posts

```
GET /posts
```

---

# ❤️ LIKE APIs

---

## 👍 Like Post

```
POST /posts/{postId}/like
```

## 👎 Unlike Post

```
DELETE /posts/{postId}/like
```

---

# 💬 COMMENT APIs

---

## 💬 Add Comment

```
POST /posts/{postId}/comment
```

### Body

```json
{
  "content": "Nice post!"
}
```

---

## 📜 Get Comments

```
GET /posts/{postId}/comments
```

---

# 📦 Media Upload (Supabase)

Supports:

* Profile photos
* Post media

Stored in Supabase bucket.

---

# 📧 Email System

* Gmail SMTP used
* Sends:

    * Verification email
    * Welcome email (optional)

---

# 🔒 Security

* JWT based authentication
* Stateless session
* Protected routes
* Custom JWT Filter

---

# ⚙️ Environment Variables

Add in `application.properties`:

```
spring.datasource.url=SUPABASE_DB_URL
spring.datasource.username=DB_USERNAME
spring.datasource.password=DB_PASSWORD

supabase.url=SUPABASE_URL
supabase.key=SUPABASE_KEY
supabase.bucket=BUCKET_NAME

spring.mail.username=YOUR_EMAIL
spring.mail.password=APP_PASSWORD
```

---

# 🧪 Testing APIs

Use:

* Postman
* Thunder Client
* Curl

Steps:

1. Register
2. Verify email
3. Login → copy token
4. Use token in secured APIs

---

# 🚀 How to Run

```bash
git clone <repo-url>
cd project
mvn spring-boot:run
```

---

# 📌 Features

✔ JWT Authentication
✔ Email Verification
✔ Supabase PostgreSQL
✔ Media Upload
✔ Like & Comment System
✔ Clean Architecture

---

# 📈 Future Improvements

* Follow / Unfollow system
* Notifications
* WebSockets (real-time feed)
* Redis caching
* Role-based access

---

# 👨‍💻 Author

Name: Adesh Kumar
Roll No.: 15
Backend Developer | Spring Boot | Supabase


