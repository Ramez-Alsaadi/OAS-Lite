/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package com.ramez.oas.oas;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @NotBlank(message = "Employee code is required")
@Size(min = 3, max = 20, message = "Employee code must be between 3 and 20 characters")
@Pattern(regexp = "^[a-zA-Z0-9-]+$", message = "Employee code can only contain letters, numbers, and hyphens")
    private String employeeCode;

    @NotBlank(message = "Full name is required")
@Size(min = 2, max = 100, message = "Full name must be between 2 and 100 characters")
    private String fullName;

    
@NotBlank(message = "Department is required")
@Size(min = 2, max = 50, message = "Department must be between 2 and 50 characters") 
    private String department;

    private boolean active;

    public Employee() {
    }

    public Employee(String employeeCode, String fullName,
                   String department, boolean active) {
        this.employeeCode = employeeCode;
        this.fullName = fullName;
        this.department = department;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

}

