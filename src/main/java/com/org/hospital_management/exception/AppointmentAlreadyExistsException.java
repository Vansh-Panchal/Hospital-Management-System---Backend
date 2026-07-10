package com.org.hospital_management.exception;

public class AppointmentAlreadyExistsException extends RuntimeException{
    public AppointmentAlreadyExistsException(String message) {
        super(message);
    }
}
