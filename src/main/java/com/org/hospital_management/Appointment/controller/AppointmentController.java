package com.org.hospital_management.Appointment.controller;

import com.org.hospital_management.Appointment.dto.AppointmentRequest;
import com.org.hospital_management.Appointment.dto.AppointmentResponse;
import com.org.hospital_management.Appointment.dto.AppointmentUpdateRequest;
import com.org.hospital_management.Appointment.entity.AppointmentStatus;
import com.org.hospital_management.Appointment.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
    @PostMapping
    public ResponseEntity<AppointmentResponse> createAppointment(
            @Valid @RequestBody AppointmentRequest request
            )
    {
        AppointmentResponse response = appointmentService.createAppointment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PreAuthorize("hasAnyRole('DOCTOR','ADMIN','RECEPTIONIST')")
    @GetMapping
    public ResponseEntity<Page<AppointmentResponse>> getAppointments(
            @RequestParam(required = false) String patient,
            @RequestParam(required = false) String doctor,
            @RequestParam(required = false) AppointmentStatus status,
            @RequestParam(required = false) LocalDate date,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "appointmentDate") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
            )
    {
        return ResponseEntity.ok(appointmentService.getAllAppointments(
                patient,
                doctor,
                status,
                date,
                page,
                size,
                sortBy,
                direction
        ));
    }

    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','RECEPTIONIST')")
    @GetMapping("/{id}")
    public ResponseEntity<AppointmentResponse> getAppointmentById(
            @PathVariable Long id
    ){
        return ResponseEntity.ok(appointmentService.getAppointmentById(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
    @PutMapping("/{id}")
    public ResponseEntity<AppointmentResponse> updateAppointment(
            @PathVariable Long id,
            @Valid @RequestBody AppointmentUpdateRequest request
    ){
        return ResponseEntity.ok(appointmentService.updateAppointment(id,request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAppointment(
            @PathVariable Long id
    ){
        appointmentService.deleteAppointment(id);
        return ResponseEntity.ok("Appointment Deleted Successfully");
    }
}
