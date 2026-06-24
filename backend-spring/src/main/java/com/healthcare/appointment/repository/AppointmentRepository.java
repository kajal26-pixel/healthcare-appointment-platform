package com.healthcare.appointment.repository;

import com.healthcare.appointment.model.Appointment;
import com.healthcare.appointment.model.AppointmentStatus;
import com.healthcare.appointment.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatientOrderByCreatedAtDesc(User patient);

    boolean existsByDoctorIdAndAppointmentDateAndSlotStartAndStatus(
            Long doctorId,
            LocalDate appointmentDate,
            LocalTime slotStart,
            AppointmentStatus status
    );
}