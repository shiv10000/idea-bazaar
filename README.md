# IdeaBazaar

IdeaBazaar is an open-source Spring Boot platform where people can share, explore, and collaborate on startup ideas.

The long-term goal is to support posting startup ideas, browsing public ideas, upvoting, commenting, bookmarking, contacting idea owners, and adding admin moderation.

## Tech Stack

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- PostgreSQL
- Maven

Planned additions:

- Spring Security
- Swagger/OpenAPI
- Docker
- Deployment configuration

## Roadmap

### Phase 1: Project Initialization

- Initialize Spring Boot project
- Add PostgreSQL dependency
- Add basic project documentation
- Verify the application builds

### Phase 2: Idea CRUD

- Create idea entity
- Create idea API
- Get all ideas API
- Get idea by ID
- Update idea
- Delete idea

## Idea API

The first CRUD endpoints are available under `/api/ideas`.

| Method | Path | Description |
| --- | --- | --- |
| `POST` | `/api/ideas` | Create a startup idea |
| `GET` | `/api/ideas` | List startup ideas |
| `GET` | `/api/ideas/{id}` | Get one startup idea |
| `PUT` | `/api/ideas/{id}` | Update a startup idea |
| `DELETE` | `/api/ideas/{id}` | Delete a startup idea |

Example request:

```json
{
  "title": "AI-powered inventory assistant",
  "description": "An assistant that helps small businesses forecast stock needs.",
  "industry": "SaaS",
  "stage": "Concept",
  "ownerName": "Shivam",
  "contactEmail": "shivam@example.com"
}
```

### Phase 3: Users and Authentication

- Create user entity
- Add registration and login
- Add owner-based idea management

### Phase 4: Collaboration Features

- Comments
- Upvotes
- Bookmarks
- Contact idea owner

### Phase 5: Production Readiness

- Swagger docs
- Docker setup
- Deployment
- Admin moderation

## Branching Overview

- `main` contains stable production-ready code.
- `develop` contains the latest working development code.
- `feature/*` branches are used for new features.
- `bugfix/*` branches are used for bug fixes.
- `release/*` branches are used to prepare releases.

Pull requests are required before merging into `develop` or `main`. Do not push directly to `main`.

See [Branching Strategy](docs/branching-strategy.md) and [Git Workflow](docs/git-workflow.md) for details.

## Local Development

After the Spring Boot project is initialized:

```bash
./mvnw test
./mvnw spring-boot:run
```

The default datasource configuration targets PostgreSQL and reads credentials from environment variables.

For local development with PostgreSQL, set the database values and run the `dev` profile:

```bash
export DATABASE_URL=jdbc:postgresql://localhost:5432/idea_bazaar
export DATABASE_USERNAME=idea_bazaar
export DATABASE_PASSWORD=idea_bazaar
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```
