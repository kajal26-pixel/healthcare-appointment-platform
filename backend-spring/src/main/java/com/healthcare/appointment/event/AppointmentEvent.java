package com.healthcare.appointment.event;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentEvent {

    private Long appointmentId;
    private Long patientId;
    private String patientName;
    private String patientEmail;
    private Long doctorId;
    private LocalDate appointmentDate;
    private LocalTime slotStart;
    private LocalTime slotEnd;
    private String eventType;

    public AppointmentEvent() {
    }

    public AppointmentEvent(
            Long appointmentId,
            Long patientId,
            String patientName,
            String patientEmail,
            Long doctorId,
            LocalDate appointmentDate,
            LocalTime slotStart,
            LocalTime slotEnd,
            String eventType
    ) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.patientName = patientName;
        this.patientEmail = patientEmail;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.slotStart = slotStart;
        this.slotEnd = slotEnd;
        this.eventType = eventType;
    }

    public Long getAppointmentId() {
        return appointmentId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getPatientEmail() {
        return patientEmail;
    }

    public Long getDoctorId() {
        return doctorId;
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

    public String getEventType() {
        return eventType;
    }

    public void setAppointmentId(Long appointmentId) {
        this.appointmentId = appointmentId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setPatientEmail(String patientEmail) {
        this.patientEmail = patientEmail;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public void setSlotStart(LocalTime slotStart) {
        this.slotStart = slotStart;
    }

    public void setSlotEnd(LocalTime slotEnd) {
        this.slotEnd = slotEnd;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
}