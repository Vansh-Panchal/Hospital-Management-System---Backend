package com.org.hospital_management.Appointment.serviceImpl;

import com.org.hospital_management.Appointment.dto.AppointmentRequest;
import com.org.hospital_management.Appointment.dto.AppointmentResponse;
import com.org.hospital_management.Appointment.dto.AppointmentUpdateRequest;
import com.org.hospital_management.Appointment.entity.Appointment;
import com.org.hospital_management.Appointment.entity.AppointmentStatus;
import com.org.hospital_management.Appointment.mapper.AppointmentMapper;
import com.org.hospital_management.Appointment.repository.AppointmentRepository;
import com.org.hospital_management.Appointment.service.AppointmentService;
import com.org.hospital_management.auth.service.MailService;
import com.org.hospital_management.doctor.entity.Doctor;
import com.org.hospital_management.doctor.repository.DoctorRepository;
import com.org.hospital_management.exception.AppointmentAlreadyExistsException;
import com.org.hospital_management.exception.ResourceNotFoundException;
import com.org.hospital_management.patient.entity.Patient;
import com.org.hospital_management.patient.repository.PatientRepository;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final MailService mailService;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
           PatientRepository patientRepository, DoctorRepository doctorRepository,
           MailService mailService) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.mailService = mailService;
    }

    @Override
    public AppointmentResponse createAppointment(AppointmentRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId()).orElseThrow(() ->
                new ResourceNotFoundException("Patient Not found with id : " + request.getPatientId()));
        Doctor doctor =doctorRepository.findById(request.getDoctorId()).orElseThrow(() ->
                new ResourceNotFoundException("Doctor Not found with id : "+ request.getDoctorId()));

        boolean alreadyBooked = appointmentRepository.existsByDoctorIdAndAppointmentDateAndAppointmentTime(
                request.getDoctorId(),
                request.getAppointmentDate(),
                request.getAppointmentTime()
        );
        if(alreadyBooked)
        {
            throw new AppointmentAlreadyExistsException("Doctor already has appointment at this time");
        }

        Appointment appointment = AppointmentMapper.toEntity(request);
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentStatus(AppointmentStatus.PENDING);
        Appointment savedAppointment = appointmentRepository.save(appointment);
        mailService.sendAppointmentConfirmationEmail(patient.getEmail(),
                patient.getFirstName() + " " + patient.getLastName(),
                doctor.getUser().getName(),
                savedAppointment.getAppointmentDate().toString(),
                savedAppointment.getAppointmentTime().toString()
        );
        return  AppointmentMapper.toResponse(savedAppointment);

    }

    @Override
    public AppointmentResponse getAppointmentById(Long id) {

        Appointment appointment = appointmentRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Appointment Not found with id : " + id));

        return AppointmentMapper.toResponse(appointment);
    }

    @Override
    public Page<AppointmentResponse> getAllAppointments(String patient, String doctor,
             AppointmentStatus status, LocalDate date, int page, int size,
             String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page,size,sort);
        Page<Appointment> appointments;
        if(patient != null && !patient.isBlank())
        {
            appointments = appointmentRepository.findByPatient_FirstNameContainingIgnoreCase(patient, pageable);
        }
        else if(doctor != null && !doctor.isBlank())
        {
            appointments = appointmentRepository.findByDoctor_User_NameContainingIgnoreCase(doctor, pageable);
        }
        else if(status != null){
            appointments = appointmentRepository.findByAppointmentStatus(status,pageable);
        }
        else if(date != null){
            appointments = appointmentRepository.findByAppointmentDate(date, pageable);
        }
        else{
            appointments = appointmentRepository.findAll(pageable);
        }

        return appointments.map(AppointmentMapper::toResponse);
    }

    @Override
    public AppointmentResponse updateAppointment(Long id,
                                                 AppointmentUpdateRequest request) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Appointment not found with id : " + id));

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Patient not found with id : " + request.getPatientId()));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor not found with id : " + request.getDoctorId()));

        boolean alreadyBooked =
                appointmentRepository.existsByDoctorIdAndAppointmentDateAndAppointmentTime(
                        request.getDoctorId(),
                        request.getAppointmentDate(),
                        request.getAppointmentTime());

        boolean sameAppointment =
                appointment.getDoctor().getId().equals(request.getDoctorId())
                        && appointment.getAppointmentDate().equals(request.getAppointmentDate())
                        && appointment.getAppointmentTime().equals(request.getAppointmentTime());

        if (alreadyBooked && !sameAppointment) {
            throw new AppointmentAlreadyExistsException(
                    "Doctor already has another appointment at this time.");
        }

        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setReason(request.getReason());
        appointment.setNotes(request.getNotes());

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        appointment.setAppointmentStatus(request.getAppointmentStatus());

        Appointment updated = appointmentRepository.save(appointment);

        return AppointmentMapper.toResponse(updated);
    }

    @Override
    public void deleteAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Appointment Not found with id : " + id));

        appointmentRepository.delete(appointment);

    }
}
