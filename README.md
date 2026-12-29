# Task Management API

## The problem

In a shared task system, many users keep their data in the same database. If the backend trusts the user ID sent in the URL, anyone who is logged in can change that number and read or delete another person's tasks. This is a common API security flaw, known as broken object level authorization.

## The solution

This REST API lets users manage their tasks while keeping each user's data private:

- **Who are you?** Users log in with an encrypted password and receive a signed JWT, which is checked on every request.
- **Is this yours?** The service layer compares the logged-in user with the user ID in the URL, and rejects the request with 403 if they don't match.
- **Does it exist?** Missing users and tasks return a clear 404 message.

## Features

- User registration with BCrypt password hashing
- Login that returns a JWT, valid for 1 hour
- Create, list, view and delete tasks
- Ownership check on every task request
- Custom exceptions with correct HTTP status codes
- Passwords are never returned in a response

## Tech stack

| Area | Technology |
|---|---|
| Language | Java 25 |
| Framework | Spring Boot 4.2.1, Spring MVC |
| Security | Spring Security, JWT (JJWT 0.13.0) |
| Database | MySQL 8, Spring Data JPA, Hibernate |
| Tools | Maven, Lombok, ModelMapper, Postman |

## How a request flows

```mermaid
flowchart LR
    Client -->|JSON + token| Filter[JWT filter]
    Filter --> Controller
    Controller -->|DTO| Service
    Service -->|Entity| Repository
    Repository --> MySQL[(MySQL)]
```

## Database

One user has many tasks.

| Table | Columns |
|---|---|
| `users` | `id`, `name`, `email` (unique), `password` |
| `task` | `id`, `taskname`, `users_id` (foreign key to `users`) |

Hibernate creates both tables when the application starts.

## API endpoints

| Method | URL | Token | Description | Success |
|---|---|---|---|---|
| POST | `/api/auth/register` | No | Register a user | 201 |
| POST | `/api/auth/login` | No | Log in and get a token | 200 |
| POST | `/api/{userid}/tasks` | Yes | Create a task | 201 |
| GET | `/api/{userid}/tasks` | Yes | Get all tasks of the user | 200 |
| GET | `/api/{userid}/tasks/{taskid}` | Yes | Get one task | 200 |
| DELETE | `/api/{userid}/tasks/{taskid}` | Yes | Delete a task | 200 |

### Error responses

| Status | When |
|---|---|
| 400 | An ID in the URL is not a number |
| 401 | Wrong email or password, or a missing, invalid or expired token |
| 403 | The user ID in the URL is not the logged-in user |
| 404 | The user or task does not exist |

## Run it locally

You need JDK 25 and MySQL 8.

1. Clone the repository:

   ```bash
   git clone https://github.com/YSandhya-Pallapu/task-management-api.git
   cd task-management-api
   ```

2. Create the database:

   ```sql
   CREATE DATABASE taskproject;
   ```

3. Create the file `src/main/resources/secrets.properties`. Git ignores it, so your passwords stay on your computer.

   ```properties
   spring.datasource.username=root
   spring.datasource.password=your_mysql_password
   jwt.secret=a_random_text_of_at_least_32_characters
   ```

4. Import the folder in Eclipse with **File > Import > Existing Maven Projects**, then run `ProjectApplication`.

The API starts at `http://localhost:8081`.

## Try it

**Register:** `POST /api/auth/register`

```json
{
  "name": "Rahul",
  "email": "rahul@example.com",
  "password": "rahul123"
}
```

**Log in:** `POST /api/auth/login`

```json
{
  "email": "rahul@example.com",
  "password": "rahul123"
}
```

Response:

```json
{
  "token": "eyJhbGciOi...",
  "tokenType": "Bearer"
}
```

**Create a task:** `POST /api/{userid}/tasks`, with the header `Authorization: Bearer <token>`

```json
{
  "taskname": "Fix the API issues"
}
```

## Project structure

```
src/main/java/com/taskmangement/Project
├── controller              REST endpoints
├── service                 service interfaces
├── serviceImplementation   business logic
├── repository              Spring Data JPA repositories
├── entity                  Users, Task
├── payload                 DTOs for requests and responses
├── exception               custom exceptions
├── security                JWT provider, JWT filter, user details service
└── securityconfig          Spring Security configuration
```

## Design decisions

- **Stateless authentication:** the server stores no sessions, because each request carries its own signed token.
- **Ownership check in the service layer:** one method protects every task operation.
- **DTOs instead of entities:** the API format stays independent of the database tables.
- **Secrets outside Git:** the database password and JWT key are loaded from a local file that is not committed.

## Planned improvements

- Update a task and mark it as completed
- Validate request data
- Unit and integration tests
- Swagger / OpenAPI documentation

## Author

SANDHYA
