# API Documentation — AI Interview Question Generator

Base URL (local): `http://localhost:8080/api`

All endpoints except `/auth/register` and `/auth/login` require:

```
Authorization: Bearer <jwt-token>
```

---

## 1. Register

`POST /auth/register`

**Request body**
```json
{
  "name": "Jane Doe",
  "email": "jane@example.com",
  "password": "password123"
}
```

**Response `201 Created`**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "tokenType": "Bearer",
  "userId": 1,
  "name": "Jane Doe",
  "email": "jane@example.com",
  "role": "USER"
}
```

Errors: `409 Conflict` if the email is already registered, `400 Bad Request` on validation failure.

---

## 2. Login

`POST /auth/login`

**Request body**
```json
{
  "email": "jane@example.com",
  "password": "password123"
}
```

**Response `200 OK`** — same shape as register.

Errors: `401 Unauthorized` on bad credentials.

---

## 3. Generate Interview Questions

`POST /ai/generate` (requires auth)

**Request body**
```json
{
  "technology": "React",
  "difficulty": "Intermediate",
  "experience": "1-3 years",
  "count": 10
}
```

**Response `200 OK`**
```json
{
  "historyId": 12,
  "technology": "React",
  "difficulty": "Intermediate",
  "experience": "1-3 years",
  "qaList": [
    { "question": "What is the virtual DOM?", "answer": "..." }
  ],
  "tips": ["Practice explaining trade-offs out loud", "..."],
  "createdDate": "2026-07-04 10:15:00"
}
```

Errors: `502 Bad Gateway` if the Gemini API call fails or returns an unparsable response, `400 Bad Request` on validation failure.

---

## 4. Get History

`GET /history` (requires auth)

**Response `200 OK`** — array of history items, most recent first, same shape as the generate response items (`id` instead of `historyId`).

---

## 5. Delete History Item

`DELETE /history/{id}` (requires auth)

**Response `204 No Content`**

Errors: `404 Not Found` if the record doesn't exist or doesn't belong to the authenticated user.

---

## Standard Error Shape

All errors follow this shape:

```json
{
  "timestamp": "2026-07-04T10:15:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/auth/register",
  "details": ["Password must be at least 6 characters"]
}
```
