# Day 5 Build Log - Doctor Management Module

---

## Time Spent

**Total:** **6 Hours**

---

# Objective

Today's goal was to implement the **Doctor Management Module** and establish relationships between different entities in the Hospital Management System.

Unlike the previous modules, the Doctor module introduced **JPA entity relationships** by connecting doctors with departments. This helped in understanding how real-world relational databases are modeled using Spring Data JPA.

---

# What I Learned

* JPA Relationships (`@ManyToOne` and `@OneToMany`)
* Foreign Key Mapping
* Bidirectional Relationships
* DTO-based communication
* Manual Object Mapping
* Pagination using Spring Data JPA
* Dynamic Sorting
* Search APIs
* Method-Level Security using `@PreAuthorize`
* Business Validation
* Exception Handling
* Feature-based Architecture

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
│   ├── controller
│   │      DoctorController
│   │
│   ├── dto
│   │      DoctorRequest
│   │      DoctorResponse
│   │
│   ├── entity
│   │      Doctor
│   │
│   ├── mapper
│   │      DoctorMapper
│   │
│   ├── repository
│   │      DoctorRepository
│   │
│   └── service
│   │      DoctorService
│   │
│   └── serviceImpl
│          DoctorServiceImpl
│          

```

---

# Implemented Components

## 1. Doctor Entity

Created the Doctor entity with the following fields:

* id
* firstName
* lastName
* email
* phone
* specialization
* qualification
* experience
* consultationFee
* available
* department
* createdAt
* updatedAt

Implemented automatic timestamp handling using:

* `@PrePersist`
* `@PreUpdate`

---

## 2. Entity Relationship

Established a relationship between **Doctor** and **Department**.

Doctor Side:

```java
@ManyToOne
@JoinColumn(name = "department_id")
private Department department;
```

Department Side:

```java
@OneToMany(mappedBy = "department")
private List<Doctor> doctors;
```

This created a proper foreign key relationship in the database.

---

## 3. Doctor Repository

Created:

```java
DoctorRepository extends JpaRepository<Doctor, Long>
```

Implemented custom repository methods:

```java
existsByEmail()

existsByPhone()

existsByEmailAndIdNot()

existsByPhoneAndIdNot()

findByFirstNameContainingIgnoreCase()

findBySpecializationContainingIgnoreCase()

findByDepartment_DepartmentNameContainingIgnoreCase()
```

These methods support validation and searching without writing custom SQL queries.

---

## 4. Request DTO

Created:

```
DoctorRequest
```

Applied Bean Validation annotations such as:

* `@NotBlank`
* `@Email`
* `@Pattern`
* `@Positive`
* `@Min`
* `@NotNull`

The request object accepts a `departmentId` instead of an entire Department object.

---

## 5. Response DTO

Created:

```
DoctorResponse
```

Returned only the required doctor information, including:

* Department ID
* Department Name

This prevents exposing internal entity structures to API clients.

---

## 6. Manual Mapper

Implemented a dedicated mapper class.

Methods implemented:

```java
toEntity()

toResponse()

updateEntity()

toResponseList()
```

Responsibilities:

* Convert Request DTO → Entity
* Convert Entity → Response DTO
* Update existing entities during edit operations
* Keep mapping logic separate from business logic

---

## 7. Service Layer

Created:

```
DoctorService
```

Methods implemented:

* createDoctor()
* getDoctors()
* getDoctorById()
* updateDoctor()
* deleteDoctor()

---

## 8. Service Implementation

Implemented complete business logic.

Responsibilities:

* Validate duplicate email
* Validate duplicate phone
* Validate department existence
* Assign department to doctor
* CRUD operations
* Pagination
* Sorting
* Search functionality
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
POST    /api/doctors

GET     /api/doctors

GET     /api/doctors/{id}

PUT     /api/doctors/{id}

DELETE  /api/doctors/{id}
```

---

## 10. Search APIs

Implemented searching by:

* Doctor Name
* Specialization
* Department Name

Examples:

```
GET /api/doctors?name=Rahul

GET /api/doctors?specialization=Cardiologist

GET /api/doctors?department=Cardiology
```

---

## 11. Pagination

Implemented pagination using Spring Data JPA.

Example:

```
GET /api/doctors?page=0&size=10
```

---

## 12. Sorting

Implemented dynamic sorting.

Example:

```
GET /api/doctors?sortBy=experience&direction=desc
```

Supports both ascending and descending order.

---

## 13. Role-Based Authorization

Applied method-level authorization using:

```java
@PreAuthorize(...)
```

Permissions:

| Endpoint         | Allowed Roles               |
| ---------------- | --------------------------- |
| Create Doctor    | ADMIN                       |
| Get Doctors      | ADMIN, DOCTOR, RECEPTIONIST |
| Get Doctor By Id | ADMIN, DOCTOR, RECEPTIONIST |
| Update Doctor    | ADMIN                       |
| Delete Doctor    | ADMIN                       |

---

## 14. Exception Handling

Created:

```
DoctorAlreadyExistsException
```

Integrated with the existing `GlobalExceptionHandler`.

Handled scenarios:

* Duplicate email
* Duplicate phone
* Doctor not found
* Department not found

Returned appropriate HTTP status codes:

* 409 Conflict
* 404 Not Found

---

# Request Flow

```
Client

↓

DoctorController

↓

DoctorService

↓

DoctorMapper

↓

DoctorRepository

↓

DepartmentRepository

↓

MySQL
```

---

# Response Flow

```
MySQL

↓

Doctor Entity

↓

DoctorMapper

↓

DoctorResponse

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

DoctorRequest

↓

Service

↓

Validation

↓

Department Lookup

↓

Mapper

↓

Doctor Entity

↓

Repository

↓

Database

↓

Doctor Entity

↓

Mapper

↓

DoctorResponse

↓

Client
```

---

# Important Concepts Learned

## JPA Relationships

Implemented a **Many-to-One** relationship between Doctor and Department.

Each Doctor belongs to one Department, while one Department can have multiple Doctors.

---

## Foreign Keys

Learned how Spring Data JPA automatically creates foreign key relationships using `@JoinColumn`.

---

## DTO

Used separate Request and Response DTOs to avoid exposing entity objects directly.

---

## Mapper

Implemented manual mapping without using external libraries such as ModelMapper or MapStruct.

---

## Repository

Used Spring Data JPA derived query methods to perform searching, pagination, and validation.

---

## Service

Business logic remained inside the service layer, including:

* Duplicate validation
* Department lookup
* CRUD operations
* Exception handling

---

## Controller

Controllers handled only HTTP requests and delegated all business logic to the service layer.

---

# APIs Completed

* Create Doctor
* Get All Doctors
* Get Doctor By Id
* Update Doctor
* Delete Doctor
* Search by Name
* Search by Specialization
* Search by Department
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
    ✅ Role-based Authentication

Patient Module
    ✅ Complete

Department Module
    ✅ Complete

Doctor Module
    ✅ Entity
    ✅ JPA Relationship
    ✅ Repository
    ✅ DTOs
    ✅ Manual Mapper
    ✅ CRUD APIs
    ✅ Validation
    ✅ Pagination
    ✅ Sorting
    ✅ Search
    ✅ Exception Handling
    ✅ Role-Based Authorization
```

---

# Challenges Faced

* Understanding bidirectional relationships using `@ManyToOne` and `@OneToMany`.
* Mapping `departmentId` from the request DTO to the corresponding Department entity.
* Preventing duplicate email and phone numbers during updates.
* Implementing search APIs using Spring Data JPA derived query methods.
* Designing the Doctor module while maintaining clean layered architecture.

---

# Key Takeaways

* Entity relationships are essential for building real-world applications with Spring Boot.
* DTOs should transfer only the necessary data between the client and server.
* Business validation belongs in the service layer rather than the controller.
* Manual mapper classes provide better control over object conversion without additional dependencies.
* Spring Data JPA derived query methods simplify searching and filtering while keeping repository code clean.

---

# Next Goal (Day 6)

Implement the **Appointment Management Module**.

Planned tasks:

* Appointment Entity
* Appointment Status Enum
* Relationship with Patient (`@ManyToOne`)
* Relationship with Doctor (`@ManyToOne`)
* Appointment DTOs
* Appointment Mapper
* Appointment Repository
* Appointment CRUD APIs
* Search by Doctor, Patient and Status
* Pagination
* Sorting
* Validation
* Exception Handling
* Role-Based Authorization

This module will connect Patients and Doctors, forming the core workflow of the Hospital Management System.
