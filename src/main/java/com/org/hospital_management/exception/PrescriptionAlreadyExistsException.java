package com.org.hospital_management.exception;

public class PrescriptionAlreadyExistsException extends RuntimeException{
    public PrescriptionAlreadyExistsException(String message) {
        super(message);
    }
}
