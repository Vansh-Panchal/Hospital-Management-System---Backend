# Day 3 Build Log - Patient Management Module


## Time Spent

**Total:** **5 Hours**

---

# Objective

Today the goal was to start implementing the first business module of the Hospital Management System.

Instead of focusing on authentication, we began building the **Patient Management Module** following a clean layered architecture.

---

# What I Learned

- Feature-based package structure
- DTO-based communication
- Manual object mapping
- CRUD architecture
- Service layer implementation
- Repository layer
- Role-based authorization using Spring Security
- Clean separation of responsibilities

---

# Package Structure

```
com.example.hospital

├── auth
├── config
├── exception
├── security
│
├── patient
│
│   ├── controller
│   │      PatientController
│   │
│   ├── dto
│   │      PatientRequest
│   │      PatientResponse
│   │
│   ├── entity
│   │      Patient
│   │
│   ├── mapper
│   │      PatientMapper
│   │
│   ├── repository
│   │      PatientRepository
│   │
│   └── service
│   │       PatientService
│   │
│   └── serviceImpl
│          PatientServiceImpl
│          
│ 
```

---

# Implemented Components

## 1. Patient Entity

Created the Patient entity with fields such as:

- id
- firstName
- lastName
- gender
- dateOfBirth
- phone
- email
- bloodGroup
- address
- emergencyContact
- createdAt
- updatedAt

Implemented automatic timestamp handling using:

- @PrePersist
- @PreUpdate

---

## 2. Patient Repository

Created:

```java
PatientRepository extends JpaRepository<Patient, Long>
```

Added custom methods:

```java
existsByEmail()

existsByPhone()
```

These methods prevent duplicate patient records.

---

## 3. Request DTO

Created:

```
PatientRequest
```

Used Bean Validation:

- @NotBlank
- @Email
- @Pattern
- @Past

This ensures invalid data is rejected before reaching the service layer.

---

## 4. Response DTO

Created:

```
PatientResponse
```

This DTO returns only the required information to clients instead of exposing the database entity.

---

## 5. Manual Mapper

Instead of using MapStruct or ModelMapper, I implemented a dedicated mapper class.

Methods implemented:

```java
toEntity()

toResponse()

toResponseList()
```

Advantages:

- Keeps service layer clean
- Centralized mapping logic
- Easy to understand
- No external libraries required

---

## 6. Service Layer

Created:

```
PatientService
```

Methods:

- createPatient()
- getAllPatients()
- getPatientById()
- updatePatient()
- deletePatient()

---

## 7. Service Implementation

Implemented complete CRUD logic.

Responsibilities:

- Validate duplicate email
- Validate duplicate phone
- Convert DTO → Entity
- Save patient
- Fetch patient
- Update patient
- Delete patient
- Throw custom exceptions when needed

---

## 8. Controller

Created REST endpoints.

```
POST    /api/patients

GET     /api/patients

GET     /api/patients/{id}

PUT     /api/patients/{id}

DELETE  /api/patients/{id}
```

Used:

- @RestController
- @RequestMapping
- @Valid
- ResponseEntity

---

## 9. Role-Based Authorization

Applied method-level security using:

```java
@PreAuthorize(...)
```

Permissions:

| Endpoint | Allowed Roles |
|-----------|---------------|
| Create Patient | ADMIN, RECEPTIONIST |
| Get Patients | ADMIN, DOCTOR, RECEPTIONIST |
| Get Patient By Id | ADMIN, DOCTOR, RECEPTIONIST |
| Update Patient | ADMIN, RECEPTIONIST |
| Delete Patient | ADMIN |

---

## 10. Exception Handling

Added:

```
PatientAlreadyExistsException
```

Used existing:

```
ResourceNotFoundException
```

Scenarios handled:

- Duplicate email
- Duplicate phone
- Patient not found

---

# Request Flow

```
Client

↓

PatientController

↓

PatientService

↓

PatientMapper

↓

PatientRepository

↓

MySQL
```

---

# Response Flow

```
MySQL

↓

Patient Entity

↓

PatientMapper

↓

PatientResponse

↓

Controller

↓

Client
```

---

# CRUD Flow

```
Client

↓

Controller

↓

DTO

↓

Service

↓

Mapper

↓

Entity

↓

Repository

↓

Database

↓

Entity

↓

Mapper

↓

Response DTO

↓

Client
```

---

# Important Concepts Learned

## Entity

Represents database tables.

---

## DTO

Used to transfer data between client and server.

Separated into:

- Request DTO
- Response DTO

---

## Mapper

Responsible for converting:

```
Request DTO

↓

Entity

↓

Response DTO
```

Keeping mapping logic separate from business logic.

---

## Repository

Handles all database interactions using Spring Data JPA.

---

## Service

Contains business logic.

Responsibilities include:

- Validation
- Duplicate checks
- CRUD operations
- Exception handling

---

## Controller

Receives HTTP requests and returns HTTP responses.

No business logic is placed inside controllers.

---

# APIs Completed

- Create Patient
- Get All Patients
- Get Patient By Id
- Update Patient
- Delete Patient

---

# Current Project Status

```
Authentication Module
    ✅ Register
    ✅ Login
    ✅ JWT Authentication
    ✅ Spring Security
    ✅ Role-based Authentication

Patient Module
    ✅ Entity
    ✅ Repository
    ✅ DTOs
    ✅ Manual Mapper
    ✅ CRUD APIs
    ✅ Validation
    ✅ Exception Handling
    ✅ Role-based Authorization
```

---

# Challenges Faced

- Understanding why DTOs should be separated from entities.
- Organizing mapping logic without using third-party libraries.
- Designing a scalable feature-based package structure.
- Applying method-level authorization using `@PreAuthorize`.

---

# Key Takeaways

- Manual mapper classes provide clean separation without external dependencies.
- Feature-based packaging keeps related classes together and improves maintainability.
- Controllers should remain thin and delegate business logic to services.
- DTOs protect internal entities and provide a stable API contract.
- Spring Security roles can be enforced directly on controller methods using annotations.

---

# Next Goal (Day 4)

Implement the **Doctor Management Module** by following the same architecture.

Planned tasks:

- Doctor Entity
- Doctor DTOs
- Doctor Mapper
- Doctor Repository
- Doctor CRUD APIs
- Department Assignment
- Validation
- Role-Based Security

