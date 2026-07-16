# Deployment Guide

This guide covers deploying the AI Interview Question Generator with:
- **Backend** → Render
- **Frontend** → Vercel
- **Database** → Railway MySQL

## 1. Database — Railway MySQL

1. Create a new project on Railway and provision a **MySQL** plugin.
2. Note the connection details Railway provides: host, port, database name, username, password.
3. Optionally run `docs/database_schema.sql` against it (or let Hibernate auto-create tables on first backend boot, since `spring.jpa.hibernate.ddl-auto=update`).

## 2. Backend — Render

1. Push the `backend/` folder to a GitHub repository.
2. In Render, create a new **Web Service**, connect the repo, and set:
   - **Build command:** `mvn clean package -DskipTests`
   - **Start command:** `java -jar target/ai-interview-question-generator-1.0.0.jar`
3. Add environment variables in Render's dashboard:
   | Key | Value |
   |---|---|
   | `DB_USERNAME` | Railway MySQL username |
   | `DB_PASSWORD` | Railway MySQL password |
   | `SPRING_DATASOURCE_URL` | `jdbc:mysql://<railway-host>:<port>/<db>?useSSL=false&serverTimezone=UTC` (override `spring.datasource.url` directly, or edit `application.properties`) |
   | `JWT_SECRET` | A long, random, secret string (never reuse the default) |
   | `GEMINI_API_KEY` | Your Google Gemini API key |
   | `CORS_ALLOWED_ORIGINS` | Your deployed Vercel frontend URL, e.g. `https://your-app.vercel.app` |
4. Deploy. Render will build and expose a public HTTPS URL, e.g. `https://interview-generator-api.onrender.com`.

## 3. Frontend — Vercel

1. Push the `frontend/` folder to a GitHub repository (or a subfolder of the same repo).
2. In Vercel, import the project and set the **root directory** to `frontend`.
3. Set the environment variable:
   | Key | Value |
   |---|---|
   | `VITE_API_BASE_URL` | `https://interview-generator-api.onrender.com/api` |
4. Build command: `npm run build`. Output directory: `dist`.
5. Deploy. Vercel will give you a public URL, e.g. `https://ai-interview-generator.vercel.app`.

## 4. Post-Deployment Checklist

- [ ] Confirm `CORS_ALLOWED_ORIGINS` on the backend matches the exact Vercel URL (including `https://`, no trailing slash).
- [ ] Test `/api/auth/register` and `/api/auth/login` via Postman against the live backend URL.
- [ ] Test the full generate-question flow end-to-end from the deployed frontend.
- [ ] Rotate `jwt.secret` and `gemini.api.key` to production-only values — never commit real secrets to git.
- [ ] Enable Render's health check on `/actuator/health` if you add the Actuator dependency (optional).

## Local Development (for reference)

```bash
# Backend
cd backend
mvn spring-boot:run

# Frontend
cd frontend
npm install
npm run dev
```

Backend runs on `http://localhost:8080`, frontend on `http://localhost:5173`.
