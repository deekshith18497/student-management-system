package com.deekshith.student_management_system.service;



import com.deekshith.student_management_system.entity.Department;
import com.deekshith.student_management_system.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository repository;

    public Department saveDepartment(Department department){
        return repository.save(department);
    }

    public List<Department> getAllDepartments(){
        return repository.findAll();
    }

}
