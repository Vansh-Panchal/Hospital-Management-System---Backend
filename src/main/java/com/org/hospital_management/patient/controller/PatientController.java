package com.org.hospital_management.patient.controller;

import com.org.hospital_management.patient.dto.PatientRequest;
import com.org.hospital_management.patient.dto.PatientResponse;
import com.org.hospital_management.patient.service.PatientService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST')")
    @PostMapping
    public ResponseEntity<PatientResponse> createPatient(
            @Valid @RequestBody PatientRequest request)
    {
        PatientResponse response = patientService.createPatient(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'RECEPTIONIST')")
    @GetMapping
    public ResponseEntity<Page<PatientResponse>> getAllPatient(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    )
    {
        return ResponseEntity.ok(patientService.getAllPatients(page,size,sortBy,direction));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'RECEPTIONIST')")
    @GetMapping("/{id}")
    public ResponseEntity<PatientResponse> getPatientById(@PathVariable Long id)
    {
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST')")
    @PutMapping("/{id}")
    public ResponseEntity<PatientResponse> updatePatient(
            @PathVariable Long id,
            @Valid @RequestBody PatientRequest request)
    {
        return ResponseEntity.ok(patientService.updatePatient(id,request));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePatient(@PathVariable Long id)
    {
        patientService.deletePatient(id);
        return  ResponseEntity.ok("Patient Deleted Successfully");
    }

    //search
    @GetMapping("/search/name")
    public ResponseEntity<List<PatientResponse>> searchByName(
            @RequestParam String name)
    {
        return ResponseEntity.ok(patientService.searchByName(name));
    }

    @GetMapping("/search/phone")
    public ResponseEntity<PatientResponse> searchByPhone(
            @RequestParam String phone)
    {
        return ResponseEntity.ok(patientService.searchByPhone(phone));
    }

    @GetMapping("/search/email")
    public ResponseEntity<PatientResponse> searchByEmail(
            @RequestParam String email)
    {
        return ResponseEntity.ok(patientService.searchByEmail(email));
    }
}
