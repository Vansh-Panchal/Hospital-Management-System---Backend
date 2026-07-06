package com.org.hospital_management.patient.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PatientRequest {
    @NotBlank(message = "First Name must be required")
    private String firstName;

    private String lastName;
    @Email(message = "Invalid Email")
    private String email;
    @NotBlank(message = "Gender is required")
    private String gender;
    @NotBlank(message = "Phone Number must be required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone Number must require 10 digits")
    private String phone;

    private String address;
    @Past(message = "Date of Birth must be in past")
    private LocalDate dateOfBirth;
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone Number must require 10 digits")
    private String emergencyContact;

    private String bloodGroup;

    public PatientRequest() {
    }

    public PatientRequest(String firstName, String lastName, String email, String gender,
                          String phone, String address, LocalDate dateOfBirth, String emergencyContact,
                          String bloodGroup) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.gender = gender;
        this.phone = phone;
        this.address = address;
        this.dateOfBirth = dateOfBirth;
        this.emergencyContact = emergencyContact;
        this.bloodGroup = bloodGroup;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }
}
