# Healthcare Appointment Platform

A simplified healthcare appointment management platform.

## Tech Stack

- Spring Boot
- Python
- RabbitMQ
- MySQL
- JWT Authentication
- Swagger/OpenAPI
- React + Vite

## Features

- User registration and login
- JWT-based authentication
- Fetch available appointment slots
- Book appointment
- Cancel appointment
- View user appointments
- Appointment logs/history
- Event-driven notification processing using RabbitMQ
- Python worker consumes appointment events
- Processing status updates shown in frontend

## Project Structure

```text
healthcare-appointment-platform/
  backend-spring/
  worker-python/
  frontend/
  screenshots/
  README.md

**## How to Run**

1. Start RabbitMQ

    rabbitmq-server
    RabbitMQ UI:  http://localhost:15672
    Default login:guest / guest

2. Start Backend

    cd backend-spring
    mvn spring-boot:run
    Swagger: http://localhost:8080/swagger-ui/index.html

3. Start Python Worker

    cd worker-python
    pip install -r requirements.txt
    python worker.py

4. Start Frontend

    cd frontend
    npm install
    npm run dev
    Frontend URL: http://localhost:5173

## Demo Flow

1. Register or login user.
2. Fetch available appointment slots.
3. Book an appointment.
4. Spring Boot saves appointment and publishes RabbitMQ event.
5. Python worker consumes event and simulates notification processing.
6. Worker updates appointment processing status.
7. User can view appointment history and status.

## API Documentation
    Swagger is available after running backend: http://localhost:8080/swagger-ui/index.html

## Notes

This project uses fixed 30-minute demo slots between 09:00 and 17:00. For production, I would add separate doctor management and doctor availability tables.