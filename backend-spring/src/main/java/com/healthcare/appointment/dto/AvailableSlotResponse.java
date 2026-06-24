package com.healthcare.appointment.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalTime;

public class AvailableSlotResponse {

    @JsonFormat(pattern = "HH:mm:ss")
    @Schema(type = "string", example = "09:00:00")
    private LocalTime slotStart;

    @JsonFormat(pattern = "HH:mm:ss")
    @Schema(type = "string", example = "09:30:00")
    private LocalTime slotEnd;

    private boolean available;

    public AvailableSlotResponse(LocalTime slotStart, LocalTime slotEnd, boolean available) {
        this.slotStart = slotStart;
        this.slotEnd = slotEnd;
        this.available = available;
    }

    public LocalTime getSlotStart() {
        return slotStart;
    }

    public LocalTime getSlotEnd() {
        return slotEnd;
    }

    public boolean isAvailable() {
        return available;
    }
}