package com.example.hospitalManagement1.controllers;

import com.example.hospitalManagement1.entity.Patient;
import com.example.hospitalManagement1.entity.Doctor;
import com.example.hospitalManagement1.entity.Appointment;
import com.example.hospitalManagement1.services.PatientService;
import com.example.hospitalManagement1.services.DoctorService;
import com.example.hospitalManagement1.services.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/patients")
public class PatientController {
    @Autowired
    private PatientService patientService;

    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public Optional<Patient> getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }

    @PostMapping
    public Patient savePatient(@Valid @RequestBody Patient patient) {
        return patientService.savePatient(patient);
    }
}
