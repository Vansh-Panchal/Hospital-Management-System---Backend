package com.org.hospital_management.Receptionist.controller;

import com.org.hospital_management.Receptionist.dto.ReceptionistRequest;
import com.org.hospital_management.Receptionist.dto.ReceptionistResponse;
import com.org.hospital_management.Receptionist.service.ReceptionistService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/receptionists")
public class ReceptionistController {

    private final ReceptionistService receptionistService;

    public ReceptionistController(ReceptionistService receptionistService) {
        this.receptionistService = receptionistService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ReceptionistResponse> createReceptionist(
            @Valid @RequestBody ReceptionistRequest request)
    {
        ReceptionistResponse response = receptionistService.createReceptionist(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<Page<ReceptionistResponse>> getAllReceptionist(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    )
    {
        return ResponseEntity.ok(receptionistService.getAllReceptionist(page,size,sortBy,direction));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<ReceptionistResponse> getReceptionistById(
            @PathVariable Long id)
    {
        return ResponseEntity.ok(receptionistService.getReceptionistById(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ReceptionistResponse> updateReceptionist(
            @PathVariable Long id,
            @Valid @RequestBody ReceptionistRequest request)
    {
        return ResponseEntity.ok(receptionistService.updateReceptionist(id,request));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteReceptionist(
            @PathVariable Long id)
    {
        receptionistService.deleteReceptionist(id);
        return ResponseEntity.ok("Receptionist Deleted Successfully");
    }
}
