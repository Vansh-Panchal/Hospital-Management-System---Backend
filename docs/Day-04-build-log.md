# Day 4 Build Log - Department Management Module

---

## Time Spent

**Total:** **4 Hours**

---

# Objective

Today's goal was to continue building the Hospital Management System by introducing the **Department Management Module**.

Instead of directly implementing the Doctor module, I first created a dedicated Department module to normalize the database and prepare the project for entity relationships like **@ManyToOne** and **@OneToMany**.

This approach follows real-world database design and avoids storing department names as plain text inside the Doctor entity.

---

# What I Learned

* Database normalization
* Feature-based module implementation
* Manual object mapping
* Pagination using Spring Data JPA
* Dynamic sorting
* Search APIs
* Update validation
* Custom exception handling
* Role-based authorization using `@PreAuthorize`
* Reusable service architecture

---

# Package Structure

```text
com.example.hospital

├── auth
├── config
├── exception
├── security
│
├── patient
│
├── department
│
│   ├── controller
│   │      DepartmentController
│   │
│   ├── dto
│   │      DepartmentRequest
│   │      DepartmentResponse
│   │
│   ├── entity
│   │      Department
│   │
│   ├── mapper
│   │      DepartmentMapper
│   │
│   ├── repository
│   │      DepartmentRepository
│   │
│   └── service
│   │       DepartmentService
│   │
│   └── serviceImpl
│          DepartmentServiceImpl
│          
│ 
```

---

# Implemented Components

## 1. Department Entity

Created the Department entity with fields:

* id
* departmentName
* description
* active
* createdAt
* updatedAt

Implemented automatic timestamp handling using:

* @PrePersist
* @PreUpdate

Added an **active** field to support future soft-delete functionality.

---

## 2. Department Repository

Created:

```java
DepartmentRepository extends JpaRepository<Department, Long>
```

Implemented custom methods:

```java
existsByDepartmentName()

existsByDepartmentNameAndIdNot()

findByDepartmentNameContainingIgnoreCase()
```

These methods support duplicate validation and searching.

---

## 3. Request DTO

Created:

```text
DepartmentRequest
```

Applied Bean Validation:

* @NotBlank

The request object validates incoming data before reaching the service layer.

---

## 4. Response DTO

Created:

```text
DepartmentResponse
```

Returns only the required department information to clients.

---

## 5. Manual Mapper

Implemented a dedicated mapper class.

Methods:

```java
toEntity()

toResponse()

updateEntity()

toResponseList()
```

Responsibilities:

* Convert Request DTO → Entity
* Convert Entity → Response DTO
* Update existing entity during edit operations
* Keep mapping logic outside the service layer

---

## 6. Service Layer

Created:

```text
DepartmentService
```

Methods implemented:

* createDepartment()
* getDepartments()
* getDepartmentById()
* updateDepartment()
* deleteDepartment()

---

## 7. Service Implementation

Implemented complete business logic.

Responsibilities:

* Duplicate department validation
* Search implementation
* Pagination
* Sorting
* Update validation
* CRUD operations
* Exception handling
* DTO conversion

---

## 8. Controller

Created REST endpoints.

```text
POST    /api/departments

GET     /api/departments

GET     /api/departments/{id}

PUT     /api/departments/{id}

DELETE  /api/departments/{id}
```

Implemented using:

* @RestController
* @RequestMapping
* @Valid
* ResponseEntity

---

## 9. Search API

Implemented searching by department name.

Example:

```text
GET /api/departments?name=Card
```

Supports partial and case-insensitive matching.

---

## 10. Pagination

Implemented using:

```java
Page

Pageable

PageRequest
```

Example:

```text
GET /api/departments?page=0&size=10
```

---

## 11. Sorting

Implemented dynamic sorting.

Example:

```text
GET /api/departments

?sortBy=departmentName

&direction=asc
```

Supports both ascending and descending order.

---

## 12. Update Validation

Implemented duplicate validation during updates.

Used:

```java
existsByDepartmentNameAndIdNot()
```

This prevents duplicate department names while allowing the current department to retain its existing name.

---

## 13. Exception Handling

Created:

```text
DepartmentAlreadyExistsException
```

Integrated with the existing GlobalExceptionHandler.

Handled scenarios:

* Duplicate department name
* Department not found

Returned proper HTTP status codes:

* 409 Conflict
* 404 Not Found

---

## 14. Role-Based Authorization

Applied method-level authorization using:

```java
@PreAuthorize(...)
```

Permissions:

| Endpoint             | Allowed Roles               |
| -------------------- | --------------------------- |
| Create Department    | ADMIN                       |
| Get Departments      | ADMIN, DOCTOR, RECEPTIONIST |
| Get Department By Id | ADMIN, DOCTOR, RECEPTIONIST |
| Update Department    | ADMIN                       |
| Delete Department    | ADMIN                       |

---

# Request Flow

```text
Client

↓

DepartmentController

↓

DepartmentService

↓

DepartmentMapper

↓

DepartmentRepository

↓

MySQL
```

---

# Response Flow

```text
MySQL

↓

Department Entity

↓

DepartmentMapper

↓

DepartmentResponse

↓

Controller

↓

Client
```

---

# CRUD Flow

```text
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

## Database Normalization

Instead of storing department names directly inside the Doctor table, a dedicated Department entity was created.

This prepares the project for proper JPA relationships and eliminates duplicate department values.

---

## Pagination

Implemented server-side pagination using Spring Data JPA.

This improves application performance when dealing with large datasets.

---

## Sorting

Implemented dynamic sorting using the Sort API.

Sorting fields and direction are provided through query parameters.

---

## Search

Implemented search functionality using Spring Data JPA derived query methods.

Supports partial and case-insensitive searching.

---

## Update Validation

Prevented duplicate department names during update operations by validating against all records except the current one.

---

## Exception Handling

Used custom exceptions to provide meaningful error messages instead of database constraint violations.

---

# APIs Completed

* Create Department
* Get All Departments
* Get Department By Id
* Update Department
* Delete Department
* Search Department
* Pagination
* Sorting

---

# Current Project Status

```text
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
    ✅ Pagination
    ✅ Sorting
    ✅ Search

Department Module
    ✅ Entity
    ✅ Repository
    ✅ DTOs
    ✅ Manual Mapper
    ✅ CRUD APIs
    ✅ Search
    ✅ Pagination
    ✅ Sorting
    ✅ Validation
    ✅ Exception Handling
    ✅ Role-Based Authorization
```

---

# Challenges Faced

* Deciding whether to implement the Doctor module first or normalize the database.
* Designing reusable pagination and sorting logic.
* Implementing update validation without relying on database exceptions.
* Keeping mapping logic separate from business logic.
* Designing the Department module to support future JPA relationships.

---

# Key Takeaways

* A dedicated Department module creates a cleaner and more scalable database design.
* Pagination and sorting should be implemented early because they are reused across multiple modules.
* Duplicate validation belongs in the service layer, not the controller.
* Manual mapper classes keep the project dependency-free while maintaining clean architecture.
* Preparing the database before implementing relationships reduces future refactoring.

---

# Next Goal (Day 5)

Implement the **Doctor Management Module** with proper JPA relationships.

Planned tasks:

* Doctor Entity
* @ManyToOne relationship with Department
* @OneToMany relationship from Department
* Doctor DTOs
* Doctor Mapper
* Doctor Repository
* Doctor CRUD APIs
* Search
* Pagination
* Sorting
* Availability Status
* Validation
* Exception Handling

This will be the first module that introduces entity relationships in the Hospital Management System.
