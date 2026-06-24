package com.healthcare.appointment.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;
import io.swagger.v3.oas.annotations.media.Schema;

public class CreateAppointmentRequest {

    @NotNull(message = "Doctor id is required")
    private Long doctorId;

    @NotNull(message = "Appointment date is required")
    @FutureOrPresent(message = "Appointment date cannot be in the past")
    @Schema(type = "string", example = "2026-06-25")
    private LocalDate appointmentDate;

    @NotNull(message = "Slot start time is required")
    @Schema(type = "string", example = "10:00:00")
    private LocalTime slotStart;

    @NotNull(message = "Slot end time is required")
    @Schema(type = "string", example = "10:30:00")
    private LocalTime slotEnd;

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
}