package com.org.hospital_management.Prescription.service;

import com.org.hospital_management.Prescription.dto.PrescriptionRequest;
import com.org.hospital_management.Prescription.dto.PrescriptionResponse;
import org.springframework.data.domain.Page;

public interface PrescriptionService {

    PrescriptionResponse createPrescription(PrescriptionRequest request);
    Page<PrescriptionResponse> getAllPrescription(
            int page,
            int size,
            String sortBy,
            String direction
    );
    PrescriptionResponse getPrescriptionById(Long id);
    PrescriptionResponse updatePrescription(Long id, PrescriptionRequest request);
    void delete(Long id);
}
