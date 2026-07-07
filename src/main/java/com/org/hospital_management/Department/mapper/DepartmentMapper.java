package com.org.hospital_management.Department.mapper;

import com.org.hospital_management.Department.dto.DepartmentRequest;
import com.org.hospital_management.Department.dto.DepartmentResponse;
import com.org.hospital_management.Department.entity.Department;

import java.util.ArrayList;
import java.util.List;

public class DepartmentMapper {

    public DepartmentMapper() {
    }

    public static Department toEntity(DepartmentRequest request)
    {
        Department department = new Department();
        department.setDepartmentName(request.getDepartmentName());
        department.setDescription(request.getDescription());
        return department;
    }

    public static DepartmentResponse toResponse(Department department)
    {
        DepartmentResponse response = new DepartmentResponse();
        response.setId(department.getId());
        response.setDepartmentName(department.getDepartmentName());
        response.setDescription(department.getDescription());
        response.setActive(department.getActive());
        return response;
    }

    public static void updateEntity(Department department, DepartmentRequest request)
    {
        department.setDepartmentName(request.getDepartmentName());
        department.setDescription(request.getDescription());
    }

    public static List<DepartmentResponse> toResponseEntity(
            List<Department> departments){

        List<DepartmentResponse> responses = new ArrayList<>();

        for(Department department : departments)
        {
            responses.add(toResponse(department));
        }
        return responses;
    }
}
