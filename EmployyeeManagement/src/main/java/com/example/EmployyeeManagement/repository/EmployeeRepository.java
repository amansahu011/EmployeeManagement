package com.example.EmployyeeManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.EmployyeeManagement.entity.*;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // no need to write anything here, JpaRepository gives you save(), findAll(), etc.
}
