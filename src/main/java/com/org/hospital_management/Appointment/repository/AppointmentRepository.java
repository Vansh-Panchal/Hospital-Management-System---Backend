package com.org.hospital_management.Appointment.repository;

import com.org.hospital_management.Appointment.entity.Appointment;
import com.org.hospital_management.Appointment.entity.AppointmentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    Page<Appointment> findByPatient_FirstNameContainingIgnoreCase(
            String patient,
            Pageable pageable);

    Page<Appointment> findByDoctor_FirstNameContainingIgnoreCase(
            String doctor,
            Pageable pageable
    );

    boolean existsByDoctorIdAndAppointmentDateAndAppointmentTime(
            Long doctorTd,
            LocalDate appointmentDate,
            LocalTime appointmentTime
    );

    Page<Appointment> findByAppointmentDate(LocalDate date, Pageable pageable);

    Page<Appointment> findByAppointmentStatus(AppointmentStatus appointmentStatus, Pageable pageable);


}
