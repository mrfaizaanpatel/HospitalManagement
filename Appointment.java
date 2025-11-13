package com.example.hospitalManagement1.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Date is mandatory")
    private String date;
    
    @NotBlank(message = "Time is mandatory")
    private String time;
    
    @ManyToOne
    @NotNull(message = "Patient is required")
    private Patient patient;
    
    @ManyToOne
    @NotNull(message = "Doctor is required")
    private Doctor doctor;
    
}
