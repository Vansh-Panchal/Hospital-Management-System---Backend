package com.org.hospital_management.Department.service;

import com.org.hospital_management.Department.dto.DepartmentRequest;
import com.org.hospital_management.Department.dto.DepartmentResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public interface DepartmentService {

    DepartmentResponse createDepartment(DepartmentRequest request);

    Page<DepartmentResponse> getDepartments(
            String name,
            int page,
            int size,
            String sortBy,
            String direction
    );

    DepartmentResponse getDepartmentById(Long id);

    DepartmentResponse updateDepartment(Long id,DepartmentRequest request);

    void deleteDepartment(Long id);
}
