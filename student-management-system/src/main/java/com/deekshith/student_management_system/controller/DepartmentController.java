package com.deekshith.student_management_system.controller;


import com.deekshith.student_management_system.entity.Department;
import com.deekshith.student_management_system.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService service;

    @PostMapping("/add")
    public Department addDepartment(@RequestBody Department department){
        return service.saveDepartment(department);
    }

    @GetMapping("/all")
    public List<Department> getAllDepartments(){
        return service.getAllDepartments();
    }

}
