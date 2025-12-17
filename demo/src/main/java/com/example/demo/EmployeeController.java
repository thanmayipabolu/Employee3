package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping
    public Employee createEmployee(@RequestBody EmployeeRequest request) {
        return service.createEmployee(
                request.getName(),
                request.getAge(),
                request.getDesignation()
        );
    }

  
    @GetMapping
    public List<Employee> getEmployees() {
        return service.getAllEmployees();
    }

  
    @PutMapping("/{id}/raise/{percent}")
    public Employee raiseSalary(
            @PathVariable Long id,
            @PathVariable double percent) {
        return service.raiseSalary(id, percent);
    }
}