package com.example.hospitalManagement1.repository;

import com.example.hospitalManagement1.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository <Appointment, Long> {}
