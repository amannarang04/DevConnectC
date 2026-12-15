# DevConnect API - Group C Lab 01

Spring Boot REST API for Developer and Project profiles. The API uses PostgreSQL, Spring Data JPA, service-layer mapping, and DTOs at the HTTP boundary.

## Run locally

Set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` in the environment, create the database, then run:

```bash
./mvnw spring-boot:run
```

On Windows use `mvnw.cmd`. The default database URL is `jdbc:postgresql://localhost:5432/devconnectc`.

## API endpoints

Developers: `GET /api/v1/developers`, `GET /api/v1/developers/{id}`, `GET /api/v1/developers/search?skill=Java`, `POST`, `PUT /{id}`, and `PATCH /{id}`.

Projects: `GET /api/v1/projects`, `GET /api/v1/projects/{id}`, `GET /api/v1/projects/search?skill=Java`, `GET /api/v1/projects/developer/{developerId}`, `POST`, `PUT /{id}`, and `PATCH /{id}`.

Create a developer before creating a project. Project creation accepts `ownerId`; response DTOs expose IDs and scalar summaries instead of recursive JPA entities.

## Verification checklist

- Create and retrieve developers and projects.
- List all records and search by matching and nonmatching skills.
- Run full and partial updates; confirm omitted PATCH fields remain unchanged.
- Check missing IDs and duplicate developer email/phone conflicts.
- Restart the application and confirm data remains in PostgreSQL.
- Keep database credentials in environment variables; never commit them.
