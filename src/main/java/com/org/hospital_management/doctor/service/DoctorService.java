package com.org.hospital_management.doctor.service;

import com.org.hospital_management.doctor.dto.DoctorRequest;
import com.org.hospital_management.doctor.dto.DoctorResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public interface DoctorService {

    DoctorResponse createDoctor(DoctorRequest request);

    DoctorResponse getDoctorById(Long id);

    Page<DoctorResponse> getAllDoctors(
        String name,
        String specialization,
        String department,
        int page,
        int size,
        String sortBy,
        String direction);

    Page<DoctorResponse> getAllDoctors(
            int page,
            int size,
            String sortBy,
            String direction);

    DoctorResponse updateDoctor(Long id, DoctorRequest request);

    void deleteDoctor(Long id);
}
