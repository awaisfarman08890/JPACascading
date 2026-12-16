package com.awais.jpacascading.service;

import com.awais.jpacascading.model.Department;
import com.awais.jpacascading.model.Student;
import com.awais.jpacascading.repository.DepartmentRepository;
import com.awais.jpacascading.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final StudentRepository studentRepository;

    public DepartmentService(DepartmentRepository departmentRepository, StudentRepository studentRepository) {
        this.departmentRepository = departmentRepository;
        this.studentRepository = studentRepository;
    }

    @Transactional
    public void createStudent(Department department) {
        Student s1 =new Student();
        s1.setName("Awais");
        s1.setDepartment(department);
        Student s2 =new Student();
        s2.setName("Rao");
        s2.setDepartment(department);
        Student s3 =new Student();
        s3.setName("Rana");
        s3.setDepartment(department);
        Student s4 =new Student();
        s4.setName("Ahmad");
        s4.setDepartment(department);
        department.getStudents().addAll(List.of(s1,s2,s3,s4));
        departmentRepository.save(department);

    }
}
