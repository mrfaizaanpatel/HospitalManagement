package com.example.hospitalManagement1.services;


import com.example.hospitalManagement1.entity.Appointment;
import java.util.List;
import java.util.Optional;

public interface AppointmentService {
    List<Appointment> getAllAppointments();
    Optional<Appointment> getAppointmentById(Long id);
    Appointment saveAppointment(Appointment appointment);
}