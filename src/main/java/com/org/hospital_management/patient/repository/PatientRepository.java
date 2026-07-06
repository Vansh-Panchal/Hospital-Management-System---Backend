package com.org.hospital_management.patient.repository;

import com.org.hospital_management.patient.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {

    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
}
