# User Activity Tracking System

A resilient, event-driven user activity tracking service built with Spring Boot and Apache Kafka.

## Requirements
- Docker and Docker Compose

## Setup Instructions
1. Build and start the services:
   ```bash
   docker-compose up --build
   ```
2. The application will be accessible at `http://localhost:8080`.
3. Kafka is exposed on `localhost:9092` for external tooling.

## Endpoints

- `POST /api/activity`: Ingest a user activity event.
- `GET /api/activity/{userId}`: Retrieve all activities for a specific user.
- `GET /api/activity/stats`: Retrieve aggregate statistics.
