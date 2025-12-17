package com.example.demo;

import jakarta.persistence.*;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;
    private String designation;
    private double salary;

    // REQUIRED by JPA
    public Employee() {}

    // SAME constructor logic as console program
    public Employee(String name, int age, String designation) {
        this.name = name;
        this.age = age;
        this.designation = designation;

        switch (designation.toLowerCase()) {
            case "programmer":
                this.salary = 20000;
                break;
            case "manager":
                this.salary = 25000;
                break;
            case "tester":
                this.salary = 15000;
                break;
            default:
                this.salary = 0;
        }
    }

    public void raiseSalary(double percent) {
        this.salary += this.salary * percent / 100;
    }

    // getters & setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDesignation() { return designation; }
    public double getSalary() { return salary; }

    public void setSalary(double salary) { this.salary = salary; }
}