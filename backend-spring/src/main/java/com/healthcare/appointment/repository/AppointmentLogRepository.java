package com.healthcare.appointment.repository;

import com.healthcare.appointment.model.Appointment;
import com.healthcare.appointment.model.AppointmentLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentLogRepository extends JpaRepository<AppointmentLog, Long> {

    List<AppointmentLog> findByAppointmentOrderByCreatedAtAsc(Appointment appointment);
}