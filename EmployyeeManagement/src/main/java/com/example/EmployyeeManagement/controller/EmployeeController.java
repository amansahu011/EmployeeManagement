package com.example.EmployyeeManagement.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.bind.annotation.*;

import com.example.EmployyeeManagement.entity.*;
import com.example.EmployyeeManagement.repository.*;

@RestController
@ComponentScan(basePackages = {
	    "repository",
	    "entity"
	})
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    // POST → Save form data
    @PostMapping("/add")
    public Employee saveEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    // GET → Fetch all employees
    @GetMapping("/get")
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
}

