# Spring Boot Backend

## What This Service Does

This service handles:

- user registration
- user login with JWT
- appointment booking
- appointment cancellation
- fetching user appointments
- fetching available slots
- publishing appointment events to RabbitMQ
- storing appointment logs/history

## Tech Used

- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- MySQL
- RabbitMQ
- Swagger/OpenAPI

## Main API Routes

### Auth

POST /api/auth/register

POST /api/auth/login

### Appointments

POST /api/appointments

GET /api/appointments/my

DELETE /api/appointments/{appointmentId}

GET /api/appointments/{appointmentId}/logs

GET /api/appointments/slots?doctorId=1&date=2026-06-25

PATCH /api/appointments/{appointmentId}/processing-status

## MySQL Database

Create database manually:

```sql
CREATE DATABASE healthcare_appointments;