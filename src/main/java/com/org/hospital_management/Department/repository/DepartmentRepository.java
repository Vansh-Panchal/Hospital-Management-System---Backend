package com.org.hospital_management.Department.repository;

import com.org.hospital_management.Department.entity.Department;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department,Long> {

    boolean existsByDepartmentName(String departmentName);

    boolean existsByDepartmentNameAndIdNot(String departmentName, Long id);

    Page<Department> findByDepartmentNameContainingIgnoreCase(
            String departmentName,
            Pageable pageable
    );
}
