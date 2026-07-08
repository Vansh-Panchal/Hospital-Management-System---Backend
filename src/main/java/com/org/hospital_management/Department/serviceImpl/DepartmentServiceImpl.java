package com.org.hospital_management.Department.serviceImpl;

import com.org.hospital_management.Department.dto.DepartmentRequest;
import com.org.hospital_management.Department.dto.DepartmentResponse;
import com.org.hospital_management.Department.entity.Department;
import com.org.hospital_management.Department.mapper.DepartmentMapper;
import com.org.hospital_management.Department.repository.DepartmentRepository;
import com.org.hospital_management.Department.service.DepartmentService;
import com.org.hospital_management.exception.DepartmentAlreadyExistsException;
import com.org.hospital_management.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public DepartmentResponse createDepartment(DepartmentRequest request) {
        if(departmentRepository.existsByDepartmentName(request.getDepartmentName())){
            throw new DepartmentAlreadyExistsException("Department already exists by name : "+request.getDepartmentName());
        }

        Department department = DepartmentMapper.toEntity(request);
        Department savedDepartemnt = departmentRepository.save(department);
        return DepartmentMapper.toResponse(savedDepartemnt);
    }

    @Override
    public Page<DepartmentResponse> getDepartments(String name, int page, int size, String sortBy,
                                                   String direction) {
        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page,size,sort);
        Page<Department> departments;
        if(name != null && !name.isBlank())
        {
            departments = departmentRepository.findByDepartmentNameContainingIgnoreCase(name,pageable);
        }
        else{
            departments = departmentRepository.findAll(pageable);
        }
        return departments.map(DepartmentMapper::toResponse);
    }

    @Override
    public DepartmentResponse getDepartmentById(Long id) {
        Department department =  departmentRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Department not found with id : "+id));

        return DepartmentMapper.toResponse(department);
    }

    @Override
    public DepartmentResponse updateDepartment(Long id, DepartmentRequest request) {
        Department department =  departmentRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Department not found with id : "+id));

        if(departmentRepository.existsByDepartmentNameAndIdNot(request.getDepartmentName(), id))
        {
            throw  new DepartmentAlreadyExistsException("Department Already exists");
        }

        DepartmentMapper.updateEntity(department,request);

        Department updatedResponse = departmentRepository.save(department);

        return DepartmentMapper.toResponse(updatedResponse);
    }

    @Override
    public void deleteDepartment(Long id) {
        Department department = departmentRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Department Not found with id : "+id));

        departmentRepository.delete(department);
    }
}
