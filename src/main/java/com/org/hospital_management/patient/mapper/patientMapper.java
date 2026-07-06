package com.org.hospital_management.patient.mapper;

import com.org.hospital_management.patient.dto.PatientRequest;
import com.org.hospital_management.patient.dto.PatientResponse;
import com.org.hospital_management.patient.entity.Patient;

import java.util.ArrayList;
import java.util.List;

public class patientMapper {
    private patientMapper(){

    }

    public static Patient toEntity(PatientRequest request){

        Patient patient = new Patient();
        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setGender(request.getGender());
        patient.setPhone(request.getPhone());
        patient.setAddress(request.getAddress());
        patient.setEmail(request.getEmail());
        patient.setBloodGroup(request.getBloodGroup());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setEmergencyContact(request.getEmergencyContact());

        return patient;
    }

    public static PatientResponse toResponse(Patient patient){
        PatientResponse response = new PatientResponse();
        response.setId(patient.getId());
        response.setFirstName(patient.getFirstName());
        response.setLastName(patient.getLastName());
        response.setGender(patient.getGender());
        response.setPhone(patient.getPhone());
        response.setAddress(patient.getAddress());
        response.setEmail(patient.getEmail());
        response.setBloodGroup(patient.getBloodGroup());
        response.setDateOfBirth(patient.getDateOfBirth());
        response.setEmergencyContact(patient.getEmergencyContact());

        return response;
    }

    public static List<PatientResponse> toResponseLists(List<Patient> patients)
    {
        List<PatientResponse> responses = new ArrayList<>();

        for(Patient patient : patients){
            responses.add(toResponse(patient));
        }

        return responses;

    }
}
