package com.org.hospital_management.Appointment.service;

import com.org.hospital_management.Appointment.dto.AppointmentRequest;
import com.org.hospital_management.Appointment.dto.AppointmentResponse;
import com.org.hospital_management.Appointment.dto.AppointmentUpdateRequest;
import com.org.hospital_management.Appointment.entity.Appointment;
import com.org.hospital_management.Appointment.entity.AppointmentStatus;
import org.springframework.data.domain.Page;

import java.time.LocalDate;

public interface AppointmentService {

    AppointmentResponse createAppointment(AppointmentRequest request);
    AppointmentResponse getAppointmentById(Long id);
    Page<AppointmentResponse> getAllAppointments(
            String name,
            String doctor,
            AppointmentStatus status,
            LocalDate date,
            int page,
            int size,
            String sortBy,
            String direction
    );

    AppointmentResponse updateAppointment(
            Long id,
            AppointmentUpdateRequest request
    );

    void deleteAppointment(Long id);
}
