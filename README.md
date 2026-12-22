# Spring Security & JWT Authentication

A beginner-friendly Spring Boot project built to understand and implement **Spring Security with JWT (JSON Web Token) authentication**.

The main objective of this project was to learn how Spring Security works internally, how users are authenticated, how JWT tokens are generated and validated, and how protected REST APIs can be secured without maintaining server-side sessions.

## 🚀 Features

- **User Registration:** Register new users with username and password.
- **Password Encryption:** Securely hash passwords using BCrypt before storing them in the database.
- **User Authentication:** Authenticate users using Spring Security's `AuthenticationManager`.
- **JWT Generation:** Generate JWT access tokens after successful login.
- **JWT Validation:** Validate incoming JWT tokens using Spring Security's OAuth2 Resource Server.
- **Stateless Authentication:** Configure the application using `SessionCreationPolicy.STATELESS`.
- **Role-Based Authorization:** Manage user roles and include authorities in JWT claims.
- **Custom User Details:** Implement custom `UserDetails` and `UserDetailsService` for retrieving user information.
- **PostgreSQL Integration:** Store user credentials and roles in a PostgreSQL database.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot 4.2.0 | Backend framework |
| Spring Security | Authentication and authorization |
| JWT | Token-based authentication |
| PostgreSQL | Database |
| Spring Data JPA | Database operations |
| Maven | Dependency management |
| Lombok | Reduce boilerplate code |

## 📂 Project Structure

```text
src/main/java/com/pathik/springsecuritydemo/
│
├── config/
│   └── SecurityConfig.java
│
├── controller/
│   ├── AuthController.java
│   ├── UserController.java
│   └── RoleController.java
│
├── dto/
│   ├── LoginRequestDto.java
│   ├── LoginResponseDto.java
│   ├── UserRegisterRequestDto.java
│   └── UserRegisterResponseDto.java
│
├── entity/
│   ├── CustomUserDetails.java
│   ├── Role.java
│   └── User.java
│
├── repository/
│   ├── RoleRepo.java
│   └── UserRepo.java
│
├── service/
│   ├── AuthService.java
│   ├── CustomUserDetailsService.java
│   ├── JwtService.java
│   └── RoleService.java
│
└── SpringSecurityDemoApplication.java
```

## 🔐 Authentication Workflow

The project follows a JWT-based authentication flow:

1. **Registration:** A user registers with a username and password.
2. **Password Hashing:** BCrypt encodes the password before saving it to PostgreSQL.
3. **Login:** The user sends login credentials to the authentication endpoint.
4. **Authentication:** `AuthenticationManager` verifies the credentials using the custom user details service.
5. **JWT Generation:** After successful authentication, `JwtService` generates a JWT containing the username, issuer, issue time, expiration time, and user authorities.
6. **Token Verification:** The client sends the JWT in the Authorization header when accessing protected endpoints.
7. **Authorization:** Spring Security validates the token and checks the user's authorities before granting access.

### JWT Configuration

- Signing Algorithm: HS256
- Token Expiration: 15 minutes
- Issuer: `pathik-api`
- Token Type: Bearer Token

## 🔗 API Endpoints

| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | `/api/user/register` | Public | Register a new user |
| POST | `/auth/login` | Public | Authenticate and receive JWT |
| GET | `/api/user/hello` | Authenticated | Access a protected endpoint |
| POST | `/api/role/add` | Authenticated | Add a role |

### 1. User Registration

**POST** `/api/user/register`

Request Body:

```json
{
  "username": "pathik",
  "password": "password123"
}
```

### 2. User Login

**POST** `/auth/login`

Request Body:

```json
{
  "username": "pathik",
  "password": "password123"
}
```

Response:

```json
{
  "accessToken": "your-generated-jwt-token"
}
```

### 3. Access Protected API

**GET** `/api/user/hello`

Request Header:

```http
Authorization: Bearer your-generated-jwt-token
```

A successful request returns a personalized greeting containing the authenticated username.

## ⚙️ Getting Started

### Prerequisites

Make sure you have installed:

- Java 21 or later
- Maven
- PostgreSQL
- IntelliJ IDEA / VS Code
- Postman (for API testing)

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/SpringSecurityDemo.git
```

### 2. Create PostgreSQL Database

Create a database named:

```sql
CREATE DATABASE student_db;
```

### 3. Configure Application Properties

Update `src/main/resources/application.properties` with your database credentials and JWT configuration.

Use environment variables for sensitive values rather than committing passwords or JWT secrets to GitHub.

### 4. Configure Initial Role

The registration service assigns the `ROLE_USER` role to newly registered users.

Make sure this role exists in the `role` table before registering a user.

### 5. Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## 📚 What I Learned

Through this project, I gained practical experience with:

- Understanding the Spring Security authentication architecture.
- Configuring security using `SecurityFilterChain`.
- Understanding `AuthenticationManager` and `DaoAuthenticationProvider`.
- Implementing custom `UserDetailsService`.
- Understanding how BCrypt password encoding works.
- Learning how JWT tokens are created, signed, and verified.
- Understanding JWT claims such as `subject`, `issuer`, `issuedAt`, and `expiresAt`.
- Implementing stateless authentication.
- Understanding the role of Spring Security's OAuth2 Resource Server in JWT validation.
- Passing user authorities through JWT claims for authorization.

## 🎯 Project Purpose

This project was developed as part of my journey in learning **Java Backend Development and Spring Boot**.

It helped me understand how authentication and authorization work in real-world backend applications and provided practical experience with securing REST APIs using Spring Security and JWT.

More improvements and security enhancements can be explored as I continue learning Spring Boot.

---

**Developed by Pathik Chauhan**

