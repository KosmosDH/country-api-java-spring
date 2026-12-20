# Country API

[Русская версия ↓](#на-русском)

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

---

## На русском

API на Java и Spring Boot для хранения и редактирования данных о странах в MySQL. Записи содержат названия, коды ISO, население и площадь.

### Как устроено

REST-контроллер принимает запросы, отдельный слой проверяет правила приложения, а Spring Data JPA работает с MySQL. Ошибки некорректных, отсутствующих и конфликтующих записей обрабатываются централизованно.

### Локальный запуск

Нужны Java 25, Maven и локальный MySQL. Создай базу и отдельного пользователя для разработки. Задай параметры подключения переменными `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` и `SPRING_DATASOURCE_PASSWORD`, как в английском примере выше. Не коммить пароль в репозиторий.

Запусти `mvn spring-boot:run`. В другом терминале проверь `curl --fail http://localhost:8080/api/ping` и `curl --fail http://localhost:8080/api/country`. Маршруты получения, создания, изменения и удаления записей перечислены в таблице выше.

В репозитории есть тест запуска контекста Spring, а не полный набор интеграционных тестов API. Инструкции рассчитаны на локальную разработку.
