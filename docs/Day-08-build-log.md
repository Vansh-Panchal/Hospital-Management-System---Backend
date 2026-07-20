# Day 8 Build Log - Receptionist Management & Centralized Authentication Design

---

## Time Spent

**Total:** **6 Hours**

---

# Objective

Today's goal was to implement the **Receptionist Management Module** while redesigning the application's authentication architecture for better scalability.

Instead of storing login credentials separately in every module, we decided to use a **centralized User table** for authentication. Every user who can log into the system (Admin, Doctor, Receptionist) will have a record in the **User** table, while role-specific information will remain in their respective tables.

This approach separates **authentication data** from **business data**, making the system easier to maintain and extend.

---

# What I Learned

* Centralized Authentication Architecture
* One-to-One Entity Relationship
* Authentication vs Business Data Separation
* User Account Creation Workflow
* Default Password Generation
* Password Encryption using BCrypt
* DTO-based Communication
* Manual Object Mapping
* Pagination using Spring Data JPA
* Dynamic Sorting
* Method-Level Security using `@PreAuthorize`
* Layered Architecture Design


---

# Implemented Components

## 1. Receptionist Entity

Created the Receptionist entity containing only receptionist-specific information.

Fields include:

* id
* phone
* address
* joiningDate
* createdAt
* updatedAt

Implemented automatic timestamp handling using:

* `@PrePersist`
* `@PreUpdate`

---

## 2. One-to-One Relationship with User

Established a One-to-One relationship between **Receptionist** and **User**.

```java
@OneToOne
@JoinColumn(name = "user_id")
private User user;
```

This allows authentication information to remain inside the User table while Receptionist stores only business-related information.

---

## 3. Receptionist Repository

Created:

```java
ReceptionistRepository extends JpaRepository<Receptionist, Long>
```

Supports:

* CRUD Operations
* Pagination
* Sorting

---

## 4. Request DTO

Created:

```
ReceptionistRequest
```

Fields include:

* Name
* Email
* Phone
* Address
* Joining Date

These values are used to create both the User account and the Receptionist record.

---

## 5. Response DTO

Created:

```
ReceptionistResponse
```

Returned:

* Receptionist Id
* User Id
* Name
* Email
* Phone
* Address
* Joining Date

without exposing passwords.

---

## 6. Manual Mapper

Implemented:

```java
toResponse()

toResponseList()
```

Responsibilities:

* Receptionist Entity → Response DTO
* Combine User and Receptionist information into a single API response

---

## 7. Service Layer

Created:

```
ReceptionistService
```

Methods implemented:

* createReceptionist()
* getAllReceptionists()
* getReceptionistById()
* updateReceptionist()
* deleteReceptionist()

---

## 8. Service Implementation

Implemented complete business logic.

Responsibilities:

* Validate duplicate email
* Create User account
* Generate default password
* Encrypt password using BCrypt
* Assign RECEPTIONIST role
* Save User
* Create Receptionist
* Link User with Receptionist
* CRUD Operations
* Pagination
* Sorting
* Exception Handling

---

## 9. Controller

Created REST APIs using:

* `@RestController`
* `@RequestMapping`
* `@Valid`
* `ResponseEntity`

Implemented endpoints:

```
POST    /api/receptionists

GET     /api/receptionists

GET     /api/receptionists/{id}

PUT     /api/receptionists/{id}

DELETE  /api/receptionists/{id}
```

---

## 10. Default Password Generation

Implemented automatic password generation.

Example:

```
Rahul@123
```

The generated password is encrypted before storing it in the database.

This password will later be emailed to the employee, who can change it after the first login.

---

## 11. Pagination

Implemented pagination.

Example:

```
GET /api/receptionists?page=0&size=10
```

---

## 12. Sorting

Implemented dynamic sorting.

Example:

```
GET /api/receptionists?sortBy=joiningDate&direction=desc
```

Supports ascending and descending order.

---

## 13. Role-Based Authorization

Applied method-level authorization.

```java
@PreAuthorize(...)
```

Permissions:

| Endpoint | Allowed Roles |
|-----------|---------------|
| Create Receptionist | ADMIN |
| Get Receptionists | ADMIN |
| Get Receptionist By Id | ADMIN |
| Update Receptionist | ADMIN |
| Delete Receptionist | ADMIN |

---

# Authentication Flow

```
Admin

↓

Create Receptionist

↓

Generate Default Password

↓

Encrypt Password

↓

Create User

↓

Assign RECEPTIONIST Role

↓

Save User

↓

Create Receptionist

↓

Link User

↓

Save Receptionist
```

---

# Request Flow

```
Client

↓

ReceptionistController

↓

ReceptionistService

↓

Create User

↓

Save User

↓

Create Receptionist

↓

ReceptionistRepository

↓

MySQL
```

---

# Response Flow

```
MySQL

↓

Receptionist Entity

↓

User Entity

↓

ReceptionistMapper

↓

ReceptionistResponse

↓

Controller

↓

Client
```

---

# Important Concepts Learned

## Centralized Authentication

Instead of storing login credentials in every table, all authenticated users are stored in the **User** table.

This provides:

* Single authentication source
* Simpler login process
* Better maintainability
* Easier future expansion

---

## Separation of Responsibilities

Authentication-related data:

* Name
* Email
* Password
* Role

remain inside the **User** table.

Business-specific information remains inside dedicated modules such as Doctor and Receptionist.

---

## One-to-One Relationship

Each Receptionist is linked to exactly one User account.

This prevents duplicate authentication data while maintaining a clear relationship between authentication and business entities.

---

## Password Security

Passwords are encrypted using BCrypt before being stored.

Plain-text passwords are never saved in the database.

---

## Service Layer

The service layer became responsible for:

* User creation
* Password generation
* Role assignment
* Receptionist creation
* Validation
* CRUD operations
* DTO conversion

---

# APIs Completed

* Create Receptionist
* Get All Receptionists
* Get Receptionist By Id
* Update Receptionist
* Delete Receptionist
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
    ✅ Role-Based Authentication

Patient Module
    ✅ Complete

Department Module
    ✅ Complete

Doctor Module
    ✅ Complete (Refactoring Planned)

Appointment Module
    ✅ Complete

Prescription Module
    ✅ Complete

Receptionist Module
    ✅ Entity
    ✅ One-to-One User Mapping
    ✅ DTOs
    ✅ Manual Mapper
    ✅ Repository
    ✅ CRUD APIs
    ✅ Pagination
    ✅ Sorting
    ✅ Exception Handling
    ✅ Role-Based Authorization
```

---

# Challenges Faced

* Designing a centralized authentication architecture.
* Separating authentication data from business-specific data.
* Maintaining a One-to-One relationship between User and Receptionist.
* Updating both User and Receptionist together during edit operations.
* Planning a reusable architecture that can later be applied to the Doctor module.

---

# Key Takeaways

* A centralized User table simplifies authentication because every login is validated from a single source.
* Separating authentication data from business data eliminates duplication and improves maintainability.
* One-to-One relationships are ideal when an entity requires its own profile while sharing authentication credentials.
* Password generation and encryption should always be handled in the service layer.
* This architecture is scalable and can be reused for Doctor, Nurse, Pharmacist, and other employee modules with minimal changes.

---
