package com.org.hospital_management.patient.repository;

import com.org.hospital_management.patient.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {

    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
    boolean existsByEmailAndIdNot(String email, Long id);
    boolean existsByPhoneAndIdNot(String phone, Long id);

    //find by all methods -- search
    List<Patient> findByFirstNameContainingIgnoreCase(String firstname);

    Optional<Patient> findByPhone(String phone);
    Optional<Patient> findByEmail(String email);
}
