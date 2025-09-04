package com.example.employeeapi.controller;

import com.example.employeeapi.model.Employee;
import com.example.employeeapi.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    // Landing page
    @GetMapping("/")
    public String index() {
        return "Employee API is running!";
    }

    // Add a new employee
    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    // Get all employees
    @GetMapping("/displayAll")
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Get employee by employeeId
    @GetMapping("/display/{employeeId}")
    public Employee getEmployeeById(@PathVariable String employeeId) {
        return employeeRepository.findByEmployeeId(employeeId);
    }
}