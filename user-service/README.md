# User Service

Handles user registration, login, and JWT issuance.

Tech:
- Spring Boot
- Spring Security (JWT)
- Hibernate / JPA
- Oracle 12c

Key endpoints:
- `POST /api/users/register` — create new user.
- `POST /api/users/login` — authenticate user, returns JWT.
- `GET /api/users/me` — returns current user using JWT.
