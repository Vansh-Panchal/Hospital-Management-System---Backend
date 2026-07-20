package com.org.hospital_management.Receptionist.repository;

import com.org.hospital_management.Receptionist.entity.Receptionist;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;

@Repository
public interface ReceptionistRepository extends JpaRepository<Receptionist,Long> {

    Page<Receptionist> getAll(Pageable pageable);
}
