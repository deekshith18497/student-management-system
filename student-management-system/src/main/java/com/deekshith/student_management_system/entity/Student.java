package com.deekshith.student_management_system.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Entity
@Table(name="students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Name cannot be empty")
    private String name;

    @Email(message="Enter valid email")
    @NotBlank(message="Email cannot be empty")
    private String email;

    @Min(value = 16, message = "Age should be at least 16")
    @Max(value = 100, message = "Age should be below 100")
    private int age;

    @ManyToOne
    @JoinColumn(name="department_id")
    @JsonBackReference
    private Department department;
}