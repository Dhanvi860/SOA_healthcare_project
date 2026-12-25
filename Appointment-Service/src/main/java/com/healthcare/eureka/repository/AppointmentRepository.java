package com.healthcare.eureka.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.healthcare.eureka.entity.Appointment;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

}