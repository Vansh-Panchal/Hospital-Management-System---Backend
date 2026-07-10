# Day 7 Build Log - Prescription Management Module

---

## Time Spent

**Total:** **6 Hours**

---

# Objective

Today's goal was to implement the **Prescription Management Module**, which completes the treatment workflow of the Hospital Management System.

This module allows doctors to create prescriptions after a patient's appointment. A **One-to-One relationship** was established between **Appointment** and **Prescription**, ensuring that each appointment can have only one prescription. Along with CRUD operations, business rules were implemented to validate appointments, prevent duplicate prescriptions, and secure APIs using role-based authorization.

---

# What I Learned

* One-to-One Entity Relationship in JPA
* Foreign Key Constraints
* Business Rule Validation
* Preventing Duplicate Prescriptions
* DTO-based Communication
* Manual Object Mapping
* Pagination using Spring Data JPA
* Dynamic Sorting
* Bean Validation
* Method-Level Security using `@PreAuthorize`
* Exception Handling

---

# Package Structure

```text
com.example.hospital

├── auth
├── config
├── security
├── exception
│
├── patient
│
├── department
│
├── doctor
│
├── appointment
│
├── prescription
│
│   ├── controller
│   │      PrescriptionController
│   │
│   ├── dto
│   │      PrescriptionRequest
│   │      PrescriptionResponse
│   │
│   ├── entity
│   │      Prescription
│   │
│   ├── mapper
│   │      PrescriptionMapper
│   │
│   ├── repository
│   │      PrescriptionRepository
│   │
│   └── service
│   │      PrescriptionService
│   │
│   └── impl
│          PrescriptionServiceImpl
```

---

# Implemented Components

## 1. Prescription Entity

Created the Prescription entity with the following fields:

* id
* diagnosis
* medicines
* dosage
* instructions
* appointment
* createdAt
* updatedAt

Implemented automatic timestamp handling using:

* `@PrePersist`
* `@PreUpdate`

---

## 2. One-to-One Relationship

Established a **One-to-One** relationship between Appointment and Prescription.

Prescription Side:

```java
@OneToOne
@JoinColumn(name = "appointment_id", unique = true)
private Appointment appointment;
```

Appointment Side:

```java
@OneToOne(mappedBy = "appointment")
private Prescription prescription;
```

This ensures that every appointment can have only one prescription.

---

## 3. Prescription Repository

Created:

```java
PrescriptionRepository extends JpaRepository<Prescription, Long>
```

Implemented custom repository methods:

```java
existsByAppointmentId()

findByAppointmentId()
```

These methods are used to validate duplicate prescriptions and retrieve prescriptions using appointment information.

---

## 4. Request DTO

Created:

```
PrescriptionRequest
```

Applied Bean Validation:

* `@NotBlank`
* `@NotNull`

Fields include:

* Diagnosis
* Medicines
* Dosage
* Instructions
* Appointment Id

---

## 5. Response DTO

Created:

```
PrescriptionResponse
```

Returned:

* Prescription Details
* Appointment Id
* Patient Id
* Patient Name
* Doctor Id
* Doctor Name

without exposing entity objects directly.

---

## 6. Manual Mapper

Implemented:

```java
toEntity()

toResponse()

updateEntity()

toResponseList()
```

Responsibilities:

* Request DTO → Entity
* Entity → Response DTO
* Update existing prescription
* Convert entity list into response list

---

## 7. Service Layer

Created:

```
PrescriptionService
```

Methods implemented:

* createPrescription()
* getAllPrescriptions()
* getPrescriptionById()
* updatePrescription()
* deletePrescription()

---

## 8. Service Implementation

Implemented complete business logic.

Responsibilities:

* Validate appointment existence
* Prevent duplicate prescriptions
* Assign appointment
* CRUD operations
* Pagination
* Sorting
* DTO conversion
* Exception handling

---

## 9. Controller

Created REST APIs using:

* `@RestController`
* `@RequestMapping`
* `@Valid`
* `ResponseEntity`

Implemented endpoints:

```
POST    /api/prescriptions

GET     /api/prescriptions

GET     /api/prescriptions/{id}

PUT     /api/prescriptions/{id}

DELETE  /api/prescriptions/{id}
```

---

## 10. Pagination

Implemented pagination.

Example:

```
GET /api/prescriptions?page=0&size=10
```

---

## 11. Sorting

Implemented dynamic sorting.

Example:

```
GET /api/prescriptions?sortBy=id&direction=asc
```

Supports ascending and descending order.

---

## 12. Role-Based Authorization

Applied method-level authorization.

```java
@PreAuthorize(...)
```

Permissions:

| Endpoint               | Allowed Roles               |
| ---------------------- | --------------------------- |
| Create Prescription    | ADMIN, DOCTOR               |
| Get Prescriptions      | ADMIN, DOCTOR, RECEPTIONIST |
| Get Prescription By Id | ADMIN, DOCTOR, RECEPTIONIST |
| Update Prescription    | ADMIN, DOCTOR               |
| Delete Prescription    | ADMIN                       |

---

## 13. Business Validation

Implemented important business validations.

* Appointment must exist.
* One appointment can have only one prescription.
* Diagnosis is mandatory.
* Medicines are mandatory.
* Appointment relationship is maintained while updating.

---

## 14. Exception Handling

Integrated with the existing `GlobalExceptionHandler`.

Added:

```
PrescriptionAlreadyExistsException
```

Handled scenarios:

* Appointment not found
* Prescription not found
* Duplicate prescription for the same appointment

Returned appropriate HTTP status codes.

---

# Request Flow

```
Client

↓

PrescriptionController

↓

PrescriptionService

↓

Appointment Validation

↓

Duplicate Prescription Check

↓

PrescriptionMapper

↓

PrescriptionRepository

↓

MySQL
```

---

# Response Flow

```
MySQL

↓

Prescription Entity

↓

PrescriptionMapper

↓

PrescriptionResponse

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

PrescriptionRequest

↓

Appointment Lookup

↓

Duplicate Validation

↓

Mapper

↓

Prescription Entity

↓

Repository

↓

Database

↓

Prescription Entity

↓

Mapper

↓

PrescriptionResponse

↓

Client
```

---

# Important Concepts Learned

## One-to-One Relationship

Implemented a One-to-One relationship between Appointment and Prescription to ensure each appointment can have only one prescription.

---

## Business Validation

Added validations to ensure appointment existence and prevent duplicate prescriptions.

---

## DTO

Separated Request and Response DTOs from entity classes to keep API communication independent from database models.

---

## Repository

Used Spring Data JPA derived query methods for validation, CRUD operations, pagination, and sorting.

---

## Service

Business logic included:

* Appointment validation
* Duplicate prescription detection
* CRUD operations
* Exception handling
* DTO conversion

---

## Controller

Controllers remained lightweight and delegated all business processing to the service layer.

---

# APIs Completed

* Create Prescription
* Get All Prescriptions
* Get Prescription By Id
* Update Prescription
* Delete Prescription
* Pagination
* Sorting

---

# Current Project Status

```
Authentication Module
    ✅ Register
    ✅ Login
    ✅ JWT Authentication
    ✅ Spring Security
    ✅ Role-Based Authentication

Patient Module
    ✅ Complete

Department Module
    ✅ Complete

Doctor Module
    ✅ Complete

Appointment Module
    ✅ Complete

Prescription Module
    ✅ Entity
    ✅ One-to-One Relationship
    ✅ DTOs
    ✅ Manual Mapper
    ✅ Repository
    ✅ CRUD APIs
    ✅ Validation
    ✅ Pagination
    ✅ Sorting
    ✅ Exception Handling
    ✅ Role-Based Authorization
```

---

# Challenges Faced

* Designing a One-to-One relationship between Appointment and Prescription.
* Preventing multiple prescriptions for the same appointment.
* Returning patient and doctor information without exposing entity objects.
* Maintaining entity relationships during update operations.
* Keeping service logic clean while handling validations and mapping.

---

# Key Takeaways

* One-to-One relationships are useful when exactly one record should be associated with another.
* Business rules should always be enforced in the service layer.
* Manual mapper classes keep DTO conversion organized without third-party libraries.
* Spring Data JPA simplifies CRUD operations, pagination, and sorting.
* A layered architecture makes the project easier to maintain and extend.

---

