# Basic-Spring-Boot-Setup
This is a basic setup for a Spring Boot Application.
It is built with Java 21, Spring Boot 3.5.4, and Gradle 8, running on JDK 21

## Tech Stack
- **Backend:** Java 21 + Spring Boot 3.5.4
- **Build Tool:** Gradle 8
- **JDK:** Java 21
- **Database:** PostgreSQL
- **API Documentation:** SpringDoc OpenAPI

# Run Project
To run the project locally run the following command:
```
    ./gradlew bootRun
```

# Get Jar
To get the jar locally run the following command:
```
    ./gradlew bootJar
```

# Get dockerized app

## Local environment
To get the dockerized app to run locally, run the following command:
```
    docker compose -f docker-compose-local.yml up
```

## Render deploy
To get the dockerized app to run locally, run the following command:
```
    docker-compose up --build
```

# Clean Build
```
    ./gradlew clean build
```

# Run locally
```
    SPRING_PROFILES_ACTIVE=local ./gradlew bootRun
```