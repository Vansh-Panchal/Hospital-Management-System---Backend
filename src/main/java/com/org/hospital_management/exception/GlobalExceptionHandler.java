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
}
