# Python Worker

## What This Worker Does

This worker listens to RabbitMQ appointment events.

Flow:

1. Spring Boot publishes appointment event
2. RabbitMQ stores event in queue
3. Python worker consumes event
4. Worker simulates notification
5. Worker calls Spring Boot API to update processing status

## Queue Used

```text
appointment.created.queue