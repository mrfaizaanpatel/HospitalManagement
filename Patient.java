package com.example.hospitalManagement1.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Name is mandatory")
    private String name;
    
    @Min(value = 0, message = "Age must be positive")
    private int age;
    
    @NotBlank(message = "Disease is mandatory")
    private String disease;
    
}

