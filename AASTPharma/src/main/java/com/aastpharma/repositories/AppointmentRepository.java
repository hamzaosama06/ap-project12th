package com.aastpharma.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aastpharma.models.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}
