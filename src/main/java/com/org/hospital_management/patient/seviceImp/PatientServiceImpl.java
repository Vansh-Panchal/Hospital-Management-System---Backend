package com.org.hospital_management.patient.seviceImp;

import com.org.hospital_management.exception.EmailAlreadyExistsException;
import com.org.hospital_management.exception.PatientAlreadyExistsException;
import com.org.hospital_management.exception.ResourceNotFoundException;
import com.org.hospital_management.patient.dto.PatientRequest;
import com.org.hospital_management.patient.dto.PatientResponse;
import com.org.hospital_management.patient.entity.Patient;
import com.org.hospital_management.patient.mapper.patientMapper;
import com.org.hospital_management.patient.repository.PatientRepository;
import com.org.hospital_management.patient.service.PatientService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public PatientResponse createPatient(PatientRequest request) {

        if(request.getEmail()!= null && patientRepository.existsByEmail(request.getEmail()))
            throw new PatientAlreadyExistsException("Patient already exist by email : " + request.getEmail());

        if(request.getPhone() != null && patientRepository.existsByPhone(request.getPhone()))
            throw  new PatientAlreadyExistsException("Patient already exist by phone : "+ request.getPhone());

        Patient patient = patientMapper.toEntity(request);

        Patient savedPatient = patientRepository.save(patient);

        return patientMapper.toResponse(savedPatient);

    }

    @Override
    public List<PatientResponse> getAllPatients() {

        List<Patient> patients = patientRepository.findAll();

        return patientMapper.toResponseLists(patients);
    }

    @Override
    public PatientResponse getPatientById(Long id) {

        Patient patient = patientRepository.findById(id).orElseThrow( () ->
                new ResourceNotFoundException("Patient not found with id : " + id)
        );
        return patientMapper.toResponse(patient);
    }

    @Override
    public PatientResponse updatePatient(Long id, PatientRequest request) {

        Patient patient = patientRepository.findById(id).orElseThrow( () ->
                new ResourceNotFoundException("Patient not found with id : "+id));

        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setGender(request.getGender());
        patient.setPhone(request.getPhone());
        patient.setAddress(request.getAddress());
        patient.setEmail(request.getEmail());
        patient.setBloodGroup(request.getBloodGroup());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setEmergencyContact(request.getEmergencyContact());

        Patient updatePatient = patientRepository.save(patient);
        return patientMapper.toResponse(updatePatient);
    }

    @Override
    public void deletePatient(Long id) {

        Patient patient = patientRepository.findById(id).orElseThrow( () ->
                new ResourceNotFoundException("Patient not found with id : "+id));
        patientRepository.delete(patient);
    }
}
