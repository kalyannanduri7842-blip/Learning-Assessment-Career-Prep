# SkillForge — Enterprise Smart Learning, Aptitude & Career Preparation Platform

Production-style full-stack **Smart Learning, Mock Assessment, Coding Practice, Interview Prep & Career Placement Platform** built with **Java 17+ / Spring Boot 3.4**, **Spring Security + JWT**, **MySQL 8 / H2**, and **React 18 + TypeScript + Redux Toolkit + Material UI + Recharts**.

> **Isolated Coding Evaluation Design:** SkillForge evaluates user-submitted solutions via a dedicated `CodeExecutionAdapter` service abstraction (`MOCK_SANDBOX` / external runner) and **never executes untrusted user code via `Runtime.exec` / `ProcessBuilder` on the main application server**.

## Ports & Services
- **Frontend SPA (`5188`):** `http://localhost:5188`
- **Backend REST API (`8100`):** `http://localhost:8100/api/v1`
- **Swagger / OpenAPI:** `http://localhost:8100/swagger-ui.html`
- **Database:** Embedded MySQL-mode H2 by default; MySQL `8.0` via `--spring.profiles.active=mysql` or `deployment/docker-compose.yml` (`3310`).

## 4 Seeded Role Accounts (Password: `SkillForge@1234`)
| Role | Email | Dashboard & Capabilities |
| :--- | :--- | :--- |
| `STUDENT` | `student@skillforge.demo` | Timed mock tests, coding practice, interview flashcards, resume PDF builder, leaderboard & analytics |
| `INSTRUCTOR` | `instructor@skillforge.demo` | Aptitude question bank, mock exams, coding challenges, learning materials & exam analytics |
| `PLACEMENT_COORDINATOR` | `coordinator@skillforge.demo` | Student placement readiness analytics, college leaderboards & cohort monitoring |
| `ADMIN` | `admin@skillforge.demo` | Full platform governance, user activation/deactivation, announcements, leaderboard controls & audit logs |

## Local Quick Start
```bash
# 1. Backend tests & API server
cd backend
mvn test
mvn spring-boot:run

# 2. Frontend tests & Vite dev server
cd frontend
npm install
npm test
npm run dev
```

## Docker Deployment
```bash
docker compose -f deployment/docker-compose.yml up --build
```
