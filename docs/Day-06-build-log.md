# Day 6 Build Log - Appointment Management Module

---

## Time Spent

**Total:** **6 Hours**

---

# Objective

Today's goal was to implement the **Appointment Management Module**, which acts as the bridge between patients and doctors in the Hospital Management System.

This module introduced scheduling functionality by connecting appointments with both **Patient** and **Doctor** entities. Along with CRUD operations, business rules were implemented to prevent appointment conflicts, validate scheduling requests, and manage appointment status throughout its lifecycle.

---

# What I Learned

* JPA Multiple Entity Relationships
* Appointment Scheduling Logic
* Business Rule Validation
* Preventing Duplicate Bookings
* Enum Mapping using `@Enumerated`
* Bean Validation
* DTO-based Communication
* Manual Object Mapping
* Pagination using Spring Data JPA
* Dynamic Sorting
* Search APIs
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
│   ├── controller
│   │      AppointmentController
│   │
│   ├── dto
│   │      AppointmentRequest
│   │      AppointmentResponse
│   │
│   ├── entity
│   │      Appointment
│   │      AppointmentStatus
│   │
│   ├── mapper
│   │      AppointmentMapper
│   │
│   ├── repository
│   │      AppointmentRepository
│   │
│   └── service
│   │      AppointmentService
│   │
│   └── serviceImpl
│          AppointmentServiceImpl
│          
│ 
```

---

# Implemented Components

## 1. Appointment Entity

Created the Appointment entity with the following fields:

* id
* appointmentDate
* appointmentTime
* appointmentStatus
* reason
* notes
* patient
* doctor
* createdAt
* updatedAt

Implemented automatic timestamp handling using:

* `@PrePersist`
* `@PreUpdate`

---

## 2. Entity Relationships

Established relationships between Appointment, Patient, and Doctor.

Appointment Side:

```java
@ManyToOne
@JoinColumn(name = "patient_id")
private Patient patient;
```

```java
@ManyToOne
@JoinColumn(name = "doctor_id")
private Doctor doctor;
```

Each appointment belongs to one patient and one doctor, while each doctor and patient can have multiple appointments.

---

## 3. Appointment Status Enum

Created an enum to manage appointment lifecycle.

```java
PENDING

CONFIRMED

COMPLETED

CANCELLED
```

The default status is assigned as:

```java
AppointmentStatus.PENDING
```

during appointment creation.

---

## 4. Appointment Repository

Created:

```java
AppointmentRepository extends JpaRepository<Appointment, Long>
```

Implemented custom repository methods:

```java
findByDoctorId()

findByPatientId()

findByStatus()

existsByDoctorIdAndAppointmentDateAndAppointmentTime()
```

These methods support searching and schedule validation without writing custom SQL.

---

## 5. Request DTO

Created:

```
AppointmentRequest
```

Applied Bean Validation:

* `@NotNull`
* `@FutureOrPresent`
* `@NotBlank`

Fields include:

* Appointment Date
* Appointment Time
* Patient Id
* Doctor Id
* Reason
* Notes

---

## 6. Response DTO

Created:

```
AppointmentResponse
```

Returned:

* Appointment details
* Status
* Patient Id
* Patient Name
* Doctor Id
* Doctor Name

without exposing entity objects directly.

---

## 7. Manual Mapper

Implemented:

```java
toEntity()

toResponse()

updateEntity()
```

Responsibilities:

* Request DTO → Entity
* Entity → Response DTO
* Update existing appointment during edit operations

---

## 8. Service Layer

Created:

```
AppointmentService
```

Methods implemented:

* createAppointment()
* getAppointments()
* getAppointmentById()
* updateAppointment()
* deleteAppointment()

---

## 9. Service Implementation

Implemented complete business logic.

Responsibilities:

* Validate patient existence
* Validate doctor existence
* Assign patient and doctor
* Set default appointment status
* Prevent duplicate doctor bookings
* CRUD operations
* Pagination
* Sorting
* Search functionality
* DTO conversion
* Exception handling

---

## 10. Controller

Created REST APIs using:

* `@RestController`
* `@RequestMapping`
* `@Valid`
* `ResponseEntity`

Implemented endpoints:

```
POST    /api/appointments

GET     /api/appointments

GET     /api/appointments/{id}

PUT     /api/appointments/{id}

DELETE  /api/appointments/{id}
```

---

## 11. Search APIs

Implemented searching by:

* Doctor
* Patient
* Appointment Status

Examples:

```
GET /api/appointments?doctorId=1

GET /api/appointments?patientId=5

GET /api/appointments?status=PENDING
```

---

## 12. Pagination

Implemented pagination.

Example:

```
GET /api/appointments?page=0&size=10
```

---

## 13. Sorting

Implemented dynamic sorting.

Example:

```
GET /api/appointments?sortBy=appointmentDate&direction=asc
```

Supports ascending and descending order.

---

## 14. Role-Based Authorization

Applied method-level authorization.

```java
@PreAuthorize(...)
```

Permissions:

| Endpoint | Allowed Roles |
|------------|------------------------------|
| Create Appointment | ADMIN, RECEPTIONIST |
| Get Appointments | ADMIN, DOCTOR, RECEPTIONIST |
| Get Appointment By Id | ADMIN, DOCTOR, RECEPTIONIST |
| Update Appointment | ADMIN, RECEPTIONIST |
| Delete Appointment | ADMIN |

---

## 15. Business Validation

Implemented important scheduling validations.

* Patient must exist.
* Doctor must exist.
* Appointment date cannot be in the past.
* Doctor cannot have two appointments at the same date and time.
* Existing appointment is ignored during update conflict checking.
* Every newly created appointment starts with **PENDING** status.

---

## 16. Exception Handling

Integrated with the existing `GlobalExceptionHandler`.

Handled scenarios:

* Patient not found
* Doctor not found
* Appointment not found
* Appointment schedule conflict

Returned appropriate HTTP status codes.

---

# Request Flow

```
Client

↓

AppointmentController

↓

AppointmentService

↓

Validation

↓

PatientRepository

↓

DoctorRepository

↓

AppointmentMapper

↓

AppointmentRepository

↓

MySQL
```

---

# Response Flow

```
MySQL

↓

Appointment Entity

↓

AppointmentMapper

↓

AppointmentResponse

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

AppointmentRequest

↓

Validation

↓

Patient Lookup

↓

Doctor Lookup

↓

Schedule Conflict Check

↓

Mapper

↓

Appointment Entity

↓

Repository

↓

Database

↓

Appointment Entity

↓

Mapper

↓

AppointmentResponse

↓

Client
```

---

# Important Concepts Learned

## Multiple Entity Relationships

Implemented **Many-to-One** relationships with both Patient and Doctor, allowing one doctor and one patient to be associated with multiple appointments.

---

## Appointment Lifecycle

Managed appointment progression using an enum:

* PENDING
* CONFIRMED
* COMPLETED
* CANCELLED

---

## Schedule Validation

Implemented business logic to ensure a doctor cannot receive multiple appointments at the same date and time.

---

## DTO

Used Request and Response DTOs to keep entity models independent from API communication.

---

## Repository

Used Spring Data JPA derived query methods for searching, validation, pagination, and sorting.

---

## Service

Business logic included:

* Appointment scheduling
* Conflict detection
* Entity validation
* CRUD operations
* Exception handling

---

## Controller

Controllers handled only HTTP requests and delegated all processing to the service layer.

---

# APIs Completed

* Create Appointment
* Get All Appointments
* Get Appointment By Id
* Update Appointment
* Delete Appointment
* Search by Doctor
* Search by Patient
* Search by Status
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
    ✅ Entity
    ✅ Relationships
    ✅ Status Enum
    ✅ DTOs
    ✅ Manual Mapper
    ✅ CRUD APIs
    ✅ Validation
    ✅ Business Rules
    ✅ Pagination
    ✅ Sorting
    ✅ Search
    ✅ Exception Handling
    ✅ Role-Based Authorization
```

---

# Challenges Faced

* Designing relationships between Appointment, Patient, and Doctor.
* Preventing duplicate doctor bookings for the same date and time.
* Handling default appointment status during creation.
* Fixing DTO naming issues that prevented JSON binding.
* Resolving repository method naming mismatches with entity fields.
* Ignoring the current appointment while checking conflicts during updates.

---

# Key Takeaways

* Appointment scheduling requires both entity relationships and business rule validation.
* Default values such as appointment status should be handled in the service layer.
* Service classes should contain all scheduling and validation logic instead of controllers.
* Spring Data JPA derived query methods simplify complex database operations.
* DTOs and manual mappers help maintain a clean layered architecture.

---

# Next Goal (Day 7)

Implement the **Prescription Management Module**.

Planned tasks:

* Prescription Entity
* Relationship with Appointment
* Relationship with Doctor
* Prescription DTOs
* Manual Mapper
* CRUD APIs
* Prescription Repository
* Validation
* Pagination
* Sorting
* Search APIs
* Role-Based Authorization
* Final project testing and API documentation

This module will complete the core treatment workflow by allowing doctors to create and manage prescriptions linked to patient appointments.