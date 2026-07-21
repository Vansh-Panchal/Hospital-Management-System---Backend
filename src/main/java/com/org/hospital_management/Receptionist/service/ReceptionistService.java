package com.org.hospital_management.Receptionist.service;

import com.org.hospital_management.Receptionist.dto.ReceptionistRequest;
import com.org.hospital_management.Receptionist.dto.ReceptionistResponse;
import org.springframework.data.domain.Page;

public interface ReceptionistService {

    ReceptionistResponse createReceptionist(ReceptionistRequest request);
    Page<ReceptionistResponse> getAllReceptionist(
            int page,
            int size,
            String sortBy,
            String direction
    );

    ReceptionistResponse getReceptionistById(Long id);
    ReceptionistResponse updateReceptionist(Long id, ReceptionistRequest request);
    void deleteReceptionist(Long id);
}
