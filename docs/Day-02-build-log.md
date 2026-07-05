# Day 2 – JWT Authentication & Spring Security

## Time Spent

**Total:** **5 Hours**

## Goal
Implement secure user authentication using Spring Security and JWT (JSON Web Token). Enable stateless authentication, generate JWT after successful login, and protect APIs so that only authenticated users can access them.

---

## Completed

### Authentication
- Implemented Login API using email and password.
- Configured `AuthenticationManager` for user authentication.
- Added `DaoAuthenticationProvider` to authenticate users from the database.
- Implemented `CustomUserDetailsService` to load user details from MySQL.

### JWT
- Created `JwtService` for generating JWT tokens.
- Added JWT validation logic.
- Implemented username extraction from JWT.
- Added token expiration support.
- Configured secret key and expiration time through `application.properties`.

### Spring Security
- Created `SecurityConfig` for application security.
- Configured `SecurityFilterChain`.
- Enabled stateless session management.
- Permitted public authentication endpoints (`/api/auth/**`).
- Secured all remaining APIs.
- Added `PasswordEncoder` using BCrypt.

### JWT Filter
- Implemented `JwtAuthenticationFilter`.
- Extracted JWT from the Authorization header.
- Validated incoming JWT before processing requests.
- Loaded authenticated user into the Spring Security Context.

### User Authorization
- Added role-based authentication support using `GrantedAuthority`.
- Loaded user roles during authentication.
- Configured authenticated requests using Spring Security.

### API Testing
- Successfully tested Login API.
- Generated JWT after successful authentication.
- Verified access to protected endpoints using JWT.
- Verified that requests without a valid JWT return **401 Unauthorized**.

---

## Learned

### Spring Security
- Authentication vs Authorization.
- Purpose of `SecurityFilterChain`.
- How Spring Security authenticates users.
- Role of `AuthenticationManager`.
- Role of `AuthenticationProvider`.
- How `DaoAuthenticationProvider` authenticates users from the database.

### JWT
- Structure of a JWT (Header, Payload, Signature).
- How JWT tokens are generated.
- How JWT signatures are verified.
- Why secret keys are required.
- How token expiration works.
- Difference between generating and validating JWTs.

### User Authentication
- How `UserDetails` and `UserDetailsService` work.
- How Spring loads user information from the database.
- How user roles are converted into `GrantedAuthority`.
- Why passwords should always be encrypted using BCrypt.

### Request Flow
- Complete JWT authentication flow:
  - User logs in.
  - Credentials are authenticated.
  - JWT is generated.
  - Client stores the token.
  - Token is sent with every request.
  - JWT filter validates the token.
  - User is authenticated without creating a server session.

### Stateless Authentication
- Difference between Stateful and Stateless authentication.
- Why JWT removes the need for server-side sessions.
- Benefits of stateless authentication for REST APIs.

---

## Challenges

- Login API initially returned **401 Unauthorized**.
- Fixed endpoint access by properly configuring `SecurityConfig`.
- Faced compatibility issues between Spring Boot 4 and older Spring Security tutorials.
- Updated `DaoAuthenticationProvider` configuration to match Spring Security 7.
- Resolved JWT API changes (`parserBuilder`, `verifyWith`, etc.) caused by different JJWT versions.
- Understood how JWT is parsed, validated, and authenticated through custom filters.
- Learned how Spring Security processes authentication requests internally.

---

## Goal Achieved

- ✅ User can login using email and password.
- ✅ Spring Security authenticates users successfully.
- ✅ JWT token is generated after login.
- ✅ JWT is validated for every protected request.
- ✅ Invalid or missing JWT returns **401 Unauthorized**.
- ✅ Application is fully stateless.
- ✅ Protected APIs can only be accessed with a valid JWT.
- ✅ User roles are loaded and recognized during authentication.

---



---

## Next

- Implement Role-Based Authorization (Admin, Doctor, Patient).
- Secure APIs based on user roles.
- Create CRUD APIs for Doctors and Patients.
- Implement global authorization rules and role-specific endpoint access.