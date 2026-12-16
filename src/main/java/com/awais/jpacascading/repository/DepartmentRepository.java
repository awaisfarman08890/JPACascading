package com.awais.jpacascading.repository;

import com.awais.jpacascading.model.Department;
import com.awais.jpacascading.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentRepository {
    @PersistenceContext
    private EntityManager em;


    public void save(Department department) {
        em.persist(department);
    }
}

