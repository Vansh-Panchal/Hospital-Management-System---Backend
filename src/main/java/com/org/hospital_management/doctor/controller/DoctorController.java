package com.org.hospital_management.doctor.controller;

import com.org.hospital_management.doctor.dto.DoctorRequest;
import com.org.hospital_management.doctor.dto.DoctorResponse;
import com.org.hospital_management.doctor.entity.Doctor;
import com.org.hospital_management.doctor.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<DoctorResponse> createDoctor(
            @Valid @RequestBody DoctorRequest request)
    {
        DoctorResponse response = doctorService.createDoctor(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PreAuthorize(("hasAnyRole('ADMIN','DOCTOR','RECEPTIONIST')"))
    @GetMapping
    public ResponseEntity<Page<DoctorResponse>> getDoctors(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String specialization,
            @RequestParam(required = false) String department,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "firstName") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    )
    {
        return ResponseEntity.ok(doctorService.getAllDoctors(name,specialization,department,page
                ,size,sortBy,direction));
    }

    @PreAuthorize(("hasAnyRole('ADMIN','DOCTOR','RECEPTIONIST')"))
    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponse> getDoctorsById(
            @PathVariable Long id)
    {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<DoctorResponse> updateDoctor(
            @PathVariable Long id,
            @Valid @RequestBody DoctorRequest request)
    {
        return ResponseEntity.ok(doctorService.updateDoctor(id,request));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDoctor(
            @PathVariable Long id)
    {
        doctorService.deleteDoctor(id);
        return ResponseEntity.ok("Doctor Deleted Successfully");
    }
}
