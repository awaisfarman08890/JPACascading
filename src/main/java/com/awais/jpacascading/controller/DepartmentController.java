package com.awais.jpacascading.controller;

import com.awais.jpacascading.model.Department;
import com.awais.jpacascading.model.Student;
import com.awais.jpacascading.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    private final DepartmentService departmentService;
    public  DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public  ResponseEntity<String> createStudent(@RequestBody Department department) {
        departmentService.createStudent(department);
        return ResponseEntity.ok("Department Created");
    }
}
