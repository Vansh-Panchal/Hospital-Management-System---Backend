package com.org.hospital_management.Receptionist.repository;

import com.org.hospital_management.Receptionist.entity.Receptionist;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReceptionistRepository extends JpaRepository<Receptionist, Long> {

    Page<Receptionist> findByUser_NameContainingIgnoreCase(
            String name,
            Pageable pageable);

    Page<Receptionist> findByUser_EmailContainingIgnoreCase(
            String email,
            Pageable pageable);

    Page<Receptionist> findAll(Pageable pageable);
}