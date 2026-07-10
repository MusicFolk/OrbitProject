# Orbit Backend - Project Structure

Spring Boot skeleton generated from the Orbit team slide deck (entities, features,
tech stack, and architecture slides). This is a **scaffold**: package layout,
entities, repositories, and method signatures are in place; business logic in
services/controllers is left as `TODO`.

## Tech stack (slide 8)
Java 21 · Spring Boot 3.3 · Spring Data JPA · PostgreSQL · Spring Security ·
Thymeleaf (server-rendered UI) · springdoc-openapi/Swagger · JUnit 5 + Mockito · Lombok

## Package layout

```
src/main/java/com/teamorbit/orbit/
├── OrbitApplication.java
├── config/          SecurityConfig, OpenApiConfig
├── controller/       Thymeleaf + REST endpoints (Auth, Event, Rsvp, Comment, Review, Admin, User)
├── service/          Business logic per feature area
├── repository/       Spring Data JPA repositories
├── model/            JPA entities: User, Event, Rsvp, Comment, Review, Category
│   └── enums/        Role, RsvpStatus
├── dto/
│   ├── request/       Input payloads (Register, Login, Event, Rsvp, Comment, Review)
│   └── response/       Output payloads (Event, User, Attendee)
├── security/          UserDetailsServiceImpl, SecurityUser
├── exception/          GlobalExceptionHandler + custom exceptions
└── mapper/             (empty - add entity<->DTO mappers here, e.g. MapStruct or manual)

src/main/resources/
├── application.yml, application-dev.yml
├── templates/          Thymeleaf pages (auth/, events/, admin/)
└── static/css, static/js

src/test/java/...       Mirrors main package structure (service/controller/repository tests)
```

## Slide → code mapping

| Slide | Maps to |
|---|---|
| Slide 4 (Must-Haves) | EventController/Service (CRUD, browse/search/filter), RsvpController/Service (RSVP, attendee list), AdminController/Service |
| Slide 5 (Nice-to-Have) | ReviewController/Service (ratings), RsvpService.getUserEvents (past/upcoming) — email notifications and event queueing are not scaffolded yet |
| Slide 6 (Core workflow) | AuthController (register/login), EventController (create/browse/RSVP), AdminController (dashboard/manage) |
| Slide 7 (Entities + architecture) | model/ package for entities; controller/ for API; templates/ for Thymeleaf UI; PostgreSQL via application.yml |
| Slide 8 (Tech stack) | pom.xml dependencies |

## Not yet implemented (left as TODO)
- JWT/session wiring beyond the basic `SecurityConfig` form-login skeleton
- Filtering logic in `EventRepository`/`EventService` (Specification-based city/category/date filter)
- Mapping between entities and DTOs (add a `mapper/` class or MapStruct)
- Thymeleaf template content beyond placeholders
- Nice-to-have features: event queue/waitlist, email notifications

## Running (once business logic is filled in)
```
mvn spring-boot:run
```
Requires a local PostgreSQL database matching `application-dev.yml` (`orbit` db, `orbit_user`/`orbit_pass`, or override via env vars).
