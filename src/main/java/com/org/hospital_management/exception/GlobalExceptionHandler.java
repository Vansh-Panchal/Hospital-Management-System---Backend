package com.org.hospital_management.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ErrorResponse buildErrorResponse(
            HttpStatus status,
            String message,
            HttpServletRequest request
    )
    {
        return new ErrorResponse(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                message,
                request.getRequestURI()
        );
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleAlreadyExists(
            EmailAlreadyExistsException ex,
            HttpServletRequest request )
    {
        return new ResponseEntity<>(buildErrorResponse(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                request),
                HttpStatus.CONFLICT);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFound(
            UserNotFoundException ex,
            HttpServletRequest request)
    {
        return new ResponseEntity<>(buildErrorResponse(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request),
                HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidCredentialException.class)
    public ResponseEntity<ErrorResponse> handleInvalidCredential(
            InvalidCredentialException ex,
            HttpServletRequest request)
    {
        return new ResponseEntity<ErrorResponse>(buildErrorResponse(
                HttpStatus.UNAUTHORIZED,
                ex.getMessage(),
                request),
                HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(PatientAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handlePatientAlreadyExistsException(
            PatientAlreadyExistsException ex,
            HttpServletRequest request) {

        ErrorResponse error = new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                ex.getMessage(),
                request.getRequestURI()
        );

        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(
            ResourceNotFoundException ex,
            HttpServletRequest request) {

        ErrorResponse error = new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                ex.getMessage(),
                request.getRequestURI()
        );

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(DepartmentAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleDepartmentAlreadyExists(
            DepartmentAlreadyExistsException ex, HttpServletRequest request)
    {
        return new ResponseEntity<>(buildErrorResponse(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                request),
                HttpStatus.CONFLICT);
    }

    public ResponseEntity<ErrorResponse> handleDoctorAlreadyExists(
            DoctorAlreadyExistsException ex, HttpServletRequest request)
    {
        return new ResponseEntity<>(buildErrorResponse(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                request),
                HttpStatus.CONFLICT);
    }
    @ExceptionHandler(AppointmentAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleAppointmentAlreadyExists(
            AppointmentAlreadyExistsException ex,
            HttpServletRequest request
    )
    {
        return new ResponseEntity<>(buildErrorResponse(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                request),
                HttpStatus.CONFLICT);
    }
    @ExceptionHandler(PrescriptionAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handlePrescriptionAlreadyExists(
            PrescriptionAlreadyExistsException ex,
            HttpServletRequest request
    )
    {
        return new ResponseEntity<>(buildErrorResponse(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                request),
                HttpStatus.CONFLICT);
    }
    @ExceptionHandler(PasswordMismatchException.class)
    public ResponseEntity<ErrorResponse> handlePasswordMismatch(
            PasswordMismatchException ex,
            HttpServletRequest request)
    {
        return new ResponseEntity<>(buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                request),
                HttpStatus.BAD_GATEWAY);
    }
    @ExceptionHandler(InvalidCredentialException.class)
    public ResponseEntity<ErrorResponse> handleInvalidException(
            InvalidCredentialException ex,
            HttpServletRequest request)
    {
        return new ResponseEntity<>(buildErrorResponse(
                HttpStatus.UNAUTHORIZED,
                ex.getMessage(),
                request),
                HttpStatus.UNAUTHORIZED);
    }

}
