# Personal Expense Tracker

Simple Spring Boot API to manage personal expenses.

## Front end Reposirory Url
https://github.com/PraveenWijewardana/Personal-Expense-Tracker-web

## Preview
<img width="1166" height="445" alt="Screenshot 2026-07-16 at 3 58 30 PM" src="https://github.com/user-attachments/assets/b70d192c-10a2-45c4-91e7-29bc598db180" />


## Tech Stack
- Java 26
- Spring Boot (Web MVC, Data JPA, Validation)
- MySQL
- Maven
- Lombok
- ModelMapper

## Setup

1. Clone the project
2. Create database:
   ```sql
   CREATE DATABASE expense_tracker;
   ```
3. Add environment variables (`.env` or IDE run config):
   ```env
   DB_HOST=localhost
   DB_PORT=3306
   DB_NAME=expense_tracker
   DB_USERNAME=root
   DB_PASSWORD=root123
   ```
4. Run app:
   ```bash
   ./mvnw spring-boot:run
   ```

## Configuration (`application.yaml`)

```yaml
spring:
  config:
    import: optional:file:.env[.properties]

  datasource:
    url: jdbc:mysql://${DB_HOST:localhost}:${DB_PORT:3306}/${DB_NAME:expense_tracker}
    username: ${DB_USERNAME:root}
    password: ${DB_PASSWORD:root123}

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

## Main APIs

### Expense APIs
- `POST /expenses/add`
- `GET /expenses/get-all?page=0` (size = 10, sort by `amount` desc)
- `GET /expenses/get-by-id?id={uuid}`
- `PUT /expenses/update-by-id`
- `DELETE /expenses/delete-by-id?id={uuid}`
- `GET /expenses/total-expense`
- `GET /expenses/total-expense-by-category`
- `GET /expenses/get-by-name?name={name}`
- `GET /expenses/get-by-category?category={category}`


## Notes
- `ddl-auto: update` auto-creates/updates tables from entities.
- Configure CORS globally in `CorsConfig`.
