package com.healthcare.appointment.controller;

import com.healthcare.appointment.dto.AppointmentLogResponse;
import com.healthcare.appointment.dto.AppointmentResponse;
import com.healthcare.appointment.dto.AvailableSlotResponse;
import com.healthcare.appointment.dto.CreateAppointmentRequest;
import com.healthcare.appointment.dto.ProcessingStatusUpdateRequest;
import com.healthcare.appointment.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    public AppointmentResponse createAppointment(@Valid @RequestBody CreateAppointmentRequest request) {
        return appointmentService.createAppointment(request);
    }

    @GetMapping("/my")
    public List<AppointmentResponse> getMyAppointments() {
        return appointmentService.getMyAppointments();
    }

    @DeleteMapping("/{appointmentId}")
    public AppointmentResponse cancelAppointment(@PathVariable Long appointmentId) {
        return appointmentService.cancelAppointment(appointmentId);
    }

    @GetMapping("/{appointmentId}/logs")
    public List<AppointmentLogResponse> getAppointmentLogs(@PathVariable Long appointmentId) {
        return appointmentService.getAppointmentLogs(appointmentId);
    }

    @GetMapping("/slots")
    public List<AvailableSlotResponse> getAvailableSlots(
            @RequestParam Long doctorId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return appointmentService.getAvailableSlots(doctorId, date);
    }

    @PatchMapping("/{appointmentId}/processing-status")
    public AppointmentResponse updateProcessingStatus(
            @PathVariable Long appointmentId,
            @Valid @RequestBody ProcessingStatusUpdateRequest request
    ) {
        return appointmentService.updateProcessingStatus(appointmentId, request);
    }
}