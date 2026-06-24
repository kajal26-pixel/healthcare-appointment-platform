package com.healthcare.appointment.dto;

import com.healthcare.appointment.model.Appointment;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class AppointmentResponse {

    private Long id;
    private Long doctorId;
    private Long patientId;
    private String patientName;
    private LocalDate appointmentDate;
    private LocalTime slotStart;
    private LocalTime slotEnd;
    private String status;
    private String processingStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public AppointmentResponse(Appointment appointment) {
        this.id = appointment.getId();
        this.doctorId = appointment.getDoctorId();
        this.patientId = appointment.getPatient().getId();
        this.patientName = appointment.getPatient().getFullName();
        this.appointmentDate = appointment.getAppointmentDate();
        this.slotStart = appointment.getSlotStart();
        this.slotEnd = appointment.getSlotEnd();
        this.status = appointment.getStatus().name();
        this.processingStatus = appointment.getProcessingStatus().name();
        this.createdAt = appointment.getCreatedAt();
        this.updatedAt = appointment.getUpdatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public LocalTime getSlotStart() {
        return slotStart;
    }

    public LocalTime getSlotEnd() {
        return slotEnd;
    }

    public String getStatus() {
        return status;
    }

    public String getProcessingStatus() {
        return processingStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}