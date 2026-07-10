package com.org.hospital_management.Appointment.mapper;

import com.org.hospital_management.Appointment.dto.AppointmentRequest;
import com.org.hospital_management.Appointment.dto.AppointmentResponse;
import com.org.hospital_management.Appointment.entity.Appointment;

import java.util.ArrayList;
import java.util.List;

public class AppointmentMapper {
    public AppointmentMapper() {
    }

    public static Appointment toEntity(AppointmentRequest request)
    {
        Appointment appointment = new Appointment();
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setReason(request.getReason());
        appointment.setNotes(request.getNotes());
        return appointment;
    }

    public static AppointmentResponse toResponse(Appointment appointment)
    {
        AppointmentResponse response = new AppointmentResponse();
        response.setId(appointment.getId());
        response.setAppointmentDate(appointment.getAppointmentDate());
        response.setAppointmentTime(appointment.getAppointmentTime());
        response.setReason(appointment.getReason());
        response.setNotes(appointment.getNotes());
        response.setStatus(appointment.getAppointmentStatus());
        if(appointment.getPatient() != null)
        {
            response.setPatientId(appointment.getPatient().getId());
            response.setPatientName(appointment.getPatient().getFirstName() + " "
                    + appointment.getPatient().getLastName());;
        }
        if(appointment.getDoctor() != null)
        {
            response.setDoctorId(appointment.getDoctor().getId());
            response.setDoctorName(appointment.getDoctor().getFirstName() + " "
                    + appointment.getDoctor().getLastName());
        }
        return response;
    }

    public static void updateEntity(
            Appointment appointment,
            AppointmentRequest request)
    {
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setReason(request.getReason());
        appointment.setNotes(request.getNotes());

    }

    public static List<AppointmentResponse> toResponseList(
            List<Appointment> appointments)
    {
        List<AppointmentResponse> responses = new ArrayList<>();
        for(Appointment appointment : appointments){
            responses.add(toResponse(appointment));
        }
        return responses;
    }
}
