package com.org.hospital_management.patient.service;

import com.org.hospital_management.patient.dto.PatientRequest;
import com.org.hospital_management.patient.dto.PatientResponse;

import java.util.List;

public interface PatientService {

    PatientResponse createPatient(PatientRequest request);

    List<PatientResponse> getAllPatients();

    PatientResponse getPatientById(Long id);

    PatientResponse updatePatient(Long id, PatientRequest request);

    void deletePatient(Long id);
}
