# Transaction Service

Handles expenses, budgets, and savings goals for the Personal Finance Tracker.

Tech:
- Spring Boot
- Spring Security (JWT validation)
- Hibernate / JPA
- Oracle 12c
- REST client to `user-service` (microservices communication)

Key endpoints (requires `Authorization: Bearer <JWT>`):
- `POST /api/finance/transactions`
- `GET /api/finance/transactions`
- `POST /api/finance/budget`
- `GET /api/finance/goals`
- `POST /api/finance/goals`
- `PUT /api/finance/goals/{goalId}/progress`
- `GET /api/finance/summary/monthly?month=MM&year=YYYY`
