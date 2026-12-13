# MarketHub — Enterprise Java Full-Stack E-Commerce

MarketHub is a modular, API-first e-commerce application with a React storefront and a Spring Boot backend.

## Stack
- Frontend: React 18, Vite, React Router, Axios, plain CSS with light/dark themes
- Backend: Java 21, Spring Boot 3.4, Spring Web, Spring Data JPA, Spring Security, Bean Validation
- Database: MySQL 8 (H2 in-memory profile for quick local development)
- API docs: springdoc OpenAPI
- Tests: JUnit 5, Spring Boot Test
- Dev environment: Docker Compose

## Project layout
```text
MarketHub/
├── frontend/                 # React application
├── backend/                  # Spring Boot REST API
├── docs/                     # Architecture and API notes
├── docker-compose.yml
├── .env.example
└── README.md
```

## Run locally

### Option A — Quick demo (H2, no MySQL required)
Terminal 1:
```bash
cd backend
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```
Terminal 2:
```bash
cd frontend
npm install
npm run dev
```
Open http://localhost:5173. The API runs at http://localhost:8080.

Demo API data is seeded automatically in the `dev` profile. The demo mode exposes catalog, cart, order, review and assistant endpoints. Authentication and role enforcement are not yet production-ready; the current security configuration is permissive for local demonstration. Do not expose this demo API to the public internet or use real customer data.

### Option B — Docker + MySQL
```bash
cp .env.example .env
docker compose up --build
```
Frontend: http://localhost:5173  
Backend: http://localhost:8080  
Swagger: http://localhost:8080/swagger-ui.html

## Backend configuration
Environment variables:
- `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`
- `JWT_SECRET` (replace with a strong secret before deployment)
- `AI_API_KEY` (optional; assistant falls back to catalog-aware local responses)
- `AI_API_URL` (optional provider-compatible chat-completions endpoint)

## Included functional areas
- Product catalog, search, category filtering, sorting and pagination
- Persistent cart API and client cart experience
- Customer/admin/seller role model and security configuration foundation
- Admin product management endpoints
- Order creation and order history API foundation
- Product reviews API foundation
- AI shopping assistant endpoint with catalog context and safe fallback responses
- Responsive storefront, product details, cart, account, admin and assistant views
- Theme toggle with local preference
- OpenAPI documentation, validation, exception handling, Docker and tests

## Production-readiness notes
This is a runnable portfolio foundation, not a claim of audited production readiness. Before accepting real customers or payments, complete provider-specific payment integration, email delivery, refresh-token rotation, rate limiting, secrets management, fraud controls, privacy/legal review, observability, load testing and security testing. Never store card data. The payment module is deliberately a provider-neutral integration boundary and does not simulate a successful real payment.
