# JPA H2 Project

A simple Spring Boot REST API demonstrating JPA persistence with an in-memory H2 database.

## Tech Stack

- **Java** 17
- **Spring Boot** 4.0.6
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Lombok**
- **Maven**

## Project Structure

```
src/main/java/com/jpa/h2/project/
├── JpaH2ProjectApplication.java   # Application entry point
├── entity/
│   └── User.java                  # JPA entity mapped to table app_user
├── repository/
│   └── UserRepository.java        # Spring Data JPA repository
├── service/
│   └── UserService.java           # Business logic layer
└── controller/
    └── UserController.java        # REST controller
```

## API Endpoints

Base path: `/api/v1/users`

| Method | Endpoint        | Description       |
|--------|-----------------|-------------------|
| POST   | `/api/v1/users` | Create a new user |
| GET    | `/api/v1/users` | List all users    |

### Example Request — Create User

```http
POST /api/v1/users
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com"
}
```

## Database

The application uses an H2 in-memory database configured as follows:

| Property       | Value                  |
|----------------|------------------------|
| URL            | `jdbc:h2:mem:testdb`   |
| Username       | `root`                 |
| DDL auto       | `update`               |
| Console path   | `/h2-console`          |

The H2 web console is enabled and accessible at `http://localhost:8080/h2-console` while the application is running.

## Running the Application

**Prerequisites:** Java 17, Maven

```bash
# Clone the repository
git clone <repository-url>
cd JPA-h2-project

# Build and run
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080` by default.

## Running Tests

```bash
./mvnw test
```
