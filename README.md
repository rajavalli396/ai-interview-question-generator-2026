# AI Interview Question Generator

An AI-powered full-stack web application that generates personalized technical interview questions — with detailed answers and interview tips — using the Google Gemini API. Built as a production-style reference project: clean layered architecture, JWT authentication, and a modern React UI.

![Architecture](docs/architecture_diagram.svg)

## Features

- User registration & login secured with JWT
- AI-generated interview questions based on **technology**, **difficulty**, and **experience**
- Detailed answers and practical interview tips generated alongside each question set
- Save / view / delete interview history, scoped per user
- Responsive UI with light/dark mode
- Centralized validation and exception handling on the backend
- Clean MVC + service/repository architecture (SOLID principles)

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot 3.3.2, Spring Security, Spring Data JPA, Hibernate |
| Auth | JWT (jjwt) |
| Database | MySQL |
| AI | Google Gemini API (`gemini-1.5-flash`) |
| Frontend | React 18, Vite, Tailwind CSS, Axios, React Router |
| Tooling | Maven, Postman, Git |

## Project Structure

```
ai-interview-generator/
├── backend/
│   └── src/main/java/com/interviewgen/app/
│       ├── controller/      # REST endpoints
│       ├── service/         # Business logic
│       ├── repository/      # Spring Data JPA repositories
│       ├── entity/          # JPA entities (User, InterviewHistory)
│       ├── dto/             # Request/response DTOs
│       ├── security/        # JWT filter, UserDetails, JwtUtil
│       ├── config/          # Security & WebClient configuration
│       ├── ai/              # Gemini prompt builder, client, response parser
│       ├── exception/       # Custom exceptions + global handler
│       └── util/            # JSON conversion helpers
├── frontend/
│   └── src/
│       ├── api/             # Axios client + endpoint wrappers
│       ├── context/         # AuthContext (JWT session state)
│       ├── components/      # Navbar, Sidebar, ProtectedRoute, QuestionCard
│       ├── pages/           # Login, Register, Dashboard, GenerateQuestions, History
│       └── hooks/           # useDarkMode
└── docs/
    ├── database_schema.sql
    ├── API_DOCUMENTATION.md
    ├── DEPLOYMENT_GUIDE.md
    ├── postman_collection.json
    ├── architecture_diagram.svg
    ├── er_diagram.svg
    └── flowchart.svg
```

## Database Schema

![ER Diagram](docs/er_diagram.svg)

**`users`**: `id`, `name`, `email` (unique), `password` (bcrypt-hashed), `role`, `created_date`

**`interview_history`**: `id`, `technology`, `difficulty`, `experience`, `questions` (JSON), `answers` (JSON), `tips` (JSON), `created_date`, `user_id` (FK)

Full DDL: [`docs/database_schema.sql`](docs/database_schema.sql)

## REST API

| Method | Endpoint | Auth | Description |
|---|---|---|---|
| POST | `/api/auth/register` | No | Register a new user |
| POST | `/api/auth/login` | No | Log in and receive a JWT |
| POST | `/api/ai/generate` | Yes | Generate questions/answers/tips via Gemini |
| GET | `/api/history` | Yes | List the user's saved question sets |
| DELETE | `/api/history/{id}` | Yes | Delete a saved question set |

Full request/response examples: [`docs/API_DOCUMENTATION.md`](docs/API_DOCUMENTATION.md)
Import into Postman: [`docs/postman_collection.json`](docs/postman_collection.json)

## Application Workflow

![Flowchart](docs/flowchart.svg)

## Getting Started (Local Development)

### Prerequisites
- Java 17+, Maven 3.9+
- Node.js 18+
- MySQL 8.x running locally
- A Google Gemini API key ([Google AI Studio](https://aistudio.google.com/))

### 1. Backend

```bash
cd backend
```

Set environment variables (or edit `src/main/resources/application.properties` directly):

```bash
export DB_USERNAME=root
export DB_PASSWORD=your_mysql_password
export JWT_SECRET=$(openssl rand -base64 48)
export GEMINI_API_KEY=your_gemini_api_key
```

Run:

```bash
mvn spring-boot:run
```

The API starts on `http://localhost:8080`. MySQL schema is auto-created on first run (`spring.jpa.hibernate.ddl-auto=update`).

### 2. Frontend

```bash
cd frontend
npm install
cp .env.example .env   # adjust VITE_API_BASE_URL if needed
npm run dev
```

The app starts on `http://localhost:5173`.

## Deployment

See [`docs/DEPLOYMENT_GUIDE.md`](docs/DEPLOYMENT_GUIDE.md) for step-by-step instructions deploying:
- Backend → Render
- Frontend → Vercel
- Database → Railway MySQL

## Security Notes

- Passwords are hashed with BCrypt — never stored in plain text.
- JWTs are signed with HS256; the secret **must** be overridden in production via `JWT_SECRET`.
- All `/api/history/**` and `/api/ai/**` endpoints are scoped to the authenticated user; a user can never read or delete another user's data.
- CORS is restricted to the configured frontend origin(s) via `CORS_ALLOWED_ORIGINS`.

## Resume-Ready Summary

> Built a full-stack AI-powered interview preparation platform using Java, Spring Boot, React, MySQL, and the Google Gemini API — implementing JWT authentication, REST APIs, prompt engineering, and history management with a clean, layered architecture.

## License

This project was generated as a personal / academic portfolio project. Free to use and modify.
