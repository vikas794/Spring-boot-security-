# Spring Boot Security Learning Project

This project is a comprehensive Spring Boot application designed to serve as a reference and learning tool for implementing various security mechanisms. It covers everything from basic authentication to advanced topics like JWT, OAuth2, role-based access control (RBAC), and more.

## ✅ Core Features

- **JWT (JSON Web Token) Authentication**: Secure REST APIs using JWT for stateless authentication. Includes token generation, validation, and refresh token capabilities.
- **OAuth2 Integration**: Login with external providers like Google.
- **Role-Based Access Control (RBAC)**: Secure endpoints based on user roles (`ADMIN`, `USER`, `MANAGER`).
- **Hybrid User Storage**: Supports both in-memory users for quick testing and persistent users stored in a database via JPA.
- **Password Encryption**: Uses `BCryptPasswordEncoder` to securely store user passwords.
- **CORS and CSRF Handling**: Properly configured CORS for frontend integration and CSRF protection.
- **Custom Security Filters**: A custom `JwtAuthenticationFilter` to process JWTs in the security chain.
- **Login, Logout & Session Management**: Endpoints for login and logout, with token expiration handling.
- **Custom Exception Handling**: A global exception handler for auth-related errors.
- **API Documentation**: Integrated Swagger (OpenAPI) for interactive API documentation.

## 📁 Project Structure

The project follows a standard layered architecture to promote separation of concerns:

- `config`: Spring configurations (Security, CORS, OpenAPI).
- `controller`: REST API controllers.
- `dto`: Data Transfer Objects for API communication.
- `exception`: Custom exceptions and a global handler.
- `model`: JPA entities and enums.
- `repository`: Spring Data JPA repositories.
- `security`: Core security components (JWT service, filters, UserDetailsService).

## 🚀 Getting Started

### Prerequisites

- Java 17 or later
- Maven 3.6 or later

### Running the Application

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd spring-security-learning
   ```

2. **Run the application using Maven:**
   ```bash
   ./mvnw spring-boot:run
   ```

The application will start on `http://localhost:8080`.

### Database

The project uses an in-memory **H2 database**. The H2 console is enabled and can be accessed at:

- **H2 Console:** `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:testdb`
- **Username:** `sa`
- **Password:** (leave blank)

### API Documentation

The API is documented using **OpenAPI (Swagger)**. Once the application is running, you can access the Swagger UI at:

- **Swagger UI:** `http://localhost:8080/swagger-ui.html`

The documentation includes all available endpoints, their required parameters, and security information. You can even test the endpoints directly from the Swagger UI.

## 🧪 Testing the API

When the application starts, a `DataLoader` creates the following sample users:

| Username  | Password  | Roles         |
|-----------|-----------|---------------|
| `user`    | `password`| `USER`        |
| `admin`   | `password`| `ADMIN`, `USER` |
| `manager` | `password`| `MANAGER`     |

You can use these credentials to log in and receive a JWT.

### Example: Logging In

You can use `curl` or any API client to log in.

```bash
curl -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{
  "username": "admin",
  "password": "password"
}'
```

The response will be a JSON object containing the JWT:

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### Example: Accessing a Secured Endpoint

To access a secured endpoint, include the JWT in the `Authorization` header.

```bash
curl -X GET http://localhost:8080/api/test/admin \
-H "Authorization: Bearer <your-jwt-token>"
```

This project is designed to be a practical, hands-on guide. Feel free to explore the code, experiment with the endpoints, and adapt it to your own learning goals.
