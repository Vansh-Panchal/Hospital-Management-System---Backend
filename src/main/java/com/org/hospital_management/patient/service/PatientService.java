package com.org.hospital_management.patient.service;

import com.org.hospital_management.patient.dto.PatientRequest;
import com.org.hospital_management.patient.dto.PatientResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface PatientService {

    PatientResponse createPatient(PatientRequest request);

    Page<PatientResponse> getAllPatients(
            int page,
            int size,
            String sortBy,
            String direction
    );

    PatientResponse getPatientById(Long id);
    PatientResponse updatePatient(Long id, PatientRequest request);
    void deletePatient(Long id);

    //  find By methods -- search

    List<PatientResponse> searchByName(String name);
    PatientResponse searchByPhone(String phone);
    PatientResponse searchByEmail(String email);

}
