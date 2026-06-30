package com.deekshith.student_management_system.service;

import com.deekshith.student_management_system.entity.Student;
import com.deekshith.student_management_system.exception.StudentNotFoundException;
import com.deekshith.student_management_system.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public Student saveStudent(Student student){
        return repository.save(student);
    }

    public List<Student> getAllStudents(){
        return repository.findAll();
    }
    public Student getStudentById(Long id){

    return repository.findById(id)
            .orElseThrow(() ->
                    new StudentNotFoundException(
                            "Student not found with ID: " + id));

}

}