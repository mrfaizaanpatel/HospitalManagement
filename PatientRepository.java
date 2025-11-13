package com.example.hospitalManagement1.repository;

import com.example.hospitalManagement1.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {}