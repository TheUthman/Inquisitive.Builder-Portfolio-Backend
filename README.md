# Inquisitive Builder Portfolio API

Spring Boot API for a public portfolio and a private, Clerk-authenticated owner area.

## What is included

- Flyway PostgreSQL schema for profiles, projects, technologies and contact messages.
- Public profile, published-project, article and technology endpoints.
- Clerk JWT resource-server integration and a server-side administrator allowlist (`ADMIN_CLERK_USER_ID`).
- Protected `GET /api/v1/admin/me`, profile/project management, and private message inbox endpoints.
- Input validation, consistent JSON errors, restrictive CORS, OpenAPI UI, health check, and a local PostgreSQL Compose service.

## Configure and run

1. Copy `.env.example` to `.env` and set the values. `CLERK_ISSUER_URL` must be the exact issuer for the Clerk instance; do not place it or database credentials in frontend variables.
2. Start PostgreSQL: `docker compose up -d db`.
3. Run the application with `DATABASE_URL`, `DATABASE_USERNAME`, `DATABASE_PASSWORD`, `ADMIN_CLERK_USER_ID`, `CLERK_ISSUER_URL`, and `FRONTEND_ORIGIN` available in the environment.
4. Visit `/swagger-ui/index.html` and `/actuator/health` after startup.

The frontend sends the current Clerk session token in `Authorization: Bearer <token>`. The API validates the token and compares its `sub` claim to `ADMIN_CLERK_USER_ID` for every admin operation. It never accepts a frontend-supplied role or an email address as administrator proof.

## Endpoint outline

- `GET /api/v1/profile`
- `PUT /api/v1/admin/profile`
- `GET /api/v1/projects`, `GET /api/v1/projects/{slug}`
- `POST|PUT|DELETE /api/v1/admin/projects`
- `GET /api/v1/technologies`
- `POST /api/v1/messages`, `GET|PATCH /api/v1/admin/messages`
- `GET /api/v1/articles`, `GET /api/v1/articles/{slug}`
- `POST|PUT|DELETE /api/v1/admin/articles`, `PATCH /api/v1/admin/articles/{id}/publish`
- `GET /api/v1/admin/me`
