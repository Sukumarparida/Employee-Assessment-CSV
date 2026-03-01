package com.employee.employeeass.controller;

import com.employee.employeeass.model.Employee;
import com.employee.employeeass.repository.EmployeeRepository;

import com.employee.employeeass.service.UploadEmployees;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    private final UploadEmployees uploadEmployees;
    private final EmployeeRepository employeeRepository;

    public EmployeeController(UploadEmployees uploadEmployees,
                              EmployeeRepository repository) {
        this.uploadEmployees = uploadEmployees;
        this.employeeRepository = repository;
    }


    @GetMapping
    List<Employee> getAll(){
        return employeeRepository.findAll();

    }
    @PostMapping("/upload")
    public ResponseEntity<String> UploadEmployess(@RequestParam("file") MultipartFile file){
        return ResponseEntity.ok(uploadEmployees.uploadEmployees(file));
    }
}
