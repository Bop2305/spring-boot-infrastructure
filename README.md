# Spring Boot Infrastructure

Demo project: Java 25 + Spring Boot + Gradle (Groovy DSL) + PostgreSQL + Redis + Kafka.

## Requirements

- JDK 25
- Gradle 8.14+ (or use the Gradle Wrapper)
- Docker containers already running:
  - PostgreSQL: `localhost:5432`, database `dev_db`, user `postgres`, password `postgres123`
  - Redis: `localhost:6379`, password `redis123`
  - Kafka: `localhost:9092`

The configuration matches the Docker commands from the setup guide. If your credentials or ports differ, update `src/main/resources/application-local.yml`.

## Build and run

```powershell
java -version
gradle -v
gradle clean bootRun
```

Application: `http://localhost:8081`

Health: `http://localhost:8081/actuator/health`

## REST API

Create user:

```http
POST http://localhost:8081/api/users
Content-Type: application/json

{
  "name": "Nguyen Van A",
  "email": "a@example.com"
}
```

List users:

```http
GET http://localhost:8081/api/users
```

Get user (Redis cache):

```http
GET http://localhost:8081/api/users/1
```

Update user:

```http
PUT http://localhost:8081/api/users/1
Content-Type: application/json

{
  "name": "Nguyen Van A Updated",
  "email": "a.updated@example.com"
}
```

Delete user:

```http
DELETE http://localhost:8081/api/users/1
```

## Kafka

Publish a message:

```http
POST http://localhost:8081/api/messages
Content-Type: application/json

{
  "message": "Hello Kafka"
}
```

The consumer listens to topic `demo.messages`; received messages appear in the application console.

## IntelliJ IDEA

Open the project folder and select `build.gradle` as a Gradle project. Set Gradle JVM to JDK 25.

## Notes

- `ddl-auto: update` is for local development only.
- Redis caches `GET /api/users/{id}` for 10 minutes and evicts the entry after update/delete.
- Kafka listener uses consumer group `infrastructure-demo`.
- Do not use the sample passwords in production.
