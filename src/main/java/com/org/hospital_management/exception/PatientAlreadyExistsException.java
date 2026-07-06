package com.org.hospital_management.exception;

public class PatientAlreadyExistsException extends RuntimeException{

    public PatientAlreadyExistsException(String message) {
        super(message);
    }
}
