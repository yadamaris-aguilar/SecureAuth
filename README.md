# SecureAuth

A Java Spring Boot authentication system focused on secure user registration and login functionality.

## Overview

SecureAuth is a backend authentication project built with Java and Spring Boot. It allows users to register accounts, securely store passwords using BCrypt hashing, and verify login credentials.

The project is designed to explore backend development, database integration, and foundational cybersecurity practices.

## Features

- **User Registration:** Create accounts with a username, email, and password.
- **Password Hashing:** Uses BCrypt to hash passwords before storing them.
- **Login Verification:** Checks submitted credentials against stored user information.
- **Duplicate Account Prevention:** Prevents registration with an existing username or email.
- **Database Integration:** Uses SQLite and Spring Data JPA to persist user information.
- **Automated Tests:** Includes unit tests for user service functionality.

## Technologies Used

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- SQLite
- Maven
- JUnit
- Mockito
- BCrypt

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/users/register` | Register a new user |
| POST | `/api/users/login` | Verify login credentials |

## Example Registration Request

```json
{
  "username": "johndoe",
  "email": "john@example.com",
  "password": "examplePassword123"
}
```

### Example Login Request

```json
{
  "username": "johndoe",
  "password": "examplePassword123"
}
```

## Running the Project Locally

1. Clone the repository:

```bash
git clone https://github.com/yadamaris-aguilar/SecureAuth.git
```

2. Navigate into the project directory:

```bash
cd SecureAuth
```

3. Run the application:

```bash
./mvnw spring-boot:run
```

On Windows, use:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs locally at:

`http://localhost:8080`

## Running Tests

Run the automated tests with:

```powershell
.\mvnw.cmd test
```

## Current Development Status

SecureAuth is an ongoing project. Current functionality includes user registration, BCrypt password hashing, and login credential verification.

Future improvements include:

- Session-based or token-based authentication
- Input validation and stronger error handling
- Authorization for protected endpoints
- Additional security and API integration tests
