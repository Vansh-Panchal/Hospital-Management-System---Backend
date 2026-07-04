# Day 1 – Project Setup & User Registration

## Goal
Set up the Spring Boot project and implement user registration.

## Completed
- Created Spring Boot project
- Configured MySQL
- Created User entity
- Created Role enum
- Created UserRepository
- Added PasswordEncoder
- Implemented registration API
- Configured basic Spring Security

## Learned
- Difference between Entity and DTO
- Constructor Injection
- BCrypt Password Encoding
- Why we use Service Layer
- Why Repository should not be called directly from Controller

## Challenges
- Registration API returned 401 Unauthorized.
- Solved by creating SecurityConfig and permitting /api/auth/**.

## Next
Implement Login API and JWT authentication.