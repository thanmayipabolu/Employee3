package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    // Create employee (user input from Postman)
    public Employee createEmployee(String name, int age, String designation) {
        Employee emp = new Employee(name, age, designation);
        return repository.save(emp);
    }

    // Display all employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Raise salary
    public Employee raiseSalary(Long id, double percent) {
        Employee emp = repository.findById(id).orElseThrow();
        emp.raiseSalary(percent);
        return repository.save(emp);
    }
}
