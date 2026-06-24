package com.healthcare.appointment.dto;

import com.healthcare.appointment.model.AppointmentLog;
import java.time.LocalDateTime;

public class AppointmentLogResponse {

    private Long id;
    private String message;
    private LocalDateTime createdAt;

    public AppointmentLogResponse(AppointmentLog log) {
        this.id = log.getId();
        this.message = log.getMessage();
        this.createdAt = log.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}