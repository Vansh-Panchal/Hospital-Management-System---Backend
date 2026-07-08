package com.org.hospital_management.doctor.repository;

import com.org.hospital_management.doctor.entity.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Long> {

    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
    boolean existsByEmailAndIdNot(String email, Long id);
    boolean existsByPhoneAndIdNot(String phone, Long id);

    Page<Doctor> findByFirstNameContainingIgnoreCase(String firstName , Pageable pageable);
    Page<Doctor> findBySpecializationContainingIgnoreCase(String specialization, Pageable pageable);
    Page<Doctor> findByDepartment_DepartmentNameContainingIgnoreCase(String departmentName, Pageable pageable);
}
