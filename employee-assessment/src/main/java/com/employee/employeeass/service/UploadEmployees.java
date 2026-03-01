package com.employee.employeeass.service;

import com.employee.employeeass.model.Employee;
import com.employee.employeeass.model.EmployeeCsvRepresentation;
import com.employee.employeeass.repository.EmployeeRepository;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
@Service
public class UploadEmployees {
    private final EmployeeRepository employeeRepository;

    public UploadEmployees(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    public String uploadEmployees(MultipartFile file) {
        if (file.isEmpty()) {
            throw new RuntimeException("File is empty");
        }
        try (
                BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            CsvToBean<EmployeeCsvRepresentation> csvToBean =
                    new CsvToBeanBuilder<EmployeeCsvRepresentation>(reader)
                            .withType(EmployeeCsvRepresentation.class)
                            .withIgnoreLeadingWhiteSpace(true)
                            .build();
            List<EmployeeCsvRepresentation> csvRows = csvToBean.parse();
            Set<Long> ids = new HashSet<>();

            List<Employee> employees = csvRows.stream()

                    .filter(row -> ids.add(row.getId()))
                    .map(row -> {
                        Employee emp = new Employee();
                        emp.setId(row.getId());
                        emp.setAge(row.getAge());
                        emp.setDept(row.getDept());
                        return emp;
                    })
                    .collect(Collectors.toList());
            employeeRepository.saveAll(employees);
            return "" + employees.size();

        } catch (
                Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
    }


