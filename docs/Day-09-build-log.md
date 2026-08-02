# Day 9 Build Log - Password Management & Email Integration

---

## Time Spent

**Total:** **7 Hours**

---

# Objective

Today's goal was to strengthen the authentication system by implementing complete password management features.

The application previously supported only user registration and login. Today, support was added for:

- Change Password
- Forgot Password
- Reset Password
- Email Integration using Spring Mail

The system now allows users to securely recover forgotten passwords through email verification instead of requiring an administrator to manually reset passwords.

---

# What I Learned

* Spring Mail Integration
* SMTP Configuration
* Password Recovery Flow
* Secure Token Generation using UUID
* Password Reset Token Validation
* Password Expiration Handling
* BCrypt Password Encryption
* DTO-based Request Handling
* Email Service Design
* Exception Handling for Password Recovery
* Secure Authentication Practices

---

# Implemented Components

## 1. Spring Mail Integration

Integrated Spring Boot Mail Starter.

Configured SMTP using Gmail.

Configured:

- Mail Host
- Port
- Username
- App Password
- TLS
- Authentication

The application can now send emails directly from the backend.

---

## 2. Email Service

Created a dedicated Email Service responsible for sending emails.

Responsibilities include:

* Sending Password Reset Emails
* Sending Secure Reset Links
* Reusable Email Logic

This keeps email functionality separate from business logic.

---

## 3. Forgot Password API

Implemented the Forgot Password API.

Endpoint:

```
POST /api/auth/forgotpassword
```

Flow:

```
User

↓

Enter Email

↓

Verify Email Exists

↓

Generate Reset Token

↓

Store Token

↓

Generate Expiry Time

↓

Send Email
```

The API never exposes whether a password exists in the database beyond appropriate validation.

---

## 4. Password Reset Token

Implemented secure password reset tokens using UUID.

Example:

```
9d8f3b0c-a4e2-49d7-98b2-1fd0ef4bfe63
```

Each token is:

* Random
* Unique
* Difficult to guess

---

## 5. Token Expiration

Added expiration time for every password reset token.

Example:

```
Current Time + 15 Minutes
```

Expired tokens are rejected automatically.

This prevents reuse of old reset links.

---

## 6. Password Reset Email

Implemented automatic email delivery.

The email contains:

* Password Reset Link
* Secure Token
* Expiration Information

Example Link:

```
http://localhost:3000/reset-password?token=<token>
```

The frontend will later use this token to allow users to create a new password.

---

## 7. Reset Password API

Implemented:

```
POST /api/auth/resetpassword
```

Request Body:

```json
{
    "token":"xxxxxxxx",
    "newPassword":"NewPassword@123"
}
```

Responsibilities:

* Validate Token
* Check Token Expiration
* Encrypt New Password
* Update Password
* Remove Used Token
* Clear Expiration Time

---

## 8. Change Password API

Implemented password change for authenticated users.

Endpoint:

```
POST /api/auth/changepassword
```

Request:

```json
{
    "oldPassword":"OldPassword@123",
    "newPassword":"NewPassword@123"
}
```

Flow:

```
Logged In User

↓

Verify Current Password

↓

Validate Password

↓

Encrypt New Password

↓

Update Database
```

---

## 9. Password Encryption

All passwords continue to be encrypted using BCrypt.

Passwords are never stored in plain text.

Every password update passes through BCrypt before saving.

---

## 10. DTOs

Created dedicated DTOs.

### ForgotPasswordRequest

```
email
```

### ResetPasswordRequest

```
token
newPassword
```

### ChangePasswordRequest

```
oldPassword
newPassword
```

These DTOs ensure clean communication between client and server.

---

## 11. Exception Handling

Added custom exception handling for password recovery.

Handled scenarios:

* User Not Found
* Invalid Token
* Expired Token
* Invalid Current Password
* Password Mismatch

Centralized handling was implemented using the existing GlobalExceptionHandler.

---

## 12. Authentication Flow Update

Authentication module now supports the complete password lifecycle.

```
Register

↓

Login

↓

Forgot Password

↓

Receive Email

↓

Reset Password

↓

Login With New Password
```

---

# Password Recovery Flow

```
User

↓

Forgot Password

↓

Generate UUID Token

↓

Save Token

↓

Save Expiration Time

↓

Send Email

↓

Open Reset Link

↓

Enter New Password

↓

Validate Token

↓

Encrypt Password

↓

Update User

↓

Remove Token

↓

Login Successfully
```

---

# Change Password Flow

```
Authenticated User

↓

Enter Old Password

↓

Verify Password

↓

Enter New Password

↓

Encrypt Password

↓

Save

↓

Password Updated
```

---

# Request Flow

## Forgot Password

```
Client

↓

AuthController

↓

AuthenticationService

↓

User Repository

↓

Generate Token

↓

Save Token

↓

Email Service

↓

SMTP Server

↓

User Email
```

---

## Reset Password

```
Client

↓

AuthController

↓

AuthenticationService

↓

Validate Token

↓

Update Password

↓

User Repository

↓

Database
```

---

# APIs Completed

Authentication APIs

```
POST /api/auth/register

POST /api/auth/login

POST /api/auth/changepassword

POST /api/auth/forgotpassword

POST /api/auth/resetpassword
```

---

# Security Improvements

Implemented:

* BCrypt Password Encryption
* Secure UUID Reset Tokens
* Token Expiration
* One-Time Password Reset Links
* Email Verification Before Reset
* Current Password Verification
* Removal of Used Tokens

These additions significantly improve the security of the authentication system.

---

# Current Project Status

```text
Authentication Module
    ✅ Register
    ✅ Login
    ✅ JWT Authentication
    ✅ Spring Security
    ✅ Role-Based Authorization
    ✅ Change Password
    ✅ Forgot Password
    ✅ Reset Password
    ✅ Spring Mail Integration
    ✅ Password Recovery via Email

Patient Module
    ✅ Complete

Department Module
    ✅ Complete

Doctor Module
    ✅ Complete

Appointment Module
    ✅ Complete

Prescription Module
    ✅ Complete

Receptionist Module
    ✅ Complete
```

---

# Challenges Faced

* Configuring Gmail SMTP with App Password.
* Designing a secure password recovery flow.
* Generating unique reset tokens.
* Handling expired and invalid tokens.
* Preventing reuse of reset links.
* Integrating email sending with Spring Boot.
* Testing password reset without a frontend.
* Securing password updates with BCrypt.

---

# Key Takeaways

* Password recovery should never expose sensitive information about user accounts.
* Reset links should always use unique, time-limited tokens instead of temporary passwords.
* Spring Mail provides a clean way to integrate email functionality into Spring Boot applications.
* BCrypt ensures passwords remain securely encrypted before being stored.
* Separating email logic into a dedicated service improves maintainability and reusability.
* A complete authentication module includes registration, login, password change, and secure password recovery to provide a production-ready user experience.

---