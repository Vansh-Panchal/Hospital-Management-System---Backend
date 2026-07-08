package com.org.hospital_management.exception;

public class DoctorAlreadyExistsException extends RuntimeException{

    public DoctorAlreadyExistsException(String message) {
        super(message);
    }
}
