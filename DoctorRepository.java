package com.example.hospitalManagement1.repository;

import com.example.hospitalManagement1.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {}
