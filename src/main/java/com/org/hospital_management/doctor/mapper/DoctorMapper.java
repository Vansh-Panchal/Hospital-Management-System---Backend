package com.org.hospital_management.doctor.mapper;

import com.org.hospital_management.doctor.dto.DoctorRequest;
import com.org.hospital_management.doctor.dto.DoctorResponse;
import com.org.hospital_management.doctor.entity.Doctor;

import javax.print.Doc;
import java.util.ArrayList;
import java.util.List;

public class DoctorMapper {

    public DoctorMapper() {
    }

    public static Doctor toEntity(DoctorRequest request)
    {
        Doctor doctor = new Doctor();
        doctor.setFirstName(request.getFirstName());
        doctor.setLastName(request.getLastName());
        doctor.setEmail(request.getEmail());
        doctor.setPhone(request.getPhone());
        doctor.setExperience(request.getExperience());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setQualification(request.getQualification());
        doctor.setConsultantFees(request.getConsultantFees());
        doctor.setAvaliable(request.isAvailable());

        return doctor;
    }

    public static DoctorResponse toResponse(Doctor doctor)
    {
        DoctorResponse response = new DoctorResponse();

        response.setId(doctor.getId());
        response.setFirstName(doctor.getFirstName());
        response.setLastName(doctor.getLastName());
        response.setEmail(doctor.getEmail());
        response.setPhone(doctor.getPhone());
        response.setExperience(doctor.getExperience());
        response.setSpecialization(doctor.getSpecialization());
        response.setQualification(doctor.getQualification());
        response.setQualification(doctor.getQualification());
        response.setConsultantFees(doctor.getConsultantFees());
        response.setAvailable(doctor.isAvaliable());

        if(doctor.getDepartment() != null)
        {
            response.setDepartmentId(doctor.getDepartment().getId());
            response.setDepartmentName(doctor.getDepartment().getDepartmentName());
        }
        return response;
    }

    public static void updateEntity(
            Doctor doctor,
            DoctorRequest request)
    {
        doctor.setFirstName(request.getFirstName());
        doctor.setLastName(request.getLastName());
        doctor.setEmail(request.getEmail());
        doctor.setPhone(request.getPhone());
        doctor.setExperience(request.getExperience());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setQualification(request.getQualification());
        doctor.setConsultantFees(request.getConsultantFees());
        doctor.setAvaliable(request.isAvailable());
    }

    public static List<DoctorResponse> toResponseList(
            List<Doctor> doctors)
    {
        List<DoctorResponse> responses = new ArrayList<>();
        for(Doctor doctor : doctors)
        {
            responses.add(toResponse(doctor));
        }
        return responses;
    }
}
