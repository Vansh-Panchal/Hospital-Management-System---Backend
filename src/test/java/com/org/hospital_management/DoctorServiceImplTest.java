package com.org.hospital_management;

import com.org.hospital_management.Department.entity.Department;
import com.org.hospital_management.Department.repository.DepartmentRepository;
import com.org.hospital_management.auth.entity.Role;
import com.org.hospital_management.auth.entity.User;
import com.org.hospital_management.auth.repository.UserRepository;
import com.org.hospital_management.doctor.dto.DoctorRequest;
import com.org.hospital_management.doctor.dto.DoctorResponse;
import com.org.hospital_management.doctor.entity.Doctor;
import com.org.hospital_management.doctor.repository.DoctorRepository;
import com.org.hospital_management.doctor.serviceImpl.DoctorServiceImpl;
import com.org.hospital_management.exception.EmailAlreadyExistsException;
import com.org.hospital_management.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DoctorServiceImplTest {
    @Mock
    DoctorRepository doctorRepository;
    @Mock
    UserRepository userRepository;
    @Mock
    DepartmentRepository departmentRepository;
    @Mock
    PasswordEncoder passwordEncoder;
    @InjectMocks
    DoctorServiceImpl doctorService;
    Doctor doctor;
    User user;
    Department department;
    DoctorRequest request;

    @BeforeEach
    void setup()
    {
        department = new Department();
        department.setId(1L);
        department.setDepartmentName("cardiology");

        user = new User();
        user.setId(1L);
        user.setName("Rahul");
        user.setEmail("rahul@gmail.com");
        user.setPassword("encodedpassword");
        user.setRole(Role.DOCTOR);

        doctor = new Doctor();
        doctor.setId(1L);
        doctor.setUser(user);
        doctor.setDepartment(department);
        doctor.setPhone("9876543210");
        doctor.setSpecialization("Heart");
        doctor.setQualification("MBBS");
        doctor.setExperience(5);
        doctor.setConsultantFees(500.0);

        request = new DoctorRequest();
        request.setName("Rahul");
        request.setEmail("rahul@gmail.com");
        request.setPhone("9876543210");
        request.setDepartmentId(1L);
        request.setQualification("MBBS");
        request.setSpecialization("Heart");
        request.setExperience(5);
        request.setConsultantFees(500.0);
    }

    @Test
    void createDoctor_shouldCreateSuccessfully()
    {
        when(userRepository.existsByEmail(anyString()))
                .thenReturn(false);

        when(departmentRepository.findById(1L))
                .thenReturn(Optional.of(department));

        when(passwordEncoder.encode(anyString()))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenReturn(user);

        when(doctorRepository.save(any(Doctor.class)))
                .thenReturn(doctor);

        DoctorResponse response = doctorService.createDoctor(request);

        assertNotNull(response);
        assertEquals("Rahul", response.getName());

        verify(userRepository).save(any(User.class));
        verify(doctorRepository).save(any(Doctor.class));
    }
    @Test
    void createDoctor_shouldThrow_EmailAlreadyExists()
    {
        when(userRepository.existsByEmail(anyString())).thenReturn(true);
        assertThrows(EmailAlreadyExistsException.class,()->doctorService.createDoctor(request));
        verify(userRepository,never()).save(any());
        verify(doctorRepository,never()).save(any());
    }
    @Test
    void createDoctor_shouldThrow_DepartmentNotFound()
    {
        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(departmentRepository.findById(anyLong())).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class,()->doctorService.createDoctor(request));

    }
    @Test
    void getDoctorById_shouldReturnDoctor()
    {
        when(doctorRepository.findById(1L))
                .thenReturn(Optional.of(doctor));

        DoctorResponse response = doctorService.getDoctorById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Rahul", response.getName());
    }
    @Test
    void getDoctorById_shouldThrow_DoctorNotFound()
    {
        when(doctorRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> doctorService.getDoctorById(1L)
        );
    }
    @Test
    void getAllDoctors_ShouldReturnAllDoctors()
    {
        Pageable pageable = PageRequest.of(0,5);
        Page<Doctor> page = new PageImpl<>(List.of(doctor),pageable,1);
        when(doctorRepository.findAll(any(Pageable.class))).thenReturn(page);

        Page<DoctorResponse> response = doctorService.getAllDoctors(
                null,
                null,
                null,
                0,
                5,
                "id",
                "asc"
        );
        assertEquals(1,response.getTotalElements());
    }
    @Test
    void getAllDoctors_ShouldSearchByName() {

        Page<Doctor> page =
                new PageImpl<>(List.of(doctor));

        when(doctorRepository.findByUser_NameContainingIgnoreCase(
                eq("Rahul"),
                any(Pageable.class)))
                .thenReturn(page);

        Page<DoctorResponse> response =
                doctorService.getAllDoctors(
                        "Rahul",
                        null,
                        null,
                        0,
                        5,
                        "id",
                        "asc"
                );

        assertEquals(1,response.getTotalElements());
    }

    @Test
    void getAllDoctors_ShouldSearchBySpecialization() {

        Page<Doctor> page =
                new PageImpl<>(List.of(doctor));

        when(doctorRepository.findBySpecializationContainingIgnoreCase(
                eq("Heart"),
                any(Pageable.class)))
                .thenReturn(page);

        Page<DoctorResponse> response =
                doctorService.getAllDoctors(
                        null,
                        "Heart",
                        null,
                        0,
                        5,
                        "id",
                        "asc"
                );

        assertEquals(1,response.getTotalElements());
    }

    @Test
    void getAllDoctors_ShouldSearchByDepartment() {

        Page<Doctor> page =
                new PageImpl<>(List.of(doctor));

        when(doctorRepository
                .findByDepartment_DepartmentNameContainingIgnoreCase(
                        eq("Cardiology"),
                        any(Pageable.class)))
                .thenReturn(page);

        Page<DoctorResponse> response =
                doctorService.getAllDoctors(
                        null,
                        null,
                        "Cardiology",
                        0,
                        5,
                        "id",
                        "asc"
                );

        assertEquals(1,response.getTotalElements());
    }

    @Test
    void updateDoctor_shouldUpdateSuccessfully()
    {
        when(doctorRepository.findById(1L))
                .thenReturn(Optional.of(doctor));

        when(departmentRepository.findById(1L))
                .thenReturn(Optional.of(department));

        when(userRepository.save(any(User.class)))
                .thenReturn(user);

        when(doctorRepository.save(any(Doctor.class)))
                .thenReturn(doctor);

        DoctorResponse response =
                doctorService.updateDoctor(1L, request);

        assertNotNull(response);

        verify(userRepository).save(any(User.class));
        verify(doctorRepository).save(any(Doctor.class));
    }
    @Test
    void updateDoctor_ShouldThrow_WhenDoctorNotFound() {

        when(doctorRepository.findById(anyLong()))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> doctorService.updateDoctor(1L,request)
        );
    }

    @Test
    void updateDoctor_ShouldThrow_WhenDepartmentNotFound() {

        when(doctorRepository.findById(1L))
                .thenReturn(Optional.of(doctor));

        when(departmentRepository.findById(anyLong()))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> doctorService.updateDoctor(1L,request)
        );
    }

    @Test
    void updateDoctor_ShouldThrow_WhenEmailAlreadyExists() {

        User existingUser = doctor.getUser();
        existingUser.setEmail("old@gmail.com");

        request.setEmail("new@gmail.com");

        when(doctorRepository.findById(1L))
                .thenReturn(Optional.of(doctor));

        when(departmentRepository.findById(1L))
                .thenReturn(Optional.of(department));

        when(userRepository.existsByEmail("new@gmail.com"))
                .thenReturn(true);

        assertThrows(
                EmailAlreadyExistsException.class,
                () -> doctorService.updateDoctor(1L,request)
        );
    }

    @Test
    void deleteDoctor_ShouldDeleteSuccessfully() {

        when(doctorRepository.findById(1L))
                .thenReturn(Optional.of(doctor));

        doctorService.deleteDoctor(1L);

        verify(doctorRepository).delete(doctor);
        verify(userRepository).delete(user);
    }

    @Test
    void deleteDoctor_ShouldThrow_WhenDoctorNotFound() {

        when(doctorRepository.findById(anyLong()))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> doctorService.deleteDoctor(1L)
        );
    }

}
