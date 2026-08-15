package com.org.hospital_management.patient.seviceImp;

import com.org.hospital_management.auth.service.MailService;
import com.org.hospital_management.exception.EmailAlreadyExistsException;
import com.org.hospital_management.exception.PatientAlreadyExistsException;
import com.org.hospital_management.exception.ResourceNotFoundException;
import com.org.hospital_management.patient.dto.PatientRequest;
import com.org.hospital_management.patient.dto.PatientResponse;
import com.org.hospital_management.patient.entity.Patient;
import com.org.hospital_management.patient.mapper.patientMapper;
import com.org.hospital_management.patient.repository.PatientRepository;
import com.org.hospital_management.patient.service.PatientService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final MailService mailService;

    public PatientServiceImpl(PatientRepository patientRepository, MailService mailService) {
        this.patientRepository = patientRepository;
        this.mailService = mailService;
    }

    @Override
    public PatientResponse createPatient(PatientRequest request) {

        if(request.getEmail()!= null && patientRepository.existsByEmail(request.getEmail()))
            throw new PatientAlreadyExistsException("Patient already exist by email : " + request.getEmail());

        if(request.getPhone() != null && patientRepository.existsByPhone(request.getPhone()))
            throw  new PatientAlreadyExistsException("Patient already exist by phone : "+ request.getPhone());

        Patient patient = patientMapper.toEntity(request);

        Patient savedPatient = patientRepository.save(patient);

        mailService.sendWelcomeEmail(savedPatient.getEmail(),
                savedPatient.getFirstName()+ " " +savedPatient.getLastName());

        return patientMapper.toResponse(savedPatient);

    }

    @Override
    public Page<PatientResponse> getAllPatients(
            int page,
            int size,
            String sortBy,
            String direction)
    {

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page,size,sort);

        Page<Patient> patientPage = patientRepository.findAll(pageable);

        return patientPage.map(patientMapper::toResponse);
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

        if(request.getEmail() != null && patientRepository.existsByEmailAndIdNot(request.getEmail(), id))
            throw new PatientAlreadyExistsException("Email already registered");

        if(patientRepository.existsByPhoneAndIdNot(request.getPhone(),id))
            throw new PatientAlreadyExistsException("Phone already registered");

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

    // find By methods -- search
    @Override
    public List<PatientResponse> searchByName(String name) {

        List<Patient> patientResponses = patientRepository.findByFirstNameContainingIgnoreCase(name);

        return patientMapper.toResponseLists(patientResponses);
    }

    @Override
    public PatientResponse searchByPhone(String phone) {

        Patient patient = patientRepository.findByPhone(phone).orElseThrow(() ->
                new ResourceNotFoundException("Patient Not Found "));

        return patientMapper.toResponse(patient);
    }

    @Override
    public PatientResponse searchByEmail(String email) {

        Patient patient = patientRepository.findByEmail(email).orElseThrow(() ->
                new ResourceNotFoundException("Patient not found "));

        return patientMapper.toResponse(patient);
    }




}
