package com.deekshith.student_management_system.controller;


import com.deekshith.student_management_system.entity.Student;
import com.deekshith.student_management_system.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/add")
public Student addStudent(
        @Valid
        @RequestBody Student student){

    return service.saveStudent(student);
}

    @GetMapping("/all")
    public List<Student> getAllStudents(){
        return service.getAllStudents();
    }
    
}

