# Country API

A Java and Spring Boot project for storing and editing country records in MySQL. Records include names, ISO codes, population, and area.

## What it demonstrates

- A REST controller for HTTP requests and a separate layer for application rules.
- A storage interface backed by Spring Data JPA and MySQL.
- Centralized error handling for invalid, missing, or conflicting country records.

## Run locally

Requirements: Java 25, Maven, and a local MySQL instance. Create a development database and a dedicated local user with access to it. Supply your own values through Spring Boot's environment variables rather than committing credentials.

```sh
export SPRING_DATASOURCE_URL='jdbc:mysql://localhost:3306/countries_db'
export SPRING_DATASOURCE_USERNAME='your_local_user'
read -rs SPRING_DATASOURCE_PASSWORD
export SPRING_DATASOURCE_PASSWORD
mvn spring-boot:run
```

From another terminal, try `curl --fail http://localhost:8080/api/ping` and `curl --fail http://localhost:8080/api/country`.

## API

| Method | Path | Purpose |
| --- | --- | --- |
| GET | `/api/ping` | Check that the service responds |
| GET | `/api/country` | List country records |
| GET | `/api/country/{code}` | Look up a record by code |
| POST | `/api/country` | Create a record |
| PATCH | `/api/country/{code}` | Edit a record |
| DELETE | `/api/country/{code}` | Delete a record |

The repository includes a Spring application-context test, not a full API integration suite. This project is documented for local development.
