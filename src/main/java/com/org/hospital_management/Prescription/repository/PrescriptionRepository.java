package com.org.hospital_management.Prescription.repository;

import com.org.hospital_management.Prescription.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription,Long> {

    boolean existsByAppointmentId(Long id);
    Optional<Prescription> findByAppointmentId(Long id);
}
