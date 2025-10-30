# RAG Chat Storage Microservice (Spring Boot)

## Quick start

1. Copy `.env.example` to `.env` and fill values.
2. Run with Docker Compose (local Postgres):

```bash
docker compose up --build
```

Or build jar locally:

```bash
mvn -DskipTests package
java -jar target/rag-chat-0.0.1-SNAPSHOT.jar
```

## APIs

Base: `http://localhost:8080/api/v1`

Authentication: `X-API-KEY` header (value set in .env / application.yml)

- `POST /api/v1/sessions` — create session
- `PATCH /api/v1/sessions/{id}` — rename
- `POST /api/v1/sessions/{id}/favorite` — toggle favorite
- `DELETE /api/v1/sessions/{id}` — delete
- `GET /api/v1/sessions` — list sessions
- `POST /api/v1/sessions/{id}/messages` — add message
- `GET /api/v1/sessions/{id}/messages` — list messages

Swagger UI: `/swagger-ui.html` or `/swagger-ui/index.html`
