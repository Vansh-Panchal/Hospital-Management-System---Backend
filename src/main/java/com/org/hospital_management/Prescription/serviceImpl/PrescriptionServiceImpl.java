package com.org.hospital_management.Prescription.serviceImpl;

import com.org.hospital_management.Appointment.entity.Appointment;
import com.org.hospital_management.Appointment.repository.AppointmentRepository;
import com.org.hospital_management.Prescription.dto.PrescriptionRequest;
import com.org.hospital_management.Prescription.dto.PrescriptionResponse;
import com.org.hospital_management.Prescription.entity.Prescription;
import com.org.hospital_management.Prescription.mapper.PrescriptionMapper;
import com.org.hospital_management.Prescription.repository.PrescriptionRepository;
import com.org.hospital_management.Prescription.service.PrescriptionService;
import com.org.hospital_management.auth.service.MailService;
import com.org.hospital_management.doctor.entity.Doctor;
import com.org.hospital_management.exception.AppointmentAlreadyExistsException;
import com.org.hospital_management.exception.PrescriptionAlreadyExistsException;
import com.org.hospital_management.exception.ResourceNotFoundException;
import com.org.hospital_management.patient.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final AppointmentRepository appointmentRepository;
    private final MailService mailService;

    public PrescriptionServiceImpl(PrescriptionRepository prescriptionRepository,
                                   AppointmentRepository appointmentRepository,
                                   MailService mailService) {
        this.prescriptionRepository = prescriptionRepository;
        this.appointmentRepository = appointmentRepository;
        this.mailService = mailService;
    }

    @Override
    public PrescriptionResponse createPrescription(PrescriptionRequest request) {
        Appointment appointment = appointmentRepository.findById(request.getAppointmentId()).orElseThrow(() ->
                new ResourceNotFoundException("Appointment not found with id : "+request.getAppointmentId()));
        if(prescriptionRepository.existsByAppointmentId(request.getAppointmentId()))
        {
            throw  new AppointmentAlreadyExistsException("Appointment already exists with id : "+request.getAppointmentId());
        }
        Prescription prescription = PrescriptionMapper.toEntity(request);
        prescription.setAppointment(appointment);
        Prescription saved = prescriptionRepository.save(prescription);
        Patient patient = saved.getAppointment().getPatient();
        Doctor doctor = saved.getAppointment().getDoctor();
        mailService.sendPrescriptionEmail(
            patient.getEmail(),
           patient.getFirstName() + " " + patient.getLastName(),
                doctor.getUser().getName(),
                saved.getDiagnosis(),
                saved.getMedicines(),
                saved.getDosage(),
                saved.getInstructions()

        );
        return PrescriptionMapper.toResponse(saved);
    }

    @Override
    public Page<PrescriptionResponse> getAllPrescription(int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page,size,sort);
        Page<Prescription> prescription = prescriptionRepository.findAll(pageable);

        return prescription.map(PrescriptionMapper :: toResponse);
    }

    @Override
    public PrescriptionResponse getPrescriptionById(Long id) {
        Prescription prescription = prescriptionRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Prescription Not found with id : "+id));
        return PrescriptionMapper.toResponse(prescription);
    }

    @Override
    public PrescriptionResponse updatePrescription(Long id, PrescriptionRequest request) {
        Prescription prescription = prescriptionRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Prescription Not found with id : "+id));
        Appointment appointment = appointmentRepository.findById(request.getAppointmentId()).orElseThrow(() ->
                new ResourceNotFoundException("Appointment not found with id : "+request.getAppointmentId()));
        if(!prescription.getAppointment().getId().equals(request.getAppointmentId())
         && prescriptionRepository.existsByAppointmentId(request.getAppointmentId()))
        {
            throw new PrescriptionAlreadyExistsException("Prescription already exists with id : "+id);
        }
        PrescriptionMapper.updateEntity(prescription,request);
        prescription.setAppointment(appointment);;
        Prescription updated = prescriptionRepository.save(prescription);
        return PrescriptionMapper.toResponse(updated);
    }

    @Override
    public void delete(Long id) {
        Prescription prescription = prescriptionRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Prescription Not found with id : "+id));
        prescriptionRepository.delete(prescription);
    }
}
