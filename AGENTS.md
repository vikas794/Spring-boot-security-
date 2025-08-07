## About This Project

This project is a Spring Boot application designed as a learning resource for Spring Security. It covers a wide range of security features, including JWT authentication, OAuth2 integration, role-based access control (RBAC), and more. The goal is to provide a clear, well-documented, and practical example of how to implement these security mechanisms in a real-world application.

### Project Structure

The project is organized into the following key packages:

- `com.example.springsecuritylearning.config`: Contains all configuration classes, including `SecurityConfig`, `CorsConfig`, and `OpenApiConfig`.
- `com.example.springsecuritylearning.controller`: Houses the REST controllers that expose the API endpoints.
- `com.example.springsecuritylearning.dto`: Defines the Data Transfer Objects (DTOs) used for API requests and responses.
- `com.example.springsecuritylearning.exception`: Includes custom exception classes and a global exception handler.
- `com.example.springsecuritylearning.model`: Contains the JPA entities, such as `User`, and the `Role` enum.
- `com.example.springsecuritylearning.repository`: Defines the Spring Data JPA repositories for database access.
- `com.example.springsecuritylearning.security`: Contains all security-related classes, including `JwtService`, `JwtAuthenticationFilter`, and `JpaUserDetailsService`.
- `com.example.springsecuritylearning.service`: Includes business logic services (if any).
- `com.example.springsecuritylearning.util`: Contains utility classes, such as the `DataLoader` for seeding the database.

### How to Run the Application

You can run the application using the Spring Boot Maven plugin:

```bash
./mvnw spring-boot:run
```

The application will start on port `8080`.

### How to Test the Application

The application uses an in-memory H2 database, which is automatically configured. When the application starts, a `DataLoader` will insert a few sample users into the database with different roles (`USER`, `ADMIN`).

You can use the provided Postman collection (once created) or `curl` to test the API endpoints. The API documentation is available at `http://localhost:8080/swagger-ui.html`.

### Key Dependencies

- **Spring Web**: For creating RESTful APIs.
- **Spring Security**: For all security-related features.
- **Spring Data JPA**: For database access.
- **H2 Database**: An in-memory database for development and testing.
- **Lombok**: To reduce boilerplate code.
- **jjwt**: For creating and parsing JSON Web Tokens (JWTs).
- **Springdoc OpenAPI**: For generating API documentation.

When making changes, please adhere to the existing code style and architectural patterns. Ensure that any new features are well-documented and, if possible, covered by tests.
