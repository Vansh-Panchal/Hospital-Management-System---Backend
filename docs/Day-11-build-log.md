# Day 11 Build Log - Authentication & Doctor Service Unit Testing

## Time Spent

**Total:** 7 Hours

## Objective

Today's goal was to apply the JUnit 5 and Mockito concepts learned on Day 10 by implementing actual unit tests for the application's service layer.

Two major service implementations were selected:

- `AuthenticationServiceImpl`
- `DoctorServiceImpl`

The tests were designed to verify both successful business operations and failure scenarios without connecting to the actual database.

## What I Learned

- Service Layer Unit Testing
- JUnit 5 Test Structure
- Mockito Mocking
- Dependency Injection in Tests
- Repository Mocking
- PasswordEncoder Mocking
- AuthenticationManager Mocking
- JWT Service Mocking
- Email Service Mocking
- Testing Pagination
- Testing CRUD Operations
- Testing Exception Scenarios
- Mockito `verify()`
- Mockito `when()`
- Mockito `thenReturn()`
- Mockito `thenThrow()`
- `assertThrows()`
- `assertEquals()`
- `assertNotNull()`

## Implemented Test Files

Created two unit test classes:

- `AuthenticationServiceImplTest`
- `DoctorServiceImplTest`

## 1. AuthenticationServiceImplTest

Created unit tests for:

`AuthenticationServiceImpl`

The service contains authentication and password-management functionality.

### Dependencies Mocked

The following dependencies were mocked using Mockito:

```java
@Mock
private AuthenticationManager authenticationManager;

@Mock
private UserDetailsService userDetailsService;

@Mock
private JwtService jwtService;

@Mock
private UserRepository userRepository;

@Mock
private PasswordEncoder passwordEncoder;

@Mock
private MailService mailService;
```

The service itself was created using:

```java
@InjectMocks
private AuthenticationServiceImpl authenticationService;
```

### Authentication Tests

#### Login Success

Tested successful login.

**Flow:**

```
Login Request
      ↓
AuthenticationManager
      ↓
UserDetailsService
      ↓
JWT Generation
      ↓
LoginResponse
```

Verified that:

- Authentication succeeds
- User details are loaded
- JWT token is generated
- Response contains the token

#### Login Failure

Tested invalid credentials.

Verified that the authentication manager throws the expected authentication exception.

### Change Password Tests

Tested successful password change.

**Flow:**

```
Old Password
      ↓
Verify Old Password
      ↓
Validate New Password
      ↓
Encode New Password
      ↓
Save User
```

Verified:

- User is found
- Old password is validated
- New password is encoded
- User is saved

#### Incorrect Old Password

Tested the scenario where the user enters an incorrect current password.

**Expected:** `InvalidPasswordException`

#### Password Mismatch

Tested when:

```
newPassword != confirmPassword
```

**Expected:** `PasswordMismatchException`

#### Reusing Old Password

Tested that the user cannot use the same password again.

**Expected:** `InvalidPasswordException`

### Forgot Password Tests

Tested successful forgot-password flow.

**Flow:**

```
Email
 ↓
Find User
 ↓
Generate UUID Token
 ↓
Set Expiry
 ↓
Save User
 ↓
Send Email
```

Verified that:

- User is found
- Reset token is generated
- Expiry time is set
- User is saved
- Email service is called

#### Forgot Password - User Not Found

Tested invalid email scenario.

**Expected:** `UserNotFoundException`

Also verified that the email service is not called.

### Reset Password Tests

Tested successful password reset.

**Flow:**

```
Reset Token
      ↓
Find User
      ↓
Validate Expiry
      ↓
Encode Password
      ↓
Clear Token
      ↓
Save User
```

Verified:

- Token is validated
- Password is encrypted
- Reset token is removed
- Expiry is removed
- User is saved

#### Invalid Reset Token

Tested an invalid token.

**Expected:** `InvalidCredentialException`

#### Expired Reset Token

Tested an expired reset token.

**Expected:** `InvalidCredentialException`

### Authentication Service Test Coverage

The Authentication Service tests covered:

**Login**
- ✅ Success
- ✅ Authentication Failure

**Change Password**
- ✅ Success
- ✅ User Not Found
- ✅ Wrong Old Password
- ✅ Password Mismatch
- ✅ Same Password

**Forgot Password**
- ✅ Success
- ✅ User Not Found

**Reset Password**
- ✅ Success
- ✅ Invalid Token
- ✅ Expired Token

## 2. DoctorServiceImplTest

Created unit tests for:

`DoctorServiceImpl`

The service contains doctor creation, retrieval, update, deletion, pagination, sorting, and filtering logic.

### Dependencies Mocked

```java
@Mock
private DoctorRepository doctorRepository;

@Mock
private DepartmentRepository departmentRepository;

@Mock
private UserRepository userRepository;

@Mock
private PasswordEncoder passwordEncoder;
```

The service under test:

```java
@InjectMocks
private DoctorServiceImpl doctorService;
```

### Create Doctor Tests

Tested successful doctor creation.

**Flow:**

```
Doctor Request
      ↓
Check Email
      ↓
Find Department
      ↓
Create User
      ↓
Generate Password
      ↓
Encode Password
      ↓
Assign DOCTOR Role
      ↓
Save User
      ↓
Create Doctor
      ↓
Save Doctor
      ↓
Doctor Response
```

Verified:

- Email availability is checked
- Department is retrieved
- Password is generated
- Password is encrypted
- Doctor role is assigned
- User is saved
- Doctor is saved

#### Create Doctor - Duplicate Email

Tested when the email already exists.

**Expected:** `EmailAlreadyExistsException`

Verified that doctor creation does not continue.

#### Create Doctor - Department Not Found

Tested when the requested department does not exist.

**Expected:** `ResourceNotFoundException`

### Get Doctor By ID

Tested successful retrieval.

Verified:

```
DoctorRepository
       ↓
Doctor
       ↓
DoctorResponse
```

#### Doctor Not Found

Tested invalid doctor ID.

**Expected:** `ResourceNotFoundException`

### Get All Doctors

Tested:

- Pagination
- Sorting
- Doctor listing

**Example:**

```
page = 0
size = 10
sortBy = id
direction = asc
```

Verified that the repository receives the expected `Pageable`.

### Doctor Search Tests

Tested doctor filtering by:

- Name
- Specialization
- Department

Verified that the correct repository method is called.

### Update Doctor Tests

Tested successful doctor update.

Verified:

- Doctor exists
- Department exists
- User information is updated
- Doctor information is updated
- Updated doctor is saved

#### Update Doctor - Duplicate Email

Tested changing the doctor's email to an email already used by another user.

**Expected:** `EmailAlreadyExistsException`

#### Update Doctor - Doctor Not Found

Tested invalid doctor ID.

**Expected:** `ResourceNotFoundException`

#### Update Doctor - Department Not Found

Tested invalid department ID.

**Expected:** `ResourceNotFoundException`

### Delete Doctor Tests

Tested successful deletion.

**Flow:**

```
Find Doctor
    ↓
Get User
    ↓
Delete Doctor
    ↓
Delete User
```

Verified that both:

```java
doctorRepository.delete(doctor);
userRepository.delete(user);
```

are called.

#### Delete Doctor - Not Found

Tested deleting a doctor that does not exist.

**Expected:** `ResourceNotFoundException`

### Mockito Verification

Used Mockito verification to ensure dependencies were called correctly.

**Examples:**

```java
verify(userRepository).save(user);
verify(doctorRepository).save(doctor);
verify(doctorRepository).delete(doctor);
verify(userRepository).delete(user);
```

Also verified that certain operations were not executed when validation failed.

**Example:**

```java
verify(doctorRepository, never()).save(any());
```

## Test Execution

Both test classes were executed successfully using the project's test configuration.

- `AuthenticationServiceImplTest` — ✅ All Tests Passed
- `DoctorServiceImplTest` — ✅ All Tests Passed

**Total tests implemented:** 20+

**Result:** All implemented tests passed successfully.

## Testing Architecture

The tests were executed without starting the complete Spring Boot application.

```
JUnit 5
   ↓
Test Class
   ↓
Service Implementation
   ↓
Mockito Mocks
   ↓
Repository / External Dependencies
```

No real:

- Database
- SMTP Server
- JWT infrastructure
- Authentication provider

was required during these unit tests.

## Test Coverage

The implemented tests cover major business scenarios.

**AuthenticationServiceImpl**
- ✅ Login
- ✅ Change Password
- ✅ Forgot Password
- ✅ Reset Password
- ✅ Success Cases
- ✅ Failure Cases
- ✅ Exception Handling

**DoctorServiceImpl**
- ✅ Create Doctor
- ✅ Get Doctor
- ✅ Get All Doctors
- ✅ Search Doctors
- ✅ Update Doctor
- ✅ Delete Doctor
- ✅ Pagination
- ✅ Sorting
- ✅ Exception Handling

## Important Concepts Applied

### Mocking

External dependencies were replaced with Mockito mocks.

```
Real Repository ❌
       ↓
Mockito Mock ✅
```

This allowed the service business logic to be tested independently.

### Arrange-Act-Assert

Each test follows:

```
Arrange
   ↓
Act
   ↓
Assert
```

This keeps test cases structured and readable.

### Exception Testing

Used:

```java
assertThrows()
```

to verify that invalid operations produce the correct custom exceptions.

### Interaction Testing

Used:

```java
verify()
```

to confirm that repository and external service methods were called as expected.

## Key Takeaways

- Service-layer logic can be fully unit tested without a running Spring Boot context, database, SMTP server, or JWT infrastructure.
- Mocking every external dependency (`AuthenticationManager`, `UserDetailsService`, `JwtService`, `MailService`, repositories, `PasswordEncoder`) keeps tests fast and isolated.
- Each flow (login, change password, forgot password, reset password, doctor CRUD) was tested for both success and failure paths.
- `assertThrows()` is essential for confirming that invalid input or state produces the correct custom exception.
- `verify()` confirms not just that expected calls happened, but also that calls are skipped when validation fails (e.g. `verify(doctorRepository, never()).save(any())`).
- Pagination and sorting logic can be verified by asserting the `Pageable` passed to the repository.
- The Arrange-Act-Assert structure kept all 20+ tests consistent and easy to read.
- Writing tests for both `AuthenticationServiceImpl` and `DoctorServiceImpl` reinforced Day 10's concepts through real, practical application.