package com.healthcare.appointment.dto;

import com.healthcare.appointment.model.ProcessingStatus;
import jakarta.validation.constraints.NotNull;

public class ProcessingStatusUpdateRequest {

    @NotNull(message = "Processing status is required")
    private ProcessingStatus processingStatus;

    public ProcessingStatus getProcessingStatus() {
        return processingStatus;
    }

    public void setProcessingStatus(ProcessingStatus processingStatus) {
        this.processingStatus = processingStatus;
    }
}