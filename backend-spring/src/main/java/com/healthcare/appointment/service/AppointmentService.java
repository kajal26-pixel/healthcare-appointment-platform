package com.healthcare.appointment.service;

import com.healthcare.appointment.dto.AppointmentLogResponse;
import com.healthcare.appointment.dto.AppointmentResponse;
import com.healthcare.appointment.dto.AvailableSlotResponse;
import com.healthcare.appointment.dto.CreateAppointmentRequest;
import com.healthcare.appointment.dto.ProcessingStatusUpdateRequest;
import com.healthcare.appointment.event.AppointmentEvent;
import com.healthcare.appointment.event.AppointmentEventPublisher;
import com.healthcare.appointment.exception.ApiException;
import com.healthcare.appointment.model.Appointment;
import com.healthcare.appointment.model.AppointmentLog;
import com.healthcare.appointment.model.AppointmentStatus;
import com.healthcare.appointment.model.ProcessingStatus;
import com.healthcare.appointment.model.User;
import com.healthcare.appointment.repository.AppointmentLogRepository;
import com.healthcare.appointment.repository.AppointmentRepository;
import com.healthcare.appointment.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final AppointmentLogRepository appointmentLogRepository;
    private final UserRepository userRepository;
    private final AppointmentEventPublisher appointmentEventPublisher;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            AppointmentLogRepository appointmentLogRepository,
            UserRepository userRepository,
            AppointmentEventPublisher appointmentEventPublisher
    ) {
        this.appointmentRepository = appointmentRepository;
        this.appointmentLogRepository = appointmentLogRepository;
        this.userRepository = userRepository;
        this.appointmentEventPublisher = appointmentEventPublisher;
    }

    @Transactional
    public AppointmentResponse createAppointment(CreateAppointmentRequest request) {
        User patient = getCurrentUser();

        validateAppointmentSlot(request.getSlotStart(), request.getSlotEnd());

        Appointment appointment = new Appointment(
                request.getDoctorId(),
                patient,
                request.getAppointmentDate(),
                request.getSlotStart(),
                request.getSlotEnd()
        );

        try {
            Appointment savedAppointment = appointmentRepository.save(appointment);

            saveLog(savedAppointment, "Appointment booked successfully");

            AppointmentEvent event = new AppointmentEvent(
                    savedAppointment.getId(),
                    patient.getId(),
                    patient.getFullName(),
                    patient.getEmail(),
                    savedAppointment.getDoctorId(),
                    savedAppointment.getAppointmentDate(),
                    savedAppointment.getSlotStart(),
                    savedAppointment.getSlotEnd(),
                    "APPOINTMENT_CREATED"
            );

            appointmentEventPublisher.publishAppointmentCreated(event);

            savedAppointment.setProcessingStatus(ProcessingStatus.EVENT_PUBLISHED);
            saveLog(savedAppointment, "Appointment created event published");

            return new AppointmentResponse(savedAppointment);
        } catch (DataIntegrityViolationException exception) {
            throw new ApiException(HttpStatus.CONFLICT, "This slot is already booked");
        }
    }

    public List<AppointmentResponse> getMyAppointments() {
        User patient = getCurrentUser();

        return appointmentRepository.findByPatientOrderByCreatedAtDesc(patient)
                .stream()
                .map(AppointmentResponse::new)
                .toList();
    }

    @Transactional
    public AppointmentResponse cancelAppointment(Long appointmentId) {
        User patient = getCurrentUser();

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Appointment not found"));

        if (!appointment.getPatient().getId().equals(patient.getId())) {
            throw new ApiException(HttpStatus.FORBIDDEN, "You cannot cancel this appointment");
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);
        saveLog(appointment, "Appointment cancelled");

        return new AppointmentResponse(appointment);
    }

    public List<AppointmentLogResponse> getAppointmentLogs(Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Appointment not found"));

        return appointmentLogRepository.findByAppointmentOrderByCreatedAtAsc(appointment)
                .stream()
                .map(AppointmentLogResponse::new)
                .toList();
    }

    public List<AvailableSlotResponse> getAvailableSlots(Long doctorId, LocalDate date) {
        List<AvailableSlotResponse> slots = new ArrayList<>();

        LocalTime start = LocalTime.of(9, 0);
        LocalTime end = LocalTime.of(17, 0);

        while (start.isBefore(end)) {
            LocalTime slotEnd = start.plusMinutes(30);

            boolean alreadyBooked = appointmentRepository.existsByDoctorIdAndAppointmentDateAndSlotStartAndStatus(
                    doctorId,
                    date,
                    start,
                    AppointmentStatus.BOOKED
            );

            slots.add(new AvailableSlotResponse(start, slotEnd, !alreadyBooked));
            start = slotEnd;
        }

        return slots;
    }

    @Transactional
    public AppointmentResponse updateProcessingStatus(Long appointmentId, ProcessingStatusUpdateRequest request) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Appointment not found"));

        appointment.setProcessingStatus(request.getProcessingStatus());
        saveLog(appointment, "Processing status updated to " + request.getProcessingStatus().name());

        return new AppointmentResponse(appointment);
    }

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "User not found"));
    }

    private void saveLog(Appointment appointment, String message) {
        AppointmentLog log = new AppointmentLog(appointment, message);
        appointmentLogRepository.save(log);
    }

    private void validateAppointmentSlot(LocalTime slotStart, LocalTime slotEnd) {
        if (!slotEnd.equals(slotStart.plusMinutes(30))) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Appointment must be exactly 30 minutes");
        }

        if (slotStart.getMinute() != 0 && slotStart.getMinute() != 30) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Appointment must start at a valid 30-minute slot");
        }

        if (slotStart.isBefore(LocalTime.of(9, 0)) || slotEnd.isAfter(LocalTime.of(17, 0))) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Appointment must be between 09:00 and 17:00");
        }
    }
}