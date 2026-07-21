package com.org.hospital_management.doctor.serviceImpl;

import com.org.hospital_management.Department.entity.Department;
import com.org.hospital_management.Department.repository.DepartmentRepository;
import com.org.hospital_management.auth.entity.Role;
import com.org.hospital_management.auth.entity.User;
import com.org.hospital_management.auth.repository.UserRepository;
import com.org.hospital_management.doctor.dto.DoctorRequest;
import com.org.hospital_management.doctor.dto.DoctorResponse;
import com.org.hospital_management.doctor.entity.Doctor;
import com.org.hospital_management.doctor.mapper.DoctorMapper;
import com.org.hospital_management.doctor.repository.DoctorRepository;
import com.org.hospital_management.doctor.service.DoctorService;
import com.org.hospital_management.exception.DoctorAlreadyExistsException;
import com.org.hospital_management.exception.EmailAlreadyExistsException;
import com.org.hospital_management.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DoctorServiceImpl(
            DoctorRepository doctorRepository,
            DepartmentRepository departmentRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    @Override
    public DoctorResponse createDoctor(DoctorRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException(
                    "Email already exists.");
        }

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found with id : "
                                        + request.getDepartmentId()));
        User user = new User();

        user.setName(request.getName());

        user.setEmail(request.getEmail());

        String generatedPassword =
                request.getName().replaceAll("\\s+", "") + "@123";

        user.setPassword(
                passwordEncoder.encode(generatedPassword));

        user.setRole(Role.DOCTOR);

        User savedUser = userRepository.save(user);

        Doctor doctor = new Doctor();

        doctor.setPhone(request.getPhone());

        doctor.setSpecialization(request.getSpecialization());

        doctor.setQualification(request.getQualification());

        doctor.setExperience(request.getExperience());

        doctor.setConsultantFees(request.getConsultantFees());

//        doctor.setJoiningDate(request.getJoiningDate());

        doctor.setDepartment(department);

        doctor.setUser(savedUser);

        Doctor savedDoctor = doctorRepository.save(doctor);

        return DoctorMapper.toResponse(savedDoctor);
    }

    @Override
    public DoctorResponse getDoctorById(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Doctor not found with id : " + id));

        return DoctorMapper.toResponse(doctor);
    }

    @Override
    public Page<DoctorResponse> getAllDoctors(
            String name,
            String specialization,
            String department,
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Doctor> doctorPage;

        if (name != null && !name.isBlank()) {

            doctorPage = doctorRepository
                    .findByUser_NameContainingIgnoreCase(
                            name,
                            pageable);

        } else if (specialization != null && !specialization.isBlank()) {

            doctorPage = doctorRepository
                    .findBySpecializationContainingIgnoreCase(
                            specialization,
                            pageable);

        } else if (department != null && !department.isBlank()) {

            doctorPage = doctorRepository
                    .findByDepartment_DepartmentNameContainingIgnoreCase(
                            department,
                            pageable);

        } else {

            doctorPage = doctorRepository.findAll(pageable);

        }

        return doctorPage.map(DoctorMapper::toResponse);
    }

    @Override
    public Page<DoctorResponse> getAllDoctors(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Doctor> doctorPage = doctorRepository.findAll(pageable);

        return doctorPage.map(DoctorMapper::toResponse);
    }

    @Override
    public DoctorResponse updateDoctor(
            Long id,
            DoctorRequest request) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Doctor not found with id : " + id));

        Department department = departmentRepository.findById(
                        request.getDepartmentId()).orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with id : " + request.getDepartmentId()));

        User user = doctor.getUser();

        if (!user.getEmail().equals(request.getEmail())
                && userRepository.existsByEmail(request.getEmail())) {

            throw new EmailAlreadyExistsException(
                    "Email already exists.");
        }

        user.setName(request.getName());

        user.setEmail(request.getEmail());

        userRepository.save(user);

        doctor.setPhone(request.getPhone());

        doctor.setSpecialization(request.getSpecialization());

        doctor.setQualification(request.getQualification());

        doctor.setExperience(request.getExperience());

        doctor.setConsultantFees(request.getConsultantFees());

//        doctor.setJoiningDate(request.getJoiningDate());

        doctor.setDepartment(department);

        Doctor updatedDoctor = doctorRepository.save(doctor);

        return DoctorMapper.toResponse(updatedDoctor);
    }

    @Override
    public void deleteDoctor(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Doctor not found with id : " + id));

        User user = doctor.getUser();

        doctorRepository.delete(doctor);

        userRepository.delete(user);
    }
}
