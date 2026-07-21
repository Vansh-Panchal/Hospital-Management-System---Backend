package com.org.hospital_management.Prescription.mapper;

import com.org.hospital_management.Prescription.dto.PrescriptionRequest;
import com.org.hospital_management.Prescription.dto.PrescriptionResponse;
import com.org.hospital_management.Prescription.entity.Prescription;

import java.util.ArrayList;
import java.util.List;

public class PrescriptionMapper {
    public PrescriptionMapper() {
    }

    public static Prescription toEntity(PrescriptionRequest request) {

        Prescription prescription = new Prescription();

        prescription.setDiagnosis(request.getDiagnosis());
        prescription.setMedicines(request.getMedicines());
        prescription.setDosage(request.getDosage());
        prescription.setInstructions(request.getInstructions());

        return prescription;
    }

    public static PrescriptionResponse toResponse(Prescription prescription) {

        PrescriptionResponse response = new PrescriptionResponse();

        response.setId(prescription.getId());
        response.setDiagnosis(prescription.getDiagnosis());
        response.setMedicines(prescription.getMedicines());
        response.setDosage(prescription.getDosage());
        response.setInstruction(prescription.getInstructions());

        if (prescription.getAppointment() != null) {

            response.setAppointmentId(
                    prescription.getAppointment().getId());

            if (prescription.getAppointment().getPatient() != null) {

                response.setPatientId(
                        prescription.getAppointment().getPatient().getId());

                response.setPatientName(
                        prescription.getAppointment()
                                .getPatient()
                                .getFirstName()
                                + " "
                                + prescription.getAppointment()
                                .getPatient()
                                .getLastName());
            }

            if (prescription.getAppointment().getDoctor() != null) {

                response.setDoctorId(
                        prescription.getAppointment()
                                .getDoctor()
                                .getId());

                response.setDoctorName(
                        prescription.getAppointment()
                                .getDoctor()
                                .getUser()
                                .getName());
            }
        }

        return response;
    }

    public static void updateEntity(
            Prescription prescription,
            PrescriptionRequest request) {

        prescription.setDiagnosis(request.getDiagnosis());
        prescription.setMedicines(request.getMedicines());
        prescription.setDosage(request.getDosage());
        prescription.setInstructions(request.getInstructions());
    }

    public static List<PrescriptionResponse> toResponseList(
            List<Prescription> prescriptions) {

        List<PrescriptionResponse> responses = new ArrayList<>();

        for (Prescription prescription : prescriptions) {
            responses.add(toResponse(prescription));
        }

        return responses;
    }
}
