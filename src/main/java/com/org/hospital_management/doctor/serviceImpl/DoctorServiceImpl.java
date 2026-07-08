package com.org.hospital_management.doctor.serviceImpl;

import com.org.hospital_management.Department.entity.Department;
import com.org.hospital_management.Department.repository.DepartmentRepository;
import com.org.hospital_management.doctor.dto.DoctorRequest;
import com.org.hospital_management.doctor.dto.DoctorResponse;
import com.org.hospital_management.doctor.entity.Doctor;
import com.org.hospital_management.doctor.mapper.DoctorMapper;
import com.org.hospital_management.doctor.repository.DoctorRepository;
import com.org.hospital_management.doctor.service.DoctorService;
import com.org.hospital_management.exception.DoctorAlreadyExistsException;
import com.org.hospital_management.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    public DoctorServiceImpl(DoctorRepository doctorRepository, DepartmentRepository departmentRepository) {
        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public DoctorResponse createDoctor(DoctorRequest request) {

        if(doctorRepository.existsByEmail(request.getEmail()))
        {
            throw new DoctorAlreadyExistsException("Doctor already exists with email : "+request.getEmail());
        }
        if(doctorRepository.existsByPhone(request.getPhone()))
        {
            throw new DoctorAlreadyExistsException("Doctor already exists with phone : "+request.getPhone());
        }
        Department department = departmentRepository.findById(request.getDepartmentId()).orElseThrow(() ->
                new ResourceNotFoundException("Department Not found with id : "+request.getDepartmentId()));

        Doctor doctor = DoctorMapper.toEntity(request);
        doctor.setDepartment(department);

        Doctor savedDoctor = doctorRepository.save(doctor);
        return DoctorMapper.toResponse(savedDoctor);
    }

    @Override
    public DoctorResponse getDoctorById(Long id) {

        Doctor doctor = doctorRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Doctor Not found with id : "+id));

        return DoctorMapper.toResponse(doctor);
    }

    @Override
    public Page<DoctorResponse> getAllDoctors(String name, String specialization, String department,
                int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Doctor> doctors;
        if(name != null && !name.isBlank())
        {
            doctors = doctorRepository.findByFirstNameContainingIgnoreCase(name,pageable);
        }
        else if(specialization != null && !specialization.isBlank())
        {
            doctors = doctorRepository.findBySpecializationContainingIgnoreCase(specialization,pageable);
        }
        else if(department != null && !department.isBlank())
        {
            doctors = doctorRepository.findByDepartment_DepartmentNameContainingIgnoreCase(department,pageable);
        }
        else{
            doctors = doctorRepository.findAll(pageable);
        }
        return doctors.map(DoctorMapper :: toResponse);
    }

    @Override
    public DoctorResponse updateDoctor(Long id, DoctorRequest request) {

        Doctor doctor = doctorRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Doctor not found with id : "+id));

        if(doctorRepository.existsByEmailAndIdNot(request.getEmail(), id))
        {
            throw  new DoctorAlreadyExistsException("Doctor already exists with email : "+request.getEmail());
        }
        if(doctorRepository.existsByPhoneAndIdNot(request.getPhone(), id))
        {
            throw new DoctorAlreadyExistsException("Doctor already exists with phone : "+request.getPhone());
        }
        Department department = departmentRepository.findById(request.getDepartmentId()).orElseThrow(() ->
                new ResourceNotFoundException("Department not exists with id : "+request.getDepartmentId()));

        DoctorMapper.updateEntity(doctor,request);
        doctor.setDepartment(department);

        Doctor updateDoctor = doctorRepository.save(doctor);
        return DoctorMapper.toResponse(updateDoctor);
    }

    @Override
    public void deleteDoctor(Long id) {

        Doctor doctor = doctorRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Doctor not found with id : "+id));

        doctorRepository.delete(doctor);
    }
}
