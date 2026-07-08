package com.org.hospital_management.doctor.dto;

import jakarta.validation.constraints.*;

public class DoctorRequest {
    @NotBlank(message = "First Name is required")
    private String firstName;
    private String lastName;
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid Email")
    private String email;
    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10}$",message = "Invalid Phone")
    private String phone;
    @NotBlank(message = "Specialization is required")
    private String specialization;
    @NotBlank(message = "Qualification is required")
    private String qualification;
    @Min(value = 0,message = "Experience can not be negative")
    private Integer experience;
    @Positive(message = "Consultant Fees must be greater than 0")
    @NotNull(message = "Consultant Fees is required")
    private Double consultantFees;
    @NotNull(message = "Department is required")
    private Long departmentId;
    private Boolean available;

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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }

    public Double getConsultantFees() {
        return consultantFees;
    }

    public void setConsultantFees(Double consultantFees) {
        this.consultantFees = consultantFees;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
