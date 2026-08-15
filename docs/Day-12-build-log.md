# Day 12 Build Log - Patient Email Notifications & Automated Communication

## Time Spent

**Total:** 6 Hours

## Objective

Today's goal was to extend the Spring Mail integration implemented in the authentication module and use it for automated communication throughout the hospital management system.

Previously, email functionality was mainly used for **Forgot Password** and **Reset Password**.

Today, the email service was extended so that patients can receive important hospital-related notifications automatically.

The system can now send emails for:

- Patient Welcome Message
- Appointment Booking Confirmation
- Prescription Information
- Password Recovery
- Other future patient-related notifications

This improves communication between the hospital system and patients while keeping email-related functionality centralized inside the backend.

## What I Learned

- Event-Based Email Notification Design
- Spring Mail Service Reusability
- HTML Email Content
- Automated Email Notifications
- Email Template Design
- Service-to-Service Communication
- Patient Communication Workflow
- Appointment Email Integration
- Prescription Email Integration
- Separation of Email Logic from Business Logic
- Reusable Email Service Design
- Exception Handling During Email Operations

## Implemented Components

### 1. Extended Email Service

Extended the existing `MailService` to support multiple types of hospital-related emails.

The email service is now responsible for sending:

- Welcome Emails
- Appointment Confirmation Emails
- Prescription Emails
- Password Reset Emails
- Future hospital notifications

This prevents email logic from being duplicated across different services.

### 2. Patient Welcome Email

Integrated email notification into the patient creation workflow.

When a new patient is added:

**Flow:**

```
Patient Created
      ↓
Patient Saved in Database
      ↓
Patient Email Retrieved
      ↓
Welcome Email Generated
      ↓
Email Sent
      ↓
Patient Receives Welcome Message
```

Verified that:

- Patient record is saved before the email is triggered
- Patient email is correctly retrieved
- Welcome email content is generated
- Email service is called with the correct recipient

### 3. Appointment Booking Confirmation Email

Integrated email notification into the appointment booking workflow.

**Flow:**

```
Appointment Booked
      ↓
Appointment Saved in Database
      ↓
Patient & Doctor Details Retrieved
      ↓
Confirmation Email Generated
      ↓
Email Sent
      ↓
Patient Receives Confirmation
```

Verified that:

- Appointment is persisted before the notification is sent
- Patient and doctor details are correctly included in the email content
- Confirmation email is dispatched through the shared `MailService`

### 4. Prescription Email

Integrated email notification into the prescription workflow.

**Flow:**

```
Prescription Created
      ↓
Prescription Saved in Database
      ↓
Patient Details Retrieved
      ↓
Prescription Email Generated
      ↓
Email Sent
      ↓
Patient Receives Prescription Details
```

Verified that:

- Prescription is saved before the email is triggered
- Prescription details are correctly formatted into the email content
- Email service is called with the correct recipient

### 5. HTML Email Templates

Designed simple HTML-based email templates for each notification type to make patient communication clearer and more professional, rather than relying on plain text emails.

Templates were created for:

- Welcome Email
- Appointment Confirmation Email
- Prescription Email

### 6. Separation of Email Logic from Business Logic

Email-sending logic was kept out of the core business services (`PatientServiceImpl`, `AppointmentServiceImpl`, `PrescriptionServiceImpl`) and centralized inside `MailService`.

```
Business Service
       ↓
Calls MailService
       ↓
MailService Builds Email Content
       ↓
MailService Sends Email
```

This keeps business logic clean and makes the email system reusable and easy to extend.

### 7. Exception Handling During Email Operations

Wrapped email-sending logic with exception handling so that a failure in the email service does not break the core business operation (e.g. patient creation should still succeed even if the welcome email fails to send).

Verified:

- Core operation (save patient/appointment/prescription) completes successfully
- Email failures are caught and logged
- Email failures do not roll back or block the main business transaction

## Patient Notification Coverage

**Patient Welcome Email**
- ✅ Triggered on patient creation
- ✅ Correct recipient email used
- ✅ Email content generated correctly

**Appointment Confirmation Email**
- ✅ Triggered on appointment booking
- ✅ Patient and doctor details included
- ✅ Email content generated correctly

**Prescription Email**
- ✅ Triggered on prescription creation
- ✅ Prescription details included
- ✅ Email content generated correctly

**Exception Handling**
- ✅ Email failures do not block core business operations
- ✅ Email failures are handled gracefully

## Testing Architecture

Email notification behavior was verified alongside existing business logic without requiring a real SMTP server, using the same mocking approach established on Day 11.

```
Business Service
      ↓
MailService (Mocked)
      ↓
Email Content Verified
      ↓
No Real SMTP Server Required
```

## Important Concepts Applied

### Centralized Email Service

All hospital-related emails are routed through a single, reusable `MailService`, avoiding duplicated mailing logic across patient, appointment, and prescription services.

```
Multiple Services ❌ (each sending emails independently)
        ↓
Single MailService ✅ (centralized email logic)
```

### Event-Driven Notification Pattern

Each core action (patient creation, appointment booking, prescription creation) triggers a corresponding email notification as a follow-up step, keeping notification logic decoupled from the primary workflow.

### Fail-Safe Communication

Email sending was treated as a non-critical side effect: if it fails, the core business operation still completes, and the failure is handled without disrupting the user experience.

## Key Takeaways

- The existing `MailService` from the authentication module could be extended and reused for patient-facing notifications, avoiding duplicated email logic.
- Centralizing email logic inside `MailService` keeps business services (`PatientServiceImpl`, `AppointmentServiceImpl`, `PrescriptionServiceImpl`) focused purely on their core responsibilities.
- HTML email templates improve the professionalism and clarity of patient communication compared to plain text.
- Wrapping email operations in exception handling ensures that email failures never block or roll back core business transactions like patient creation or appointment booking.
- Event-based email triggers (welcome, appointment confirmation, prescription) create a consistent and predictable patient communication workflow.
- Separating email logic from business logic makes the system easier to extend with future notification types.
- Building on Day 11's testing foundation, email-related behavior can be verified without a real SMTP server by mocking `MailService`.