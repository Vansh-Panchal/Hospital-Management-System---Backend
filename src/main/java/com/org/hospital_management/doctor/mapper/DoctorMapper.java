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

    public static DoctorResponse toResponse(Doctor doctor) {

        DoctorResponse response = new DoctorResponse();

        response.setId(doctor.getId());

        response.setUserId(doctor.getUser().getId());

        response.setName(doctor.getUser().getName());

        response.setEmail(doctor.getUser().getEmail());

        response.setPhone(doctor.getPhone());

        response.setSpecialization(doctor.getSpecialization());

        response.setQualification(doctor.getQualification());

        response.setExperience(doctor.getExperience());

        response.setConsultantFees(doctor.getConsultantFees());

        response.setDepartmentId(doctor.getDepartment().getId());

        response.setDepartmentName(
                doctor.getDepartment().getDepartmentName()
        );

        return response;
    }

    public static List<DoctorResponse> toResponseList(
            List<Doctor> doctors) {

        return doctors.stream()
                .map(DoctorMapper::toResponse)
                .toList();
    }
}
