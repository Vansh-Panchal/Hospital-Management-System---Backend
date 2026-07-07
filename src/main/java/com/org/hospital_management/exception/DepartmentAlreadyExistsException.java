package com.org.hospital_management.exception;

public class DepartmentAlreadyExistsException extends RuntimeException{

    public DepartmentAlreadyExistsException(String message) {
        super(message);
    }
}
